package com.oplus.aiunit.aikit.base.http.utils;

/* loaded from: classes6.dex */
public class StringTools {
    public static boolean isAscii(String str) {
        for (char c : str.toCharArray()) {
            if (c > 127) {
                return false;
            }
        }
        return true;
    }

    public static String[] split(String str, String str2) {
        return str.split(str2);
    }
}
