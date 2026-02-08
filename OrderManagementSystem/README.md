# Order Management System

Бұл жоба интернет-дүкенге арналған **Order Management System (OMS)** болып табылады, Java тілінде жасалған және SOLID принциптерін қолданады.

## Функционалдар

- Қолданушыларға тапсырыс жасау
- Тапсырысқа тауарларды қосу
- Түрлі төлем тәсілдерін қолдану (Credit Card, PayPal, Bank Transfer)
- Түрлі жеткізу тәсілдері (Courier, Post, PickUpPoint)
- Клиенттерге хабарландыру жіберу (Email, SMS)
- Тапсырыс құнын есептеу, әр түрлі жеңілдіктерді қолдану (Percentage, Fixed Amount)
- SOLID принциптері бойынша архитектураланған: SRP, OCP, LSP, ISP, DIP

## Қолдану мысалы

```java
Order order = new Order();
order.addItem("Laptop", 1000);
order.addItem("Mouse", 50);

order.setPaymentMethod(new CreditCardPayment());
order.setDeliveryMethod(new CourierDelivery());

order.addNotification(new EmailNotification());
order.addNotification(new SmsNotification());

order.addDiscount(new PercentageDiscount(10));
order.addDiscount(new FixedAmountDiscount(20));

order.checkout();
