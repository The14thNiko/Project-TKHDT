public class NotificationService {
    public Notification post(String title, String content) {
        Notification notification = new Notification(DataStore.nextNotificationId(), title, content);
        DataStore.NOTIFICATIONS.add(notification);
        return notification;
    }
}