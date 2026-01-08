package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import java.util.HashMap;
import java.util.function.Function;

/* compiled from: UploadedTexture.java */
/* loaded from: classes10.dex */
public abstract class w6n extends zy1 {
    public static final HashMap<a, Bitmap> r = new HashMap<>();
    public static final a s = new a();
    public static int t;
    public Bitmap n;
    public volatile boolean o = true;
    public volatile boolean p = false;
    public boolean q = true;

    /* compiled from: UploadedTexture.java */
    /* loaded from: classes10.dex */
    public static class a implements Cloneable {

        /* renamed from: a  reason: collision with root package name */
        public boolean f11585a;
        public Bitmap.Config b;
        public int c;

        /* renamed from: a */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new AssertionError(e);
            }
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f11585a == aVar.f11585a && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            int hashCode = this.b.hashCode() ^ this.c;
            if (this.f11585a) {
                return hashCode;
            }
            return -hashCode;
        }
    }

    public w6n(int i) {
        super(0);
    }

    public static Bitmap s(boolean z, Bitmap.Config config, int i) {
        Bitmap bitmap;
        a aVar = s;
        aVar.f11585a = z;
        aVar.b = config;
        aVar.c = i;
        HashMap<a, Bitmap> hashMap = r;
        Bitmap bitmap2 = hashMap.get(aVar);
        if (bitmap2 != null) {
            return bitmap2;
        }
        if (z) {
            bitmap = Bitmap.createBitmap(1, i, config);
        } else {
            bitmap = Bitmap.createBitmap(i, 1, config);
        }
        hashMap.put(aVar.clone(), bitmap);
        return bitmap;
    }

    @Override // com.oplus.aiunit.vision.j4a
    public boolean b(GLCanvas gLCanvas) {
        x(gLCanvas);
        return u();
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.koa
    public int getHeight() {
        if (this.f13182a == -1) {
            r();
        }
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.j4a
    public int getTarget() {
        return 3553;
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.koa
    public int getWidth() {
        if (this.f13182a == -1) {
            r();
        }
        return this.f13182a;
    }

    @Override // com.oplus.aiunit.vision.koa
    public boolean isOpaque() {
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.zy1
    public void o() {
        n();
        if (this.n != null) {
            q();
        }
    }

    public final void q() {
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            v(bitmap);
            this.n = null;
        }
    }

    public final Bitmap r() {
        int width;
        int height;
        if (this.n == null) {
            Bitmap w = w();
            this.n = w;
            if (w != null) {
                synchronized (w) {
                    width = (0 * 2) + w.getWidth();
                    height = (0 * 2) + w.getHeight();
                }
                if (this.f13182a == -1) {
                    p(width, height);
                }
            }
        }
        return this.n;
    }

    public void t() {
        if (this.n != null) {
            q();
        }
        this.o = false;
        this.f13182a = -1;
        this.b = -1;
    }

    public boolean u() {
        if (!h() || !this.o) {
            return false;
        }
        return true;
    }

    public abstract void v(Bitmap bitmap);

    public abstract Bitmap w();

    public void x(GLCanvas gLCanvas) {
        if (!h()) {
            y(gLCanvas);
        } else if (!this.o) {
            Bitmap r2 = r();
            if (r2 == null) {
                kg8.I("UploadedTexture", "Texture load fail, original bitmap is null!");
                return;
            }
            synchronized (r2) {
                if (!this.o) {
                    if (r2.isRecycled()) {
                        kg8.I("UploadedTexture", "Texture load fail, original bitmap is recycled");
                        this.f = -1;
                        this.o = false;
                        return;
                    }
                    if (this.p) {
                        y(gLCanvas);
                        this.p = false;
                    } else {
                        gLCanvas.a(this, 0, 0, r2, GLUtils.getInternalFormat(r2), GLUtils.getType(r2));
                        int error = gLCanvas.getError();
                        if (error == 1282 || error == 1281) {
                            y(gLCanvas);
                        }
                        q();
                        this.o = true;
                    }
                }
            }
        }
    }

    public void y(GLCanvas gLCanvas) {
        Bitmap.Config config;
        Bitmap r2 = r();
        if (r2 == null) {
            this.f = -1;
            kg8.o("UploadedTexture", "Texture load fail, no bitmap", null);
            return;
        }
        synchronized (r2) {
            if (r2.isRecycled()) {
                kg8.K("UploadedTexture", "Texture load fail, original bitmap is recycled", null);
                this.f = -1;
                this.o = false;
                return;
            }
            try {
                int width = r2.getWidth();
                int height = r2.getHeight();
                int j = j();
                int f = f();
                qe8 n = gLCanvas.n();
                int[] iArr = n.f8946a;
                GLES20.glGenTextures(1, iArr, 0);
                pe8.q();
                int i = iArr[0];
                Function<j4a, Object> function = n.b;
                if (function != null) {
                    function.apply(this);
                }
                this.e = i;
                gLCanvas.h(this);
                if (width == j && height == f) {
                    gLCanvas.i(this, r2);
                } else {
                    int internalFormat = GLUtils.getInternalFormat(r2);
                    int type = GLUtils.getType(r2);
                    Bitmap.Config config2 = r2.getConfig();
                    gLCanvas.o(this, internalFormat, type);
                    gLCanvas.getError();
                    gLCanvas.a(this, 0, 0, r2, internalFormat, type);
                    if (0 + width < j) {
                        int i2 = 0 + width;
                        config = config2;
                        gLCanvas.a(this, i2, 0, s(true, config2, f), internalFormat, type);
                    } else {
                        config = config2;
                    }
                    if (0 + height < f) {
                        gLCanvas.a(this, 0, 0 + height, s(false, config, j), internalFormat, type);
                    }
                }
            } catch (IllegalArgumentException unused) {
                kg8.K("UploadedTexture", "Texture load fail, IllegalArgumentException", null);
                this.f = -1;
                this.o = false;
                gLCanvas.k(this);
            }
            q();
            this.i = gLCanvas;
            this.f = 1;
            this.o = true;
        }
    }
}
