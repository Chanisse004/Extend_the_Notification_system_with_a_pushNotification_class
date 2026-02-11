public interface NotificationService {
    void sendNotification(String message);
    default  void logNotification(String message){

        System.out.println("logging notification "+message);

    }
}
