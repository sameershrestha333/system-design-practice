package lld.problems.notification;

import java.io.UncheckedIOException;

public class RetryDecorator implements NotificationStrategy {

    private final NotificationStrategy notificationStrategy;

    public RetryDecorator(NotificationStrategy notificationStrategy) {
        this.notificationStrategy = notificationStrategy;
    }

    @Override
    public ChannelType getChannelType() {
        return notificationStrategy.getChannelType();
    }

    @Override
    public void send(User user, String message) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                notificationStrategy.send(user, message);
                return;
            } catch (UncheckedIOException e) {
                if (attempt == 3) {
                    throw e;
                }
                System.out.println("Attempt " + attempt + " failed . Retrying ... ");

            }

        }

    }
}
