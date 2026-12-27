package lld.problems.notification;

import java.util.Map;

public class NotificationFactory {

    private static final Map<ChannelType, NotificationStrategy> notificationFactoryMap = Map.of(
            ChannelType.EMAIL, new LoggingDecorator(new RetryDecorator(new EmailNotification())),
            ChannelType.SMS, new LoggingDecorator(new SmsNotification()),
            ChannelType.PUSH, new PushNotification()

    );

    private NotificationFactory() {

    }

    public static NotificationStrategy getInstance(ChannelType channelType) {
        if (!notificationFactoryMap.containsKey(channelType)) {
            throw new IllegalArgumentException("Invalid options");
        }

        return notificationFactoryMap.get(channelType);
    }
}
