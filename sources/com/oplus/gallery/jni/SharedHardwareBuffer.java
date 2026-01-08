package com.oplus.gallery.jni;

import android.hardware.HardwareBuffer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SharedHardwareBuffer {
    public static final Companion Companion = new Companion(null);
    private static final long INVALID_NATIVE_PTR = 0;
    private long nativePtr;

    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final native long createByHardwareBuffer(HardwareBuffer hardwareBuffer);

        private final native long createBySize(int i, int i2);

        @JvmStatic
        public final SharedHardwareBuffer create(int i, int i2) {
            long createBySize = createBySize(i, i2);
            if (createBySize == 0) {
                return null;
            }
            return new SharedHardwareBuffer(createBySize, null);
        }

        @JvmStatic
        public final SharedHardwareBuffer create(HardwareBuffer hardwareBuffer) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
            long createByHardwareBuffer = createByHardwareBuffer(hardwareBuffer);
            if (createByHardwareBuffer == 0) {
                return null;
            }
            return new SharedHardwareBuffer(createByHardwareBuffer, null);
        }
    }

    static {
        System.loadLibrary("sharedhardwarebuffer");
    }

    private SharedHardwareBuffer(long j) {
        this.nativePtr = j;
    }

    private final native boolean bindTexture(long j, int i, int i2);

    @JvmStatic
    public static final SharedHardwareBuffer create(int i, int i2) {
        return Companion.create(i, i2);
    }

    private final native int createFence(long j);

    private final native HardwareBuffer getHardwareBuffer(long j);

    private final native void release(long j, boolean z);

    public static /* synthetic */ void release$default(SharedHardwareBuffer sharedHardwareBuffer, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sharedHardwareBuffer.release(z);
    }

    private final native boolean waitFence(long j, int i);

    public final boolean bindTexture(int i, int i2) {
        return bindTexture(this.nativePtr, i, i2);
    }

    public final int createFence() {
        return createFence(this.nativePtr);
    }

    public final HardwareBuffer getHardwareBuffer() {
        return getHardwareBuffer(this.nativePtr);
    }

    public final void release() {
        release$default(this, false, 1, null);
    }

    public final boolean waitFence(int i) {
        return waitFence(this.nativePtr, i);
    }

    public /* synthetic */ SharedHardwareBuffer(long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(j);
    }

    @JvmStatic
    public static final SharedHardwareBuffer create(HardwareBuffer hardwareBuffer) {
        return Companion.create(hardwareBuffer);
    }

    public final void release(boolean z) {
        release(this.nativePtr, z);
    }
}
