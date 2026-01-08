package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLES30;
import androidx.collection.ArraySet;
import androidx.opengl.EGLExt;
import androidx.opengl.EGLImageKHR;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.ioa;
import com.oplus.gallery.foundation.HwbPool;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import java.nio.Buffer;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RealTexture.kt */
@SourceDebugExtension({"SMAP\nRealTexture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealTexture.kt\ncom/oplus/gallery/foundation/opengl2/texture/RealTexture\n+ 2 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgramKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n520#2:304\n1#3:305\n*S KotlinDebug\n*F\n+ 1 RealTexture.kt\ncom/oplus/gallery/foundation/opengl2/texture/RealTexture\n*L\n84#1:304\n*E\n"})
/* loaded from: classes9.dex */
public final class fgi implements ioa {
    public static final a m = new a();
    public static final c n = new c();

    /* renamed from: a  reason: collision with root package name */
    public final ovl f4123a;
    public int d;
    public final int e;
    public final int f;
    public final int g;
    public final TexConfig h;
    public final int i;
    public HardwareBuffer j;
    public EGLImageKHR k;
    public final String b = Thread.currentThread().getName();
    public boolean c = true;
    public final Lazy l = LazyKt.lazy(e.INSTANCE);

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ThreadLocal<neb<ovl, fgi>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final neb<ovl, fgi> initialValue() {
            kg8.c("RealTexture", 3, dgi.INSTANCE);
            return new neb<>(4, egi.INSTANCE);
        }
    }

    /* compiled from: RealTexture.kt */
    @SourceDebugExtension({"SMAP\nRealTexture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealTexture.kt\ncom/oplus/gallery/foundation/opengl2/texture/RealTexture$Companion\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,303:1\n32#2,2:304\n*S KotlinDebug\n*F\n+ 1 RealTexture.kt\ncom/oplus/gallery/foundation/opengl2/texture/RealTexture$Companion\n*L\n297#1:304,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b {

        /* compiled from: RealTexture.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("clean: cachePool. size: ");
                neb<ovl, fgi> neb = fgi.m.get();
                Intrinsics.checkNotNull(neb);
                sb.append(neb.g);
                sb.append(", thread: ");
                sb.append(Thread.currentThread());
                return sb.toString();
            }
        }

        /* compiled from: RealTexture.kt */
        /* renamed from: com.oplus.aiunit.vision.fgi$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0183b extends Lambda implements Function0<String> {
            public static final C0183b INSTANCE = new C0183b();

            public C0183b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("clean: texRef. size: ");
                ArraySet<fgi> arraySet = fgi.n.get();
                Intrinsics.checkNotNull(arraySet);
                sb.append(arraySet.size());
                sb.append(", thread: ");
                sb.append(Thread.currentThread());
                return sb.toString();
            }
        }

        public static void a() {
            kg8.c("RealTexture", 3, a.INSTANCE);
            a aVar = fgi.m;
            neb<ovl, fgi> neb = aVar.get();
            Intrinsics.checkNotNull(neb);
            neb.a();
            aVar.remove();
            kg8.c("RealTexture", 3, C0183b.INSTANCE);
            ArraySet<fgi> arraySet = fgi.n.get();
            Intrinsics.checkNotNull(arraySet);
            Iterator<fgi> it = arraySet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().recycle();
            }
            fgi.n.remove();
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class c extends ThreadLocal<ArraySet<fgi>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final ArraySet<fgi> initialValue() {
            kg8.c("RealTexture", 3, ggi.INSTANCE);
            return new ArraySet<>();
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ fgi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(fgi fgi) {
            super(0);
            this.this$0 = fgi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkCanUse: This RealTexture has called recycle or reuse. Can no longer be used! " + this.this$0;
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<EGLDisplay> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final EGLDisplay invoke() {
            return EGL14.eglGetDisplay(0);
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "load: imageKHR is null!";
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ fgi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(fgi fgi) {
            super(0);
            this.this$0 = fgi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "load: " + this.this$0;
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "recycle: this texture has been recycled.";
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ fgi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(fgi fgi) {
            super(0);
            this.this$0 = fgi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "recycle: " + this.this$0;
        }
    }

    /* compiled from: RealTexture.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "recycle: this texture has been recycled.";
        }
    }

    public fgi(ovl ovl) {
        Intrinsics.checkNotNullParameter(ovl, "texKey");
        this.f4123a = ovl;
        this.d = ovl.f;
        this.e = ovl.f8246a;
        this.f = ovl.b;
        this.g = ovl.c;
        TexConfig texConfig = ovl.d;
        this.h = texConfig;
        this.i = ovl.e;
        texConfig.getByteSize();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final Bitmap A(float f2, boolean z) {
        throw new IllegalArgumentException("RealTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void L() {
        throw new IllegalArgumentException("RealTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ioa O() {
        throw new IllegalArgumentException("RealTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void V(int i2) {
        b();
        GLES20.glActiveTexture(i2 + 33984);
        GLES20.glBindTexture(this.i, this.d);
        GlUtil.a();
    }

    @Override // com.oplus.aiunit.vision.mka
    public final void a() {
        if (!this.c) {
            kg8.c("RealTexture", 3, j.INSTANCE);
            return;
        }
        neb<ovl, fgi> neb = m.get();
        Intrinsics.checkNotNull(neb);
        neb.c(this.f4123a, this);
        ArraySet<fgi> arraySet = n.get();
        Intrinsics.checkNotNull(arraySet);
        arraySet.remove(this);
    }

    public final void b() {
        if (!this.c) {
            if (!bi8.f2380a) {
                kg8.m("RealTexture", 3, new Throwable("This RealTexture has called recycle or reuse. Can no longer be used!"), new d(this));
                return;
            }
            throw new IllegalStateException("This RealTexture has called recycle or reuse. Can no longer be used! " + this);
        }
    }

    public final void d() {
        int i2 = this.d;
        int i3 = this.i;
        GLES20.glBindTexture(i3, i2);
        GlUtil.a();
        GLES20.glPixelStorei(3317, this.h.getByteSize());
        GLES20.glTexParameteri(i3, 10241, 9729);
        GLES20.glTexParameteri(i3, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(i3, 10242, 33071);
        GLES20.glTexParameteri(i3, 10243, 33071);
        GLES20.glTexParameteri(i3, 32882, 33071);
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace g() {
        throw new IllegalArgumentException("RealTexture cannot call is field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final HardwareBuffer getBuffer() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getHeight() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final TexConfig getTexConfig() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getTextureId() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getWidth() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final float h() {
        throw new IllegalArgumentException("RealTexture cannot call is field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace j() {
        throw new IllegalArgumentException("RealTexture cannot call is field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final wyl k() {
        throw new IllegalArgumentException("RealTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int l() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void load() {
        Unit unit;
        b();
        if (this.d != 0) {
            d();
        } else {
            int i2 = 1;
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            this.d = iArr[0];
            d();
            GlUtil.a();
            int i3 = this.i;
            TexConfig texConfig = this.h;
            if (i3 == 3553) {
                int b2 = ioa.a.b(texConfig);
                GLES20.glBindTexture(i3, this.d);
                HwbPool hwbPool = HwbPool.DEFAULT;
                Intrinsics.checkNotNullParameter(texConfig, "<this>");
                if (texConfig == TexConfig.ALPHA_8) {
                    i2 = 56;
                } else if (texConfig != TexConfig.ARGB_8888) {
                    if (texConfig == TexConfig.RGBA_F16) {
                        i2 = 22;
                    } else if (texConfig == TexConfig.RGBA_1010102) {
                        i2 = 43;
                    } else {
                        i2 = -1;
                    }
                }
                HardwareBuffer obtain = hwbPool.obtain(new r1a(this.e, this.f, i2));
                if (obtain != null) {
                    EGLExt.Companion companion = EGLExt.Companion;
                    EGLDisplay eGLDisplay = (EGLDisplay) this.l.getValue();
                    Intrinsics.checkNotNullExpressionValue(eGLDisplay, "<get-display>(...)");
                    EGLImageKHR eglCreateImageFromHardwareBuffer = companion.eglCreateImageFromHardwareBuffer(eGLDisplay, obtain);
                    if (eglCreateImageFromHardwareBuffer != null) {
                        companion.glEGLImageTargetTexture2DOES(3553, eglCreateImageFromHardwareBuffer);
                        this.k = eglCreateImageFromHardwareBuffer;
                        this.j = obtain;
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.H("RealTexture", 5, f.INSTANCE);
                        hwbPool.reuse(obtain);
                    }
                }
                if (this.k == null) {
                    GLES20.glTexImage2D(this.i, 0, b2, this.e, this.f, 0, ioa.a.a(b2), ioa.a.c(texConfig), null);
                }
                GlUtil.a();
            } else if (i3 == 32879) {
                int b3 = ioa.a.b(texConfig);
                GLES20.glBindTexture(i3, this.d);
                GLES30.glTexImage3D(this.i, 0, b3, this.e, this.f, this.g, 0, ioa.a.a(b3), ioa.a.c(texConfig), (Buffer) null);
                GlUtil.a();
            }
            kg8.c("RealTexture", 5, new g(this));
        }
        GLES20.glFlush();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void p() {
        throw new IllegalArgumentException("RealTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
        if (!this.c) {
            kg8.c("RealTexture", 3, h.INSTANCE);
            return;
        }
        kg8.c("RealTexture", 3, new i(this));
        EGLImageKHR eGLImageKHR = this.k;
        if (eGLImageKHR != null) {
            EGLExt.Companion companion = EGLExt.Companion;
            EGLDisplay eGLDisplay = (EGLDisplay) this.l.getValue();
            Intrinsics.checkNotNullExpressionValue(eGLDisplay, "<get-display>(...)");
            companion.eglDestroyImageKHR(eGLDisplay, eGLImageKHR);
        }
        this.k = null;
        HardwareBuffer hardwareBuffer = this.j;
        if (hardwareBuffer != null) {
            HwbPool.DEFAULT.reuse(hardwareBuffer);
        }
        this.j = null;
        GLES20.glDeleteTextures(1, new int[]{this.d}, 0);
        this.c = false;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void s(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "value");
        throw new IllegalArgumentException("RealTexture cannot call is field!");
    }

    public final String toString() {
        return "RealTexture(textureId=" + this.d + ", texKey=" + this.f4123a + ", threadName=" + this.b + ", canUse=" + this.c + ", buffer=" + this.j + ')';
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final boolean z() {
        return this.c;
    }
}
