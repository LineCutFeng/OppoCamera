package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.FloatBuffer;

/* compiled from: BaseFilter.java */
/* loaded from: classes11.dex */
public abstract class np1 {
    public FloatBuffer b;
    public FloatBuffer c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;

    /* renamed from: a  reason: collision with root package name */
    public int f7691a = -1;
    public int l = 0;

    public final void a() {
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.j, 0);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9728);
        GLES20.glViewport(0, 0, this.g, this.h);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f7691a);
        c();
        e();
        b();
        GLES20.glEnableVertexAttribArray(this.e);
        GLES20.glEnableVertexAttribArray(this.f);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.e);
        GLES20.glDisableVertexAttribArray(this.f);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
    }

    public void b() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.i);
        GLES20.glUniform1i(this.d, 0);
    }

    public abstract void c();

    public final void d(int i, int i2) {
        this.g = i;
        this.h = i2;
        kg8.d("BaseFilter", "setTextureSize,mWidth:" + this.g + ", mHeight:" + this.h);
    }

    public abstract void e();
}
