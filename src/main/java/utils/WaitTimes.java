package utils;

import java.time.Duration;

public class WaitTimes {

    public final Duration BRIEF_WAIT =
            Duration.ofSeconds(Long.parseLong(System.getProperty("wait.brief", "2")));

    public final Duration SHORT_WAIT =
            Duration.ofSeconds(Long.parseLong(System.getProperty("wait.short", "5")));

    public final Duration DEFAULT_WAIT =
            Duration.ofSeconds(Long.parseLong(System.getProperty("wait.default", "10")));

    public final Duration MEDIUM_WAIT =
            Duration.ofSeconds(Long.parseLong(System.getProperty("wait.medium", "20")));

    public final Duration LONG_WAIT =
            Duration.ofSeconds(Long.parseLong(System.getProperty("wait.long", "30")));

    public final Duration UNREASONABLE_WAIT =
            Duration.ofSeconds(Long.parseLong(System.getProperty("wait.unreasonable", "60")));

    public final Duration LUDICROUS_WAIT =
            Duration.ofSeconds(Long.parseLong(System.getProperty("wait.ludicrous", "120")));
}