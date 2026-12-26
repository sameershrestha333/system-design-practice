package lld.problems.notification;

public class PushNotification implements NotificationStrategy {

    @Override
    public void send(User user, String message) {
        System.out.println("Push to : " + user.name() + " , message : " + message);
    }

    @Override
    public ChannelType getChannelType() {
        return ChannelType.PUSH;
    }
}
