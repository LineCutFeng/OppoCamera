package com.platform.usercenter.tools.datastructure;

/* loaded from: classes4.dex */
public final class ArrayUtil {
    private ArrayUtil() {
    }

    public static <T> boolean isNullOrEmpty(T[] tArr) {
        if (tArr == null || tArr.length == 0) {
            return true;
        }
        return false;
    }
}
