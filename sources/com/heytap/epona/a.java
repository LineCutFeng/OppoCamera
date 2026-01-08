package com.heytap.epona;

import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.k0c;

/* compiled from: ParcelableException.java */
/* loaded from: classes6.dex */
public final class a extends RuntimeException {
    private static final String TAG = "ParcelableException";

    private a(Throwable th) {
        super(th);
    }

    public static a create(ExceptionInfo exceptionInfo) {
        String name = exceptionInfo.getName();
        String message = exceptionInfo.getMessage();
        try {
            Class<?> cls = Class.forName(name);
            if (Throwable.class.isAssignableFrom(cls)) {
                return new a((Throwable) cls.getConstructor(String.class).newInstance(message));
            }
        } catch (ReflectiveOperationException e) {
            k0c.c(TAG, e.toString(), new Object[0]);
        }
        return new a(new RuntimeException(fq.a(name, ": ", message)));
    }

    public <T extends Throwable> void maybeRethrow(Class<T> cls) {
        if (cls.isAssignableFrom(getCause().getClass())) {
            throw getCause();
        }
    }
}
