package com.google.crypto.tink.shaded.protobuf;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class Android {
    private static final boolean IS_ROBOLECTRIC;
    private static final Class<?> MEMORY_CLASS = getClassForName("libcore.io.Memory");

    static {
        boolean z;
        if (getClassForName("org.robolectric.Robolectric") != null) {
            z = true;
        } else {
            z = false;
        }
        IS_ROBOLECTRIC = z;
    }

    private static <T> Class<T> getClassForName(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class<?> getMemoryClass() {
        return MEMORY_CLASS;
    }

    public static boolean isOnAndroidDevice() {
        if (MEMORY_CLASS == null || IS_ROBOLECTRIC) {
            return false;
        }
        return true;
    }
}
