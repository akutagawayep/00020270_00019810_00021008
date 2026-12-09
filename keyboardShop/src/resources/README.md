# Custom Keyboard Order Application (`5COSC018C` OOP Coursework)

## 1. Chosen Product Type
**Product:** Custom Keyboard (`Wireless`, `Wired`, and `Combined` keyboards with hardware/aesthetic customizations and brand tiers).

---

## 2. Main Features
- **Base Keyboard Selection:** Choose between `Wireless` ($59.99), `Wired` ($39.99), and `Combined` ($79.99) keyboards.
- **Live Stock & Inventory Management:** Tracks available stock counts in real time for both base keyboard types and customizations. Items are reserved when selected, politely blocked when out of stock (`0` remaining), and automatically returned to stock if a customization is undone or an order is cancelled.
- **Dynamic Customizations & Brand Selection:** Add `Custom keycaps` (+$19.99), `Custom keyboard backlight` (+$14.99), `Custom wire design` (+$9.99), and select a brand tier (`Brand 1` +$0.00, `Brand 2` +$20.00, `Brand 3` +$45.00).
- **Mutually Exclusive & Duplicate Rules:** Prevents incompatible combinations (a `Wireless` keyboard cannot add `Custom wire design`) and blocks applying the exact same customization more than once to a single keyboard.
- **Undo Last Customization:** Allows the customer to remove the most recently added customization layer before finishing, immediately updating the price and restoring that item's stock count.
- **Step-by-Step User Notifications:** Sends an updated summary and running price notification after every selection step and after order confirmation or cancellation via the customer's chosen channel (`Console`, `E-mail`, or `SMS`).
- **Payment Imitation:** Supports paying via `Card`, `Wallet`, or `Cash on delivery`, allowing the customer to retry or change payment methods if validation declines a payment.
- **Multiple Orders in One Session:** Customers can place multiple sequential orders (`KB-0001`, `KB-0002`, ...) within a single session until they choose to exit or all keyboards sell out.

---

## 3. Design Patterns Used and Reasoning

### Creational Design Patterns
1. **Factory Method (`notification.NotificationChannel` hierarchy)**
   - **Classes:** `NotificationChannel` (abstract creator), `ConsoleChannel`, `EmailChannel`, `SmsChannel` (concrete creators), `Notification` (product interface), `ConsoleNotification`, `EmailNotification`, and `SmsNotificationAdapter` (concrete products).
   - **Why used:** At startup, the customer chooses how they want to receive notifications. `NotificationChannel` declares the abstract factory method `createNotification(Customer, String)` and invokes it inside `notifyCustomer(Customer, String)`. Each concrete channel decides which `Notification` object to instantiate, keeping `KeyboardOrderApp` decoupled from concrete notification delivery details and making it easy to add new channels without modifying order logic.
2. **Singleton (`order.OrderNumberGenerator` and `stock.StockManager`)**
   - **Classes:** `OrderNumberGenerator`, `StockManager`.
   - **Why used:** Across multiple orders in a session, the application must share one centralized order counter (`KB-0001`, `KB-0002`, ...) so IDs never duplicate, and one centralized inventory (`StockManager`) so stock deductions and restorations persist accurately from one order to the next.

### Structural Design Patterns
1. **Decorator (`customization.KeyboardDecorator` hierarchy)**
   - **Classes:** `Keyboard` (component interface), `BasicKeyboard`, `WirelessKeyboard`, `WiredKeyboard`, `CombinedKeyboard` (concrete components), `KeyboardDecorator` (abstract base decorator), `CustomKeycaps`, `CustomBacklight`, `CustomWireDesign`, and `BrandDecorator` (concrete decorators).
   - **Why used:** A keyboard can be combined with any valid subset of customizations and brands at runtime. Wrapping a `Keyboard` in `KeyboardDecorator` layers dynamically accumulates descriptions and surcharges without creating a combinatorial explosion of subclasses, and `getWrapped()` cleanly unwraps the outermost layer to support **Undo**.
2. **Adapter (`notification.SmsNotificationAdapter`)**
   - **Classes:** `Notification` (target interface), `ThirdPartySmsGateway` (adaptee), `SmsNotificationAdapter` (adapter).
   - **Why used:** `ThirdPartySmsGateway` represents an external SMS library with an incompatible `transmit(phoneNumber, payload)` method signature. `SmsNotificationAdapter` implements `Notification` and translates `send()` calls into `transmit(...)` so SMS delivery works seamlessly inside `NotificationChannel`.

### Behavioral Design Pattern
1. **Strategy (`payment.PaymentStrategy` hierarchy)**
   - **Classes:** `PaymentStrategy` (strategy interface), `CardPayment`, `WalletPayment`, `CashOnDeliveryPayment` (concrete strategies), and `Order` (context).
   - **Why used:** Customers can pay using different payment methods with different validation and processing rules, and can even switch payment methods before placing an order. `Order` holds a `PaymentStrategy` reference and delegates payment processing to `paymentStrategy.pay(getTotalPrice())` inside `processPayment()`, allowing payment algorithms to be swapped at runtime without `if/else` payment branches inside `Order`.

---

## 4. Git Log Usernames & Student ID Numbers

| Student ID | Student ID (No Leading Zeros) | Git Commit Author Name(s) in `git log` | GitHub Username |
| :--- | :--- | :--- | :--- |
| **00020270** | **20270** | `Dilya`, `Akhmedova Dilnoza` | `akutagawayep` |
| **00019810** | **19810** | `00019810` | `or04imaru` |
| **00021008** | **21008** | `Iamvengence7Batman` | `Iamvengence7Batman` |

---

## 5. Additional Notes & Assumptions
- **Entry Point:** Run `Main.main(String[] args)` located in `keyboardShop/src/Main.java` (compatible with JDK 17+).
- **Initial Stock Quantities:** At startup, `StockManager` initializes stock to:
  - Keyboards: `Wireless` = 3, `Wired` = 5, `Combined` = 2.
  - Customizations: `Custom keycaps` = 4, `Custom keyboard backlight` = 4, `Custom wire design` = 3.
  - Brands represent manufacturer tiers applied to the chosen base keyboard and do not have separate stock limits.
- **Input Validation:** All menu prompts validate numeric ranges and non-empty text inputs (`@` required in email, at least 7 digits/characters in phone number, non-empty card/wallet fields) so invalid user input never causes uncaught exceptions.
