package utils;

import java.util.UUID;

public class RandomUtils {

    public static String getRandomName() {
        return "Frontline_" + UUID.randomUUID().toString().substring(0, 5);
    }
}