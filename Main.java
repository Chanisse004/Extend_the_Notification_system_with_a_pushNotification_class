public class Main {
    public static void main(String[] args){

/*Bird bird = new Bird();
bird.makeSound();
bird.fly();
System.out.println();

Animal dog = new Dog();
Animal cat = new Cat();

dog.makeSound();
cat.makeSound();
 */

/*PaymentProcessor processor = new PaymentProcessor();
CreditCard myCard = new CreditCard("1234-5678-9012-3456", 120);
PayPal myPayPal = new PayPal("user@gmail.com", 50);
Bitcoin myBitcoin = new Bitcoin("1A3x9ZkQwBitcoinWallet", 300 );

processor.processPayment(myCard);
processor.processPayment(myPayPal);
processor.processPayment(myBitcoin);
*/

        NotificationService email = new EmailNotification();
        NotificationService sms = new SMSNotification();
        NotificationService push = new PushNotification();

        email.sendNotification("Welcome to our service!");
        sms.sendNotification("Your OTP is 8922");
        push.sendNotification("You have a new message!");


        push.logNotification("successfully pushed .");

    }
}
