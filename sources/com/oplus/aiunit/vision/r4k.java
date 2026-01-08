package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.baidu.mapauto.auth.net.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShaderHelper.kt */
/* loaded from: classes9.dex */
public final class r4k {

    /* renamed from: a  reason: collision with root package name */
    public static final FloatBuffer f9274a = a(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
    public static final FloatBuffer b = a(new float[]{0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f});
    public static int c;

    public static FloatBuffer a(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, a.b);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        Intrinsics.checkNotNullExpressionValue(asFloatBuffer, "asFloatBuffer(...)");
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    public static void b(int[] iArr, int[] iArr2) {
        GLES20.glDeleteTextures(iArr2.length, iArr2, 0);
        GLES20.glDeleteFramebuffers(iArr.length, iArr, 0);
        GLES20.glBindFramebuffer(36160, 0);
        int length = iArr2.length;
        for (int i = 0; i < length; i++) {
            iArr2[i] = 0;
            iArr[i] = 0;
        }
        kg8.e("ShaderHelper", "[unBindFBO]: FBO unbind.", null);
    }
}
