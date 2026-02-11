public class SMSNotification implements NotificationService {
    @Override
    public void sendNotification(String message) {

        System.out.println("sms Notifications"+message);
    }
}
