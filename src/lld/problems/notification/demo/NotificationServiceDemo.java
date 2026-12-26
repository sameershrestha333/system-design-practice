package lld.problems.notification.demo;

import lld.problems.notification.*;

import java.util.List;

public class NotificationServiceDemo {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService(
                List.of(
                        new EmailNotification(),
                        new SmsNotification(),
                        new PushNotification()
                )
        );

        User sameer = new User("Sameer", List.of(ChannelType.EMAIL));
        String message = "Account Created";
        notificationService.notifyUser(sameer, message);

        User alex = new User("Alex",
                List.of(ChannelType.PUSH));
        notificationService.notifyUser(alex, "Order Confirmed");

    }
}
