package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;

/* compiled from: IOUtils.java */
/* loaded from: classes10.dex */
public final class yfa {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void b(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void c(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            a(closeable);
        }
    }

    public static void d(MappedByteBuffer mappedByteBuffer) {
        if (mappedByteBuffer == null) {
            kg8.I("IOUtils", "[unmapByteBuffer] buffer is null");
            return;
        }
        try {
            Method method = mappedByteBuffer.getClass().getMethod("cleaner", new Class[0]);
            method.setAccessible(true);
            Method method2 = Class.forName("sun.misc.Cleaner").getMethod("clean", new Class[0]);
            method2.setAccessible(true);
            method2.invoke(method.invoke(mappedByteBuffer, new Object[0]), new Object[0]);
        } catch (Throwable th) {
            kg8.o("IOUtils", "[unmapByteBuffer] Throwable:", th);
        }
    }
}
