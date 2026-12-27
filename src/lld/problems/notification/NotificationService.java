package lld.problems.notification;

import java.util.List;

public class NotificationService {

    public void notifyUser(User user, String message) {

        List<ChannelType> preferences = user.channelTypes();
        for (ChannelType channelType : preferences) {
            NotificationStrategy notificationStrategy = NotificationFactory.getInstance(channelType);
            notificationStrategy.send(user, message);
        }
    }
}
