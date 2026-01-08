package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import com.oplus.gallery.jni.SharedHardwareBuffer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLContextRender.kt */
/* loaded from: classes9.dex */
public final class me8 extends Lambda implements Function1<ke8, HardwareBuffer> {
    final /* synthetic */ int $height;
    final /* synthetic */ HardwareBuffer $srcHardwareBuffer;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public me8(HardwareBuffer hardwareBuffer, int i, int i2) {
        super(1);
        this.$srcHardwareBuffer = hardwareBuffer;
        this.$width = i;
        this.$height = i2;
    }

    public final HardwareBuffer invoke(ke8 ke8) {
        Throwable th;
        SharedHardwareBuffer sharedHardwareBuffer;
        Intrinsics.checkNotNullParameter(ke8, "$this$runOnGLContext");
        SharedHardwareBuffer sharedHardwareBuffer2 = null;
        try {
            SharedHardwareBuffer create = SharedHardwareBuffer.create(this.$srcHardwareBuffer);
            if (create == null) {
                kg8.o("GLContextRender", "[resizeHardwareBuffer] error, create srcSharedBuffer null", null);
                this.$srcHardwareBuffer.close();
                return null;
            }
            try {
                SharedHardwareBuffer create2 = SharedHardwareBuffer.create(this.$width, this.$height);
                if (create2 == null) {
                    kg8.o("GLContextRender", "[resizeHardwareBuffer] error, create targetSharedBuffer null", null);
                    this.$srcHardwareBuffer.close();
                    create.release(true);
                    return null;
                }
                try {
                    ne8.a(ke8, create, create2, this.$width, this.$height);
                    HardwareBuffer hardwareBuffer = create2.getHardwareBuffer();
                    this.$srcHardwareBuffer.close();
                    create.release(true);
                    create2.release(false);
                    return hardwareBuffer;
                } catch (Throwable th2) {
                    th = th2;
                    sharedHardwareBuffer2 = create2;
                    sharedHardwareBuffer = sharedHardwareBuffer2;
                    sharedHardwareBuffer2 = create;
                    this.$srcHardwareBuffer.close();
                    if (sharedHardwareBuffer2 != null) {
                        sharedHardwareBuffer2.release(true);
                    }
                    if (sharedHardwareBuffer != null) {
                        sharedHardwareBuffer.release(false);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            sharedHardwareBuffer = null;
        }
    }
}
