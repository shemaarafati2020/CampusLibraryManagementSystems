package com.university.library.util;

public class AppLogger {
    public static void logInfo(String msg) {
        System.out.println("[INFO] " + msg);
    }

    public static void logError(String msg, Exception e) {
        System.err.println("[ERROR] " + msg);
        if (e != null) e.printStackTrace(System.err);
    }
}
