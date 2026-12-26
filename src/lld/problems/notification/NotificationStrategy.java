package lld.problems.notification;

public interface NotificationStrategy {
    ChannelType getChannelType();

    void send(User user, String message);
}
