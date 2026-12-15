package fr.esgi.cleancode.reviewercode.fixtures;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

@TestConfiguration
public class FixedClockConfiguration {

    public static final String TODAY = "2026-03-10";

    @Bean
    @Primary
    public Clock fixedClock() {
        return Clock.fixed(Instant.parse(TODAY + "T10:00:00Z"), ZoneOffset.UTC);
    }
}
