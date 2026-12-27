package lld.problems.notification;

public class LoggingDecorator implements NotificationStrategy {

    private final NotificationStrategy notificationStrategy;

    public LoggingDecorator(NotificationStrategy notificationStrategy) {
        this.notificationStrategy = notificationStrategy;
    }

    @Override
    public ChannelType getChannelType() {
        return notificationStrategy.getChannelType();
    }

    @Override
    public void send(User user, String message) {
        System.out.println("Sending " + getChannelType() + " notification");
        notificationStrategy.send(user, message);
        System.out.println("Notification sent successfully");
    }
}
