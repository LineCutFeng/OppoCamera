package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;

/* compiled from: Texture.java */
/* loaded from: classes10.dex */
public final class yyl {

    /* renamed from: a  reason: collision with root package name */
    public rm4 f12773a;
    public final RectF b;
    public final RectF c;
    public Bitmap d;
    public int e;
    public boolean f;
    public Bitmap.Config g;

    public yyl(pe8 pe8, int i, int i2, int i3) {
        this.f12773a = null;
        RectF rectF = new RectF();
        this.b = rectF;
        this.c = new RectF();
        this.d = null;
        this.e = 0;
        this.f = false;
        this.g = Bitmap.Config.ARGB_8888;
        this.f12773a = new a(pe8, i, i2, i3);
        rectF.set(0.0f, 0.0f, (float) i2, (float) i3);
    }

    public final void a(pe8 pe8) {
        if (!this.f12773a.u()) {
            this.f12773a.x(pe8);
        }
        RectF rectF = this.b;
        this.f12773a.l(pe8, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
    }

    public final void b(uf8 uf8) {
        boolean u = this.f12773a.u();
        RectF rectF = this.b;
        RectF rectF2 = this.c;
        if (!u) {
            this.f12773a.y(uf8);
            kg8.e("Texture", "[drawCropTexture],mTexture invalidate id: " + this.f12773a.getId() + ",mTexture:w-h" + this.f12773a.getWidth() + "-" + this.f12773a.getHeight() + " mDisplayBounds->" + rectF + ",mCropBounds->" + rectF2, null);
        }
        this.f12773a.m(uf8, rectF2, rectF);
    }

    public final synchronized int c() {
        if (!g()) {
            return 0;
        }
        int i = this.e;
        if (i != 0) {
            return i;
        }
        return this.f12773a.getId();
    }

    public final int d() {
        return this.f12773a.getHeight();
    }

    public final synchronized int e() {
        if (!g()) {
            return 0;
        }
        return this.f12773a.getId();
    }

    public final int f() {
        return this.f12773a.getWidth();
    }

    public final boolean g() {
        return this.f12773a.u();
    }

    public final synchronized boolean h() {
        int i;
        if (g() && (i = this.e) != 0) {
            if (i != this.f12773a.getId()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void i() {
        int id = this.f12773a.getId();
        if (!this.f) {
            if (this.e != 0) {
                rm4 rm4 = this.f12773a;
                GLCanvas gLCanvas = rm4.i;
                if (gLCanvas != null) {
                    gLCanvas.k(rm4);
                }
                this.f12773a.e = this.e;
            }
            this.f12773a.o();
            kg8.e("Texture", "release, id: " + id + ", mBackupId: " + this.e, null);
            this.e = 0;
        } else if (this.e != 0) {
            this.f12773a.o();
            kg8.e("Texture", "release, id: " + id, null);
        } else {
            rm4 rm42 = this.f12773a;
            rm42.e = 0;
            rm42.o();
        }
    }

    public final synchronized void j() {
        if (g()) {
            int id = this.f12773a.getId();
            int i = this.e;
            if (i != 0) {
                if (!this.f) {
                    rm4 rm4 = this.f12773a;
                    rm4.e = i;
                    GLCanvas gLCanvas = rm4.i;
                    if (gLCanvas != null) {
                        gLCanvas.k(rm4);
                    }
                }
                this.f12773a.e = id;
                this.f = false;
                kg8.e("Texture", "releaseBackupId, mBackupId: " + this.e, null);
            }
            this.e = 0;
        } else {
            kg8.K("Texture", "releaseBackupId, content is invalid.", null);
        }
    }

    public final synchronized void k(boolean z) {
        rm4 rm4;
        GLCanvas gLCanvas;
        if (g() && this.e != 0) {
            if (z && (gLCanvas = (rm4 = this.f12773a).i) != null) {
                gLCanvas.k(rm4);
            }
            this.f12773a.e = this.e;
            this.e = 0;
            kg8.e("Texture", "revert, id: " + this.f12773a.getId(), null);
        }
    }

    public final void l(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.d = bitmap;
        this.f12773a.p(width, height);
        this.b.set(0.0f, 0.0f, (float) width, (float) height);
    }

    public final synchronized boolean m(int i) {
        if (!g() || i == 0) {
            return false;
        }
        if (this.e == 0) {
            this.e = this.f12773a.getId();
        }
        this.f12773a.e = i;
        return true;
    }

    public final void n(pe8 pe8) {
        Bitmap bitmap = this.d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.b.set(0.0f, 0.0f, (float) this.d.getWidth(), (float) this.d.getHeight());
            this.f12773a.x(pe8);
            this.d = null;
            kg8.b("Texture", 3, "<upload>, id: " + this.f12773a.getId());
        }
    }

    public final String toString() {
        return String.format("Texture [backupId = %d, id = %d, size = (%d, %d), isContentValid = %s, bitmap = %s, this = %s]", Integer.valueOf(this.e), Integer.valueOf(this.f12773a.getId()), Integer.valueOf(f()), Integer.valueOf(d()), Boolean.valueOf(g()), this.d, super.toString());
    }

    public yyl(yyl yyl) {
        this.f12773a = null;
        RectF rectF = new RectF();
        this.b = rectF;
        this.c = new RectF();
        this.d = null;
        this.e = 0;
        this.f = false;
        this.g = Bitmap.Config.ARGB_8888;
        Bitmap bitmap = yyl.d;
        if (bitmap == null) {
            GLCanvas gLCanvas = yyl.f12773a.i;
            int e = yyl.e();
            int f = yyl.f();
            int d = yyl.d();
            this.f12773a = new a(gLCanvas, e, f, d);
            rectF.set(0.0f, 0.0f, (float) f, (float) d);
            this.f = true;
        } else {
            this.d = bitmap;
            this.f12773a = new b();
        }
        this.f12773a.j = yyl.f12773a.j;
        synchronized (this) {
            this.e = yyl.e;
        }
    }

    /* compiled from: Texture.java */
    /* loaded from: classes10.dex */
    public static class a extends rm4 {
        public a(GLCanvas gLCanvas, int i, int i2, int i3) {
            this.i = gLCanvas;
            if (i == 0) {
                kg8.o("CommonTexture", "setup, invalid texture and would show black!", null);
            }
            p(i2, i3);
            this.e = i;
            this.f = 1;
            this.u = true;
        }

        @Override // com.oplus.aiunit.vision.rm4
        public final dsa D() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.w6n
        public final Bitmap w() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.rm4
        public final void C(dsa dsa) {
        }

        @Override // com.oplus.aiunit.vision.w6n
        public final void v(Bitmap bitmap) {
        }
    }

    /* compiled from: Texture.java */
    /* loaded from: classes10.dex */
    public class b extends rm4 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.rm4
        public final dsa D() {
            Bitmap bitmap = yyl.this.d;
            if (bitmap != null) {
                return new dsa(bitmap, null);
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.zy1
        public final void p(int i, int i2) {
            this.f13182a = i;
            this.b = i2;
            if (i <= 0 || i >= 1073741824) {
                if (!(i == 0 || i == -1)) {
                    d3c.a(be8.a("setSize, width:", i, " invalid! , mTextureWidth:"), this.g, "Texture", null);
                }
                this.g = 0;
            } else {
                this.g = i;
            }
            if (i2 <= 0 || i2 >= 1073741824) {
                if (!(i2 == 0 || i2 == -1)) {
                    d3c.a(be8.a("setSize, height:", i2, " invalid! , mTextureHeight:"), this.h, "Texture", null);
                }
                this.h = 0;
                return;
            }
            this.h = this.b;
        }

        @Override // com.oplus.aiunit.vision.w6n
        public final Bitmap w() {
            return yyl.this.d;
        }

        @Override // com.oplus.aiunit.vision.rm4
        public final void C(dsa dsa) {
        }

        @Override // com.oplus.aiunit.vision.w6n
        public final void v(Bitmap bitmap) {
        }
    }

    public yyl(Bitmap bitmap) {
        this.f12773a = null;
        this.b = new RectF();
        this.c = new RectF();
        this.d = null;
        this.e = 0;
        this.f = false;
        this.g = Bitmap.Config.ARGB_8888;
        this.d = bitmap;
        this.f12773a = new b();
    }
}
