package com.club.util;

public final class JournalDetailsUtil {

    private static final int MAX_LEN = 500;

    private JournalDetailsUtil() {
    }

    public static String resumeErreur(Throwable e) {
        if (e == null) {
            return null;
        }
        String m = e.getMessage();
        if (m == null || m.isBlank()) {
            return e.getClass().getSimpleName();
        }
        return m.length() > MAX_LEN ? m.substring(0, MAX_LEN) : m;
    }
}
