package lld.problems.notification;

import java.util.List;

public record User(
        String name,
        List<ChannelType> channelTypes) {
}
