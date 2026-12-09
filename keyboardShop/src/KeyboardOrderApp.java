import customer.Customer;
import customization.Brand;
import customization.Customization;
import customization.KeyboardDecorator;
import decorator.ConsoleMenu;
import keyboard.Keyboard;
import keyboard.KeyboardFactory;
import keyboard.KeyboardType;
import notification.*;
import order.Order;
import payment.CardPayment;
import payment.CashOnDeliveryPayment;
import payment.PaymentStrategy;
import payment.WalletPayment;
import stock.StockManager;

import java.util.Locale;


public class KeyboardOrderApp {

    private ConsoleMenu menu;
    private Customer customer;
    private NotificationChannel channel;

    public KeyboardOrderApp() {
        this.menu = new ConsoleMenu();
    }

    private Customer readCustomer() {
        String name = menu.readLine(" Your name: ");
        while (name.isBlank()) {
            System.out.println("The name cannot be empty.");
            name = menu.readLine(" Your name:");
        }
        String email = menu.readLine(" Your email: ");
        while (!email.contains("@")) {
            System.out.println("The email must contain '@'.");
            email = menu.readLine(" Your email:");
        }
        String phoneNumber = menu.readLine(" Your phone number: ");
        while (!phoneNumber.matches("\\+?[0-9 ()-]{7,}")) {
            System.out.println("Please enter a valid phone number (at least 7 digits).");
            phoneNumber = menu.readLine(" Your phone number: ");
        }
        return new Customer(name, email, phoneNumber);
    }

    private String buildKeyboardMessage(Keyboard keyboard) {
        return "Your keyboard: " + keyboard.getDescription() + ". Price now: " + money(keyboard.getPrice()) + ".";
    }

    private String buildOrderMessage(Order order) {
        return "Order " + order.getOrderId() + " is " + order.getStatus() + ". " + order.getKeyboard().getDescription() + ", total " + money(order.getTotalPrice()) + ", payment: " + order.getPaymentStrategy().getMethodName() + ".";
    }

    private String money(double amount) {
        return "$" + String.format(Locale.US, "%.2f", amount);
    }

    private NotificationChannel chooseNotificationChannel() {
        int choice = menu.readChoice("What channel would you prefer your notification to arrive to?", new String[]{"Console", "E-mail", "SMS"});
        return switch (choice) {
            case 1 -> new ConsoleChannel();
            case 2 -> new EmailChannel();
            default -> new SmsChannel(new ThirdPartySmsGateway());
        };
    }

    public void run() {
        try {
            System.out.println("=== Keyboard Shop ===");
            customer = readCustomer();
            channel = chooseNotificationChannel();
            channel.notifyCustomer(customer, "Welcome, " + customer.getName()
                    + "! You will get a message after every step.");

            boolean anotherOrder = true;
            while (anotherOrder) {
                if (!StockManager.getInstance().hasAnyKeyboardInStock()) {
                    System.out.println("Sorry, all keyboards are sold out. Please come back later.");
                    channel.notifyCustomer(customer, "All keyboards are sold out at the moment.");
                    break;
                }

                // Step 1: keyboard type (Factory: KeyboardFactory.createKeyboard)
                KeyboardType type = chooseKeyboardType();
                Keyboard keyboard = KeyboardFactory.createKeyboard(type);
                channel.notifyCustomer(customer, buildKeyboardMessage(keyboard));

                // Step 2: customizations (Decorator)
                keyboard = customizeKeyboard(keyboard);

                // Step 3: brand (the last Decorator layer)
                Brand brand = chooseBrand();
                keyboard = KeyboardFactory.addBrand(keyboard, brand);
                channel.notifyCustomer(customer, buildKeyboardMessage(keyboard));

                // Step 4: payment (Strategy) and the final decision
                Order order = confirmOrder(keyboard);
                channel.notifyCustomer(customer, buildOrderMessage(order));

                anotherOrder = menu.readChoice("Would you like to make another order?",
                        new String[]{"Yes", "No"}) == 1;
            }
            System.out.println();
            System.out.println("Thank you for shopping with us!");
        } finally {
            menu.close();
        }
    }

    private KeyboardType chooseKeyboardType() {
        KeyboardType[] types = KeyboardType.values();
        StockManager stock = StockManager.getInstance();
        while (true) {
            String[] options = new String[types.length];
            for (int i = 0; i < types.length; i++) {
                double price = KeyboardFactory.createKeyboard(types[i]).getPrice();
                int left = stock.getKeyboardStock(types[i]);
                options[i] = types[i].getLabel() + " - " + money(price) + (left > 0 ? " (in stock: " + left + ")" : " (out of stock)");
            }
            KeyboardType type = types[menu.readChoice(" Choose a type:", options) - 1];
            if (stock.reserveKeyboard(type)) {
                return type;
            }
            System.out.println("Sorry, " + type.getLabel().toLowerCase() + " keyboards are out of stock right now. Please choose another type.");
        }
    }

    private Customization chooseCustomization() {
        Customization[] customizations = Customization.values();
        StockManager stock = StockManager.getInstance();
        String[] options = new String[customizations.length];
        for (int i = 0; i < customizations.length; i++) {
            Customization customization = customizations[i];
            String info;
            if (customization == Customization.NONE) {
                info = "go back";
            } else {
                int left = stock.getCustomizationStock(customization);
                info = left > 0 ? "in stock: " + left : "out of stock";
            }
            options[i] = customization.getLabel() + " (" + info + ")";
        }
        return customizations[menu.readChoice("Choose customization:", options) - 1];
    }

    private Keyboard customizeKeyboard(Keyboard baseKeyboard) {
        Keyboard keyboard = baseKeyboard;
        StockManager stock = StockManager.getInstance();
        boolean customizing = true;

        while (customizing) {
            int action = menu.readChoice("Customize your keyboard (now: " + keyboard.getDescription() + "):", new String[]{"Add a customization", "Undo the last customization", "Finish customizing"});
            if (action == 1) {
                Customization customization = chooseCustomization();
                if (customization == Customization.NONE) {
                    System.out.println("No customization was added.");
                } else if (!KeyboardFactory.isCompatible(keyboard, customization)) {
                    if (customization == Customization.CUSTOM_WIRE_DESIGN && keyboard.getType() == KeyboardType.WIRELESS) {
                        System.out.println("Sorry, " + customization.getLabel() + " cannot be added to a Wireless keyboard.");
                    } else {
                        System.out.println("Sorry, " + customization.getLabel() + " has already been added to this keyboard.");
                    }
                } else if (!stock.reserveCustomization(customization)) {
                    System.out.println("Sorry, " + customization.getLabel() + " is currently out of stock.");
                } else {
                    keyboard = KeyboardFactory.addCustomization(keyboard, customization);
                    channel.notifyCustomer(customer, buildKeyboardMessage(keyboard));
                }
            } else if (action == 2) {
                Keyboard before = keyboard;
                keyboard = undoLastCustomization(keyboard);
                if (keyboard != before) {
                    channel.notifyCustomer(customer, buildKeyboardMessage(keyboard));
                }
            } else {
                customizing = false;
            }
        }
        return keyboard;
    }


    private Keyboard undoLastCustomization(Keyboard keyboard) {
        if (keyboard instanceof KeyboardDecorator decorator && decorator.getCustomizationType() != Customization.NONE) {
            StockManager.getInstance().releaseCustomization(decorator.getCustomizationType());
            System.out.println("Customization " + decorator.getCustomizationType().getLabel() + " was removed.");
            return decorator.getWrapped();
        }
        System.out.println("There is no customization to remove");
        return keyboard;
    }

    private Brand chooseBrand() {
        Brand[] brands = Brand.values();
        String[] options = new String[brands.length];
        for (int i = 0; i < brands.length; i++) {
            options[i] = brands[i].getLabel() + (brands[i].getSurcharge() == 0 ? " (no surcharge)" : " (+" + money(brands[i].getSurcharge()) + ")");
        }
        return brands[menu.readChoice("Choose a brand:", options) - 1];
    }

    // ---------- step 4 ----------

    // Strategy: the customer picks HOW to pay; Order will only call pay().
    private PaymentStrategy choosePaymentStrategy() {
        int choice = menu.readChoice("Choose a payment method:", new String[]{"Card", "Wallet", "Cash on delivery"});
        switch (choice) {
            case 1:
                String holder = menu.readLine("Card holder: ");
                String number = menu.readLine("Card number (16 digits): ");
                return new CardPayment(holder, number);
            case 2:
                return new WalletPayment(menu.readLine("Wallet id: "));
            default:
                return new CashOnDeliveryPayment();
        }
    }

    // Place the order (pay, then change the status) or cancel it (status + stock back).
    private Order confirmOrder(Keyboard keyboard) {
        Order order = new Order(customer, keyboard);
        order.setPaymentStrategy(choosePaymentStrategy());

        boolean decided = false;
        while (!decided) {
            System.out.println();
            System.out.println(order.getSummary());
            int action = menu.readChoice("Confirm order " + order.getOrderId() + ":", new String[]{"Place the order and pay", "Change the payment method", "Cancel the order"});
            if (action == 1) {
                if (order.processPayment()) {
                    order.place();
                    System.out.println("Order " + order.getOrderId() + " is placed.");
                    decided = true;
                } else {
                    System.out.println("The payment failed. Try again or change the payment method.");
                }
            } else if (action == 2) {
                order.setPaymentStrategy(choosePaymentStrategy());
            } else {
                order.cancel();
                StockManager.getInstance().releaseKeyboardOrder(keyboard);
                System.out.println("Order " + order.getOrderId() + " is cancelled. The items went back to the stock.");
                decided = true;
            }
        }
        return order;
    }


}
