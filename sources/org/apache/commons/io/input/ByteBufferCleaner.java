package org.apache.commons.io.input;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
final class ByteBufferCleaner {
    private static final Cleaner INSTANCE = getCleaner();

    /* loaded from: classes3.dex */
    public interface Cleaner {
        void clean(ByteBuffer byteBuffer);
    }

    /* loaded from: classes3.dex */
    public static final class Java8Cleaner implements Cleaner {
        private final Method cleanMethod;
        private final Method cleanerMethod;

        @Override // org.apache.commons.io.input.ByteBufferCleaner.Cleaner
        public void clean(ByteBuffer byteBuffer) {
            Object invoke = this.cleanerMethod.invoke(byteBuffer, new Object[0]);
            if (invoke != null) {
                this.cleanMethod.invoke(invoke, new Object[0]);
            }
        }

        private Java8Cleaner() {
            this.cleanMethod = Class.forName("sun.misc.Cleaner").getMethod("clean", new Class[0]);
            this.cleanerMethod = Class.forName("sun.nio.ch.DirectBuffer").getMethod("cleaner", new Class[0]);
        }
    }

    /* loaded from: classes3.dex */
    public static final class Java9Cleaner implements Cleaner {
        private final Method invokeCleaner;
        private final Object theUnsafe;

        @Override // org.apache.commons.io.input.ByteBufferCleaner.Cleaner
        public void clean(ByteBuffer byteBuffer) {
            this.invokeCleaner.invoke(this.theUnsafe, byteBuffer);
        }

        private Java9Cleaner() {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            this.theUnsafe = declaredField.get(null);
            this.invokeCleaner = cls.getMethod("invokeCleaner", ByteBuffer.class);
        }
    }

    public static void clean(ByteBuffer byteBuffer) {
        try {
            INSTANCE.clean(byteBuffer);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to clean direct buffer.", e);
        }
    }

    private static Cleaner getCleaner() {
        try {
            return new Java8Cleaner();
        } catch (Exception e) {
            try {
                return new Java9Cleaner();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to initialize a Cleaner.", e);
            }
        }
    }

    public static boolean isSupported() {
        if (INSTANCE != null) {
            return true;
        }
        return false;
    }
}
