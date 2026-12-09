package com.revo;

import java.time.ZoneOffset;
import java.util.TimeZone;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RevoApplication {

    public static void main(String[] args) {
        // The PostgreSQL driver uses the JVM time zone for its sessions.
        TimeZone.setDefault(TimeZone.getTimeZone(ZoneOffset.UTC));
        SpringApplication.run(RevoApplication.class, args);
    }
}
