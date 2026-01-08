package com.oplus.dmp.sdk.common.utils;

import androidx.annotation.Nullable;
import java.util.Collection;

/* loaded from: classes5.dex */
public class ExceptionUtil {
    private ExceptionUtil() {
    }

    public static <T extends Collection> void assertEqual(@Nullable T t, @Nullable T t2, String str) {
        int i;
        int i2 = 0;
        if (t == null) {
            i = 0;
        } else {
            i = t.size();
        }
        if (t2 != null) {
            i2 = t2.size();
        }
        if (i != i2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static <T> T assertNotNull(@Nullable T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }
}
