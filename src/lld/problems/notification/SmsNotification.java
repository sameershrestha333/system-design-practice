package lld.problems.notification;

public class SmsNotification implements NotificationStrategy {

    @Override
    public void send(User user, String message) {
        System.out.println("SMS to : " + user.name() + " , message : " + message);
    }

    @Override
    public ChannelType getChannelType() {
        return ChannelType.SMS;
    }
}
