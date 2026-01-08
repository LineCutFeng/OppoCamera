package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: BasicTexture.java */
/* loaded from: classes10.dex */
public abstract class zy1 implements j4a {
    public static final int l = m6m.g;
    public static final ThreadLocal m = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    public int f13182a;
    public int b;
    public u18 c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public GLCanvas i;
    public ColorSpace j;
    public boolean k;

    public zy1(int i) {
        this.f13182a = -1;
        this.b = -1;
        this.c = null;
        this.d = false;
        new ArrayList();
        this.j = null;
        this.i = null;
        this.e = 0;
        this.f = 0;
        this.c = new u18();
    }

    @Override // com.oplus.aiunit.vision.j4a
    public final boolean a() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.j4a
    @Nullable
    public SurfaceTexture c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.j4a
    public final void d() {
        n();
    }

    @Override // com.oplus.aiunit.vision.j4a
    public int f() {
        return this.h;
    }

    public final void finalize() {
        ThreadLocal threadLocal = m;
        threadLocal.set(zy1.class);
        o();
        threadLocal.set(null);
    }

    @Override // com.oplus.aiunit.vision.j4a
    public boolean g(GLCanvas gLCanvas) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.koa
    public int getHeight() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.j4a
    public int getId() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.koa
    public int getWidth() {
        return this.f13182a;
    }

    @Override // com.oplus.aiunit.vision.j4a
    public final boolean h() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.j4a
    @Nullable
    public Surface i() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.j4a
    public int j() {
        return this.g;
    }

    public final void k(int i, int i2, uf8 uf8) {
        if (this.c != null) {
            u18.a(uf8, this);
        }
        uf8.c(this, i, i2, getWidth(), getHeight());
    }

    public void l(GLCanvas gLCanvas, int i, int i2, int i3, int i4) {
        if (this.c != null) {
            u18.a(gLCanvas, this);
        }
        gLCanvas.c(this, i, i2, i3, i4);
    }

    public void m(GLCanvas gLCanvas, RectF rectF, RectF rectF2) {
        if (this.c != null) {
            u18.a(gLCanvas, this);
        }
        gLCanvas.d(rectF, rectF2, this);
    }

    public final void n() {
        GLCanvas gLCanvas = this.i;
        if (gLCanvas != null && h()) {
            gLCanvas.f(this.e);
            this.e = -1;
        }
        reset();
    }

    public void o() {
        n();
    }

    public void p(int i, int i2) {
        this.f13182a = i;
        this.b = i2;
        if (i <= 0 || i >= 1073741824) {
            if (!(i == 0 || i == -1)) {
                StringBuilder a2 = be8.a("setSize, width:", i, " invalid! , mTextureWidth:");
                a2.append(this.g);
                kg8.d("BasicTexture", a2.toString());
            }
            this.g = 0;
        } else {
            this.g = i;
        }
        if (i2 <= 0 || i2 >= 1073741824) {
            if (!(i2 == 0 || i2 == -1)) {
                StringBuilder a3 = be8.a("setSize, height:", i2, " invalid! , mTextureHeight:");
                a3.append(this.h);
                kg8.d("BasicTexture", a3.toString());
            }
            this.h = 0;
        } else {
            this.h = this.b;
        }
        int i3 = this.g;
        int i4 = l;
        if (i3 > i4 || this.h > i4) {
            kg8.I("BasicTexture", String.format(Locale.ENGLISH, "setSize, width: %d, height: %d, texture is too large: %d x %d, the max texture size is %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(i4)));
        }
    }

    @Override // com.oplus.aiunit.vision.j4a
    public void reset() {
        this.f = 0;
        this.i = null;
    }

    public zy1() {
        this(0);
    }

    @Override // com.oplus.aiunit.vision.j4a
    public final void e() {
    }
}
