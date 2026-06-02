package qtrip.utils;

import java.util.UUID;

public class CommonUtils {
    public static String generateEmail() {
        return "user"
                + System.currentTimeMillis()
                + UUID.randomUUID().toString().replace("-", "").substring(0, 5)
                + "@test.com";
    }
}
