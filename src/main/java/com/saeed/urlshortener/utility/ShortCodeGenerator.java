package com.saeed.urlshortener.utility;

import java.security.SecureRandom;

public class ShortCodeGenerator {

    private static final String BASE62 =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final int CODE_LENGTH = 7;

    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generate() {

        StringBuilder code = new StringBuilder(CODE_LENGTH);

        for (int i = 0; i < CODE_LENGTH; i++) {

            int index = RANDOM.nextInt(BASE62.length());

            code.append(BASE62.charAt(index));
        }

        return code.toString();
    }
}