package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.HashMap;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CommonTexture.kt */
@SourceDebugExtension({"SMAP\nCommonTexture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonTexture.kt\ncom/oplus/gallery/photoeditor/gl/texure/CommonTexture\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,465:1\n1#2:466\n*E\n"})
/* loaded from: classes10.dex */
public abstract class rm4 extends w6n {
    public static final Object E = new Object();
    public static final HashMap<a, Bitmap> F = new HashMap<>();
    public static final a G = new a();
    public dsa A;
    public bpa B;
    public boolean C;
    public final sm4 D;
    public volatile boolean u;
    public boolean v;
    public boolean w;
    public SurfaceTexture x;
    public Surface y;
    public int z;

    /* compiled from: CommonTexture.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Cloneable {

        /* renamed from: a  reason: collision with root package name */
        public boolean f9534a;
        public Bitmap.Config b;
        public int c;

        /* renamed from: a */
        public final a clone() {
            try {
                Object clone = super.clone();
                Intrinsics.checkNotNull(clone, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.gl.texure.CommonTexture.BorderKey");
                return (a) clone;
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
            if (this.f9534a == aVar.f9534a && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            int i;
            Bitmap.Config config = this.b;
            if (config != null) {
                i = config.hashCode();
            } else {
                i = 0;
            }
            int i2 = i ^ this.c;
            if (this.f9534a) {
                return i2;
            }
            return -i2;
        }
    }

    public rm4(int i) {
        super(0);
        this.c = new u18();
        this.u = true;
        this.v = true;
        this.z = -1;
        this.D = new sm4(this);
    }

    private static Bitmap A(boolean z, Bitmap.Config config, int i) {
        Bitmap bitmap;
        a aVar = G;
        aVar.f9534a = z;
        aVar.b = config;
        if (config == null) {
            aVar.b = Bitmap.Config.ARGB_8888;
        }
        aVar.c = i;
        HashMap<a, Bitmap> hashMap = F;
        Bitmap bitmap2 = hashMap.get(aVar);
        if (bitmap2 != null) {
            return bitmap2;
        }
        if (z) {
            if (config != null) {
                bitmap = Bitmap.createBitmap(1, i, config);
                hashMap.put(aVar.clone(), bitmap);
                return bitmap;
            }
            bitmap = null;
            hashMap.put(aVar.clone(), bitmap);
            return bitmap;
        }
        if (config != null) {
            bitmap = Bitmap.createBitmap(i, 1, config);
            hashMap.put(aVar.clone(), bitmap);
            return bitmap;
        }
        bitmap = null;
        hashMap.put(aVar.clone(), bitmap);
        return bitmap;
    }

    public final dsa B() {
        if (this.A == null) {
            dsa D = D();
            this.A = D;
            if (D != null) {
                int f = D.f() + 0;
                int e = D.e() + 0;
                if (this.f13182a == -1) {
                    p(f, e);
                }
            }
        }
        return this.A;
    }

    public abstract void C(dsa dsa);

    public abstract dsa D();

    @Override // com.oplus.aiunit.vision.w6n, com.oplus.aiunit.vision.j4a
    public final boolean b(GLCanvas gLCanvas) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        x(gLCanvas);
        return u();
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.j4a
    public final SurfaceTexture c() {
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.j4a
    public final boolean g(GLCanvas gLCanvas) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        if (this.x == null) {
            qe8 n = gLCanvas.n();
            int[] iArr = n.f8946a;
            GLES20.glGenTextures(1, iArr, 0);
            pe8.q();
            int i = iArr[0];
            Function<j4a, Object> function = n.b;
            if (function != null) {
                function.apply(this);
            }
            this.z = i;
            this.x = new SurfaceTexture(this.z);
            this.y = new Surface(this.x);
        } else {
            kg8.e("CommonTexture", "generateSurfaceTexture, error have surface", null);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.w6n, com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.koa
    public final int getHeight() {
        if (this.f13182a == -1) {
            B();
        }
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.j4a
    public final int getId() {
        int i;
        if (getTarget() != 36197 || (i = this.z) == -1) {
            return this.e;
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.w6n, com.oplus.aiunit.vision.j4a
    public final int getTarget() {
        bpa bpa;
        if (this.d) {
            return 3553;
        }
        if (this.B == null) {
            dsa B = B();
            if (B != null) {
                bpa = x6n.a(this, B);
            } else {
                bpa = null;
            }
            this.B = bpa;
        }
        bpa bpa2 = this.B;
        if (bpa2 != null) {
            return bpa2.getTarget();
        }
        return 3553;
    }

    @Override // com.oplus.aiunit.vision.w6n, com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.koa
    public final int getWidth() {
        if (this.f13182a == -1) {
            B();
        }
        return this.f13182a;
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.j4a
    public final Surface i() {
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.w6n, com.oplus.aiunit.vision.koa
    public final boolean isOpaque() {
        return this.v;
    }

    @Override // com.oplus.aiunit.vision.w6n, com.oplus.aiunit.vision.zy1
    public final void o() {
        super.o();
        if (this.A != null) {
            z();
        }
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.j4a
    public final void reset() {
        boolean z = false;
        this.d = false;
        this.w = false;
        GLCanvas gLCanvas = this.i;
        if (gLCanvas != null) {
            gLCanvas.f(this.z);
        }
        SurfaceTexture surfaceTexture = this.x;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        SurfaceTexture surfaceTexture2 = this.x;
        if (surfaceTexture2 != null) {
            if (zy1.m.get() != null) {
                z = true;
            }
            if (z) {
                kg8.G(3, "CommonTexture", "reset, inFinalizer! id:" + this.z);
                return;
            } else if (!surfaceTexture2.isReleased()) {
                surfaceTexture2.release();
            }
        }
        this.x = null;
        this.z = -1;
        this.y = null;
        HashMap<rm4, bpa> hashMap = x6n.f11997a;
        Intrinsics.checkNotNullParameter(this, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        x6n.f11997a.remove(this);
        super.reset();
    }

    @Override // com.oplus.aiunit.vision.w6n
    public final void t() {
        this.d = false;
        if (this.A != null) {
            z();
        }
        GLCanvas gLCanvas = this.i;
        if (gLCanvas != null) {
            gLCanvas.f(this.z);
        }
        SurfaceTexture surfaceTexture = this.x;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        SurfaceTexture surfaceTexture2 = this.x;
        if (surfaceTexture2 != null && !surfaceTexture2.isReleased()) {
            surfaceTexture2.release();
        }
        this.x = null;
        this.y = null;
        this.z = -1;
        this.B = null;
        this.w = false;
        this.C = false;
        this.u = false;
        this.f13182a = -1;
        this.b = -1;
    }

    @Override // com.oplus.aiunit.vision.w6n
    public final boolean u() {
        if (this.w) {
            SurfaceTexture surfaceTexture = this.x;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
            }
            this.C = true;
            this.w = false;
        }
        if (!h() || !this.u) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.w6n
    public final void x(GLCanvas gLCanvas) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        if (!h()) {
            y(gLCanvas);
        } else if (!this.u) {
            dsa B = B();
            if (B == null) {
                kg8.K("CommonTexture", "Texture load fail, original ImageData is null!", null);
                return;
            }
            if (this.B == null) {
                this.B = x6n.a(this, B);
            }
            bpa bpa = this.B;
            synchronized (B) {
                if (!this.u) {
                    if (B.g()) {
                        kg8.K("CommonTexture", "Texture load fail, original bitmap is recycled", null);
                        this.f = -1;
                        this.u = false;
                        return;
                    }
                    this.C = false;
                    if (bpa != null) {
                        bpa.d(gLCanvas, this, B, this.D);
                    }
                    int error = gLCanvas.getError();
                    if (error == 1281 || error == 1282) {
                        y(gLCanvas);
                    }
                    this.j = B.c();
                    z();
                    this.u = true;
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00c8 A[Catch: IllegalArgumentException -> 0x00e4, all -> 0x006b, TryCatch #2 {, blocks: (B:4:0x000c, B:6:0x0014, B:9:0x001f, B:11:0x0023, B:12:0x0029, B:13:0x002b, B:17:0x003e, B:51:0x0100, B:14:0x002c, B:16:0x0033, B:50:0x00f4, B:21:0x0045, B:23:0x0067, B:24:0x006e, B:26:0x0072, B:28:0x0077, B:31:0x0080, B:33:0x0084, B:34:0x008a, B:36:0x0095, B:37:0x009a, B:39:0x009e, B:41:0x00a4, B:43:0x00c4, B:45:0x00c8, B:47:0x00ce, B:48:0x00dd, B:49:0x00e4), top: B:56:0x000c }] */
    @Override // com.oplus.aiunit.vision.w6n
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(com.oplus.gallery.foundation.opengl.renderer.GLCanvas r20) {
        /*
        // Method dump skipped, instructions count: 268
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rm4.y(com.oplus.gallery.foundation.opengl.renderer.GLCanvas):void");
    }

    public final void z() {
        dsa dsa = this.A;
        if (dsa != null) {
            C(dsa);
            this.A = null;
        }
    }

    public rm4() {
        this(0);
    }
}
