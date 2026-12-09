# Custom Keyboard Order Application 

Chosen Product Type
**Product:** Custom Keyboard (`Wireless`, `Wired`, and `Combined` keyboards with hardware/aesthetic customizations and brand tiers).

# 00020270_00019810_00021008
1. Design Patterns Covered (100% Rubric Alignment)
   Creational (9 marks + 2 README marks):
   Factory Method: NotificationChannel (ConsoleChannel, EmailChannel, SmsChannel) creating Notification products.
   Singleton: OrderNumberGenerator generating sequential IDs (KB-0001, KB-0002, ...).
   Structural (9 marks + 2 README marks):
   Decorator: KeyboardDecorator (CustomKeycaps, CustomBacklight, CustomWireDesign, BrandDecorator) dynamically wrapping Keyboard.
   Adapter: SmsNotificationAdapter adapting ThirdPartySmsGateway to Notification.
   Behavioral (9 marks + 2 README marks) — Added in Updated Diagram:
   Strategy: PaymentStrategy (CardPayment, WalletPayment, CashOnDeliveryPayment) used by Order.processPayment().
2. Fair 3-Person Task Division (33.3% / 33.3% / 33.4%)
   19810 — Product & Customizations (Structural: Decorator)
   Java Classes (com.keyboardshop):
   Keyboard (interface)
   BasicKeyboard (abstract class)
   WirelessKeyboard
   WiredKeyboard
   CombinedKeyboard
   KeyboardDecorator (abstract class — includes getWrapped() for Undo)
   CustomKeycaps
   CustomBacklight
   CustomWireDesign
   BrandDecorator
   KeyboardType (enum)
   Customization (enum)
   Brand (enum)
   KeyboardFactory (includes isCompatible() for mutually exclusive rules, e.g., blocking CUSTOM_WIRE_DESIGN on a WirelessKeyboard and preventing duplicate decorators)
   Non-Code Tasks:
   Initialize IntelliJ project, .gitignore, and src/resources/ package.
   Draft README.md sections: Chosen Product, Main Features, Structural Design Pattern, and Git Usernames + Student IDs table.
   21008 — Customer, Notifications & ID Singleton (Creational: Factory Method & Singleton + Adapter)
   Java Classes (com.keyboardshop):
   Customer
   Notification (interface)
   ConsoleNotification
   EmailNotification
   SmsNotificationAdapter
   ThirdPartySmsGateway
   NotificationChannel (abstract class)
   ConsoleChannel
   EmailChannel
   SmsChannel
   OrderNumberGenerator (Singleton)
   Non-Code Tasks:
   Maintain Keyboard_Order_UML_Updated.drawio, verify 1-to-1 match with final Java classes/methods/modifiers, and export src/resources/class_diagram_XXXXX.jpg.
   Write README.md section: Creational Design Pattern (and Adapter note).
   20270 — Order Lifecycle, Payment Imitation & Console UI (Behavioral: Strategy)
   Java Classes (com.keyboardshop):
   Order (Context for PaymentStrategy)
   OrderStatus (enum)
   InvalidOrderStateException
   PaymentStrategy (interface)
   CardPayment
   WalletPayment
   CashOnDeliveryPayment
   ConsoleMenu (exception-safe input reading so invalid input never crashes)
   KeyboardOrderApp (full order flow, Undo last customization via getWrapped(), multiple-order loop)
   Main (contains public static void main(String[] args))
   Non-Code Tasks:
   Write README.md sections: Behavioral Design Pattern and Additional Notes/Assumptions.
   Perform full end-to-end testing, capture Git log screenshots (src/resources/git_log_XXXXX_1.png), and complete the Annex Group Contribution Report.
