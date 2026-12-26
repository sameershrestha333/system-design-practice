package lld.problems.notification;

public class EmailNotification implements NotificationStrategy {

    @Override
    public ChannelType getChannelType() {
        return ChannelType.EMAIL;
    }

    @Override
    public void send(User user, String message) {
        System.out.println("Email to : " + user.name() + " , message : " + message);
    }
}
