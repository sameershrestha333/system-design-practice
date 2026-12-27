package lld.problems.notification.demo;

import lld.problems.notification.ChannelType;
import lld.problems.notification.NotificationService;
import lld.problems.notification.User;

import java.util.List;

public class NotificationServiceDemo {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();

        User sameer = new User("Sameer", List.of(ChannelType.EMAIL));
        String message = "Account Created";
        notificationService.notifyUser(sameer, message);

        System.out.println("\n *********************");

        User alex = new User("Alex", List.of(ChannelType.PUSH));
        notificationService.notifyUser(alex, "Order Confirmed");

    }
}
