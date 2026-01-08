package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.GLES30;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: GLDataBuffer.kt */
/* loaded from: classes9.dex */
public final class oe8 {
    public static final float[] d = {-1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, -1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f};
    public static final int[] e = {0, 1, 2, 1, 3, 2};

    /* renamed from: a  reason: collision with root package name */
    public final int[] f8011a;
    public final int[] b;
    public final int[] c;

    public oe8() {
        Buffer position = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder()).asFloatBuffer().put(d).position(0);
        Buffer position2 = ByteBuffer.allocateDirect(24).order(ByteOrder.nativeOrder()).asIntBuffer().put(e).position(0);
        int[] iArr = new int[1];
        this.f8011a = iArr;
        int[] iArr2 = new int[1];
        this.b = iArr2;
        int[] iArr3 = new int[1];
        this.c = iArr3;
        GLES20.glGenBuffers(1, iArr3, 0);
        GLES30.glGenVertexArrays(1, iArr, 0);
        GLES20.glGenBuffers(1, iArr2, 0);
        GLES30.glBindVertexArray(iArr[0]);
        GLES20.glBindBuffer(34962, iArr2[0]);
        GLES20.glBufferData(34962, position.capacity() * 4, position, 35044);
        GlUtil.a();
        GLES20.glBindBuffer(34963, iArr3[0]);
        GLES20.glBufferData(34963, position2.capacity() * 4, position2, 35044);
        GlUtil.a();
        GLES20.glVertexAttribPointer(0, 3, 5126, false, 20, 0);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 20, 12);
        GLES20.glEnableVertexAttribArray(1);
        GLES20.glBindBuffer(34962, 0);
        GLES30.glBindVertexArray(0);
        GLES20.glBindBuffer(34963, 0);
        GlUtil.a();
    }

    public static void b() {
        GLES20.glBindBuffer(34962, 0);
        GLES30.glBindVertexArray(0);
        GLES20.glBindBuffer(34963, 0);
        GlUtil.a();
    }

    public final void a() {
        GLES30.glDeleteVertexArrays(1, new int[]{this.f8011a[0]}, 0);
        GLES20.glDeleteBuffers(1, new int[]{this.b[0]}, 0);
        GLES20.glDeleteBuffers(1, new int[]{this.c[0]}, 0);
        GlUtil.a();
    }
}
