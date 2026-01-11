package com.quicklodge.util;

public class Constants {
    
    public static final String DEFAULT_ROLE = "ROLE_USER";
    public static final int JWT_EXPIRATION_MS = 86400000; // 24 hours
    public static final int PASSWORD_MIN_LENGTH = 6;
    public static final int USERNAME_MIN_LENGTH = 3;
    public static final int USERNAME_MAX_LENGTH = 50;
    
    private Constants() {
    }
}
