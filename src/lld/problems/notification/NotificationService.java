package lld.problems.notification;

import java.util.List;

public class NotificationService {
    private final List<NotificationStrategy> notificationStrategies;

    public NotificationService(List<NotificationStrategy> notificationStrategies) {
        this.notificationStrategies = notificationStrategies;
    }

    public void notifyUser(User user, String message) {
        List<ChannelType> preferences = user.channelTypes();
        for (NotificationStrategy notificationStrategy : notificationStrategies) {
            var chanelType = notificationStrategy.getChannelType();

            if (preferences.contains(chanelType)) {
                notificationStrategy.send(user, message);
            }
        }
    }
}
