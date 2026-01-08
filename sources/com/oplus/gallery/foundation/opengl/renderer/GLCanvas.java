package com.oplus.gallery.foundation.opengl.renderer;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.aiunit.vision.j4a;
import com.oplus.aiunit.vision.qe8;

/* loaded from: classes9.dex */
public interface GLCanvas {

    /* loaded from: classes9.dex */
    public enum StencilCondition {
        GL_NEVER,
        GL_ALWAYS,
        GL_LESS,
        GL_LEQUAL,
        GL_EQUAL,
        GL_NOTEQUAL,
        GL_GEQUAL,
        GL_GREATER
    }

    /* loaded from: classes9.dex */
    public enum StencilOperation {
        GL_KEEP,
        GL_ZERO,
        GL_REPLACE,
        GL_INCR,
        GL_INCR_WRAP,
        GL_DECR,
        GL_DECR_WRAP,
        GL_INVERT
    }

    /* loaded from: classes9.dex */
    public interface a {
        void onPause();

        void onResume();
    }

    void a(j4a j4a, int i, int i2, Bitmap bitmap, int i3, int i4);

    void b(int i);

    void c(j4a j4a, int i, int i2, int i3, int i4);

    void d(RectF rectF, RectF rectF2, j4a j4a);

    void e(float f, float f2);

    void f(int i);

    boolean g();

    int getError();

    void h(j4a j4a);

    void i(j4a j4a, Bitmap bitmap);

    void j();

    boolean k(j4a j4a);

    void l(int i);

    void m(float f);

    qe8 n();

    void o(j4a j4a, int i, int i2);
}
