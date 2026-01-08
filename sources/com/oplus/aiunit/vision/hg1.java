package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.GLU;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.re8;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoMosaicSaveJob.kt */
/* loaded from: classes10.dex */
public final class hg1 implements re8.a<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    public final yyl f5047a;
    public final yyl b;

    public hg1(yyl yyl, yyl yyl2) {
        Intrinsics.checkNotNullParameter(yyl, "srcTexture");
        Intrinsics.checkNotNullParameter(yyl2, "overLayTexture");
        this.f5047a = yyl;
        this.b = yyl2;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "jc");
        return true;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final Object b(re8.c cVar) {
        boolean z;
        ByteBuffer byteBuffer;
        if (cVar.b) {
            kg8.e("AutoMosaicSaveJob", "onRun, cancelled!", null);
            return null;
        }
        pe8 pe8 = cVar.d;
        if (pe8 == null) {
            kg8.e("AutoMosaicSaveJob", "onRun, canvas is null!", null);
            return null;
        }
        if (!this.f5047a.g()) {
            this.f5047a.n(pe8);
        }
        if (!this.b.g()) {
            this.b.n(pe8);
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        int[] iArr = new int[4];
        if (glIsEnabled) {
            GLES20.glDisable(3089);
            pe8.q();
        }
        int i = 0;
        GLES20.glGetIntegerv(2978, iArr, 0);
        int i2 = 1;
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        yyl yyl = this.b;
        int f = yyl.f();
        int d = yyl.d();
        FloatBuffer floatBuffer = r4k.f9274a;
        Intrinsics.checkNotNullParameter(iArr3, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(iArr2, TypedValues.AttributesType.S_FRAME);
        if (r4k.c != 0) {
            r4k.c = 0;
            float f2 = ((float) 0) / 255.0f;
            GLES20.glClearColor(f2, f2, f2, f2);
        }
        Intrinsics.checkNotNullParameter("bindFbo1..................", TriggerEvent.NOTIFICATION_TAG);
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Throwable th = new Throwable();
            kg8.l("ColorSpaceFilter", 3, "bindFbo1..................  GL error: " + GLU.gluErrorString(glGetError), th);
            i2 = 1;
            i = 0;
        }
        GLES20.glGenFramebuffers(i2, iArr2, i);
        GLES20.glGenTextures(i2, iArr3, i);
        GLES20.glBindTexture(3553, iArr3[i]);
        GLES20.glTexImage2D(3553, 0, 6408, f, d, 0, 6408, 5121, null);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr3[0], 0);
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus != 36053) {
            StringBuilder a2 = be8.a("bindFBO: Buffer binding failed! status: ", glCheckFramebufferStatus, ", hex: ");
            a2.append(Integer.toHexString(glCheckFramebufferStatus));
            a2.append("glError: ");
            a2.append(GLES20.glGetError());
            kg8.e("ShaderHelper", a2.toString(), null);
            z = false;
        } else {
            kg8.e("ShaderHelper", "[bindFBO]: Buffer binding successful!", null);
            z = true;
        }
        if (z) {
            int[] iArr4 = new int[4];
            boolean glIsEnabled2 = GLES20.glIsEnabled(3089);
            GLES20.glGetIntegerv(2978, iArr4, 0);
            int i3 = iArr4[2];
            int i4 = iArr4[3];
            pe8.Y(f, d);
            pe8.l(3);
            GLES20.glDisable(3089);
            pe8.F(this.f5047a.f12773a, yyl.f12773a, f, d);
            pe8.j();
            byteBuffer = ByteBuffer.allocate(f * d * 4);
            GLES20.glReadPixels(0, 0, f, d, 6408, 5121, byteBuffer);
            kg8.o("AutoMosaicSaveJob", "createBitmapFromGLSurface: read pixels done, copying buffer to array.", null);
            if (glIsEnabled2) {
                GLES20.glEnable(3089);
            }
            pe8.Y(i3, i4);
            r4k.b(iArr2, iArr3);
        } else {
            r4k.b(iArr2, iArr3);
            byteBuffer = null;
        }
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        pe8.q();
        if (glIsEnabled) {
            GLES20.glEnable(3089);
            pe8.q();
        }
        GLES20.glBlendFunc(1, 771);
        pe8.q();
        xn.c(currentTimeMillis, new StringBuilder("onRun, time: "), "AutoMosaicSaveJob", null);
        return byteBuffer;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
