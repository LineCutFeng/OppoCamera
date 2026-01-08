package com.oplus.aiunit.vision;

import android.opengl.Matrix;
import androidx.graphics.opengl.QuadTextureRenderer;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ig2;
import java.nio.FloatBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntactHdrToSdrRenderer.kt */
@SourceDebugExtension({"SMAP\nIntactHdrToSdrRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntactHdrToSdrRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/image/IntactHdrToSdrRenderer\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,469:1\n46#2,3:470\n46#2,3:473\n46#2,3:476\n46#2,3:479\n46#2,3:482\n1#3:485\n*S KotlinDebug\n*F\n+ 1 IntactHdrToSdrRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/image/IntactHdrToSdrRenderer\n*L\n182#1:470,3\n187#1:473,3\n192#1:476,3\n207#1:479,3\n272#1:482,3\n*E\n"})
/* loaded from: classes9.dex */
public final class l3b extends gsi {
    public static final FloatBuffer x = t61.c(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f});
    public static final Lazy<r69> y = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<r69> z = LazyKt.lazy(a.INSTANCE);
    public final cb1 h;
    public final cb1 i;
    public final e5n j;
    public final e5n k;
    public final e5n l;
    public final z4n m;
    public final z4n n;
    public final z4n o;
    public final z4n p;
    public final x4n q;
    public final c5n r;
    public final float[] s;
    public final float[] t;
    public final float[] u;
    public final t4k[] v;
    public final c6i w = new c6i(y.getValue(), z.getValue());

    /* compiled from: IntactHdrToSdrRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<r69> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final r69 invoke() {
            r69 r69 = new r69();
            q4k q4k = q4k.e;
            Intrinsics.checkNotNullParameter(q4k, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
            if (q4k.b > r69.f9298a.b) {
                r69.f9298a = q4k;
            }
            r69.g(q4k.U);
            r69.g(q4k.V);
            r69.g(q4k.Y);
            r69.g(q4k.X);
            r69.g(q4k.j0);
            r69.a(q4k.c0);
            r69.a(q4k.g0);
            r69.a(q4k.f0);
            r69.a(q4k.e0);
            r69.a(q4k.h0);
            r69.a(q4k.i0);
            r69.a(q4k.k0);
            r69.e(q4k.r);
            r69.e(q4k.s);
            r69.e(q4k.p);
            r69.e(q4k.S);
            r69.e(q4k.T);
            r69.e(q4k.z);
            r69.e(q4k.F);
            r69.e(q4k.G);
            r69.f(q4k.l0);
            r69.f(q4k.t0);
            r69.f(q4k.u0);
            r69.f(q4k.E0);
            r69.f(q4k.F0);
            r69.f(q4k.G0);
            r69.d(q4k.M0);
            r69.b(q4k.X0);
            r69.c(q4k.O0);
            return r69;
        }
    }

    /* compiled from: IntactHdrToSdrRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<r69> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final r69 invoke() {
            r69 r69 = new r69();
            q4k q4k = q4k.d;
            r69.e(q4k.g);
            r69.e(q4k.h);
            r69.e(q4k.i);
            r69.e(q4k.j);
            r69.e(q4k.k);
            r69.e(q4k.l);
            r69.c(q4k.J0);
            r69.c(q4k.K0);
            return r69;
        }
    }

    public l3b() {
        super("IntactHdrToSdrRenderer");
        cb1 cb1 = new cb1(QuadTextureRenderer.aPosition, 3);
        this.h = cb1;
        cb1 cb12 = new cb1(QuadTextureRenderer.aTexCoord, 2);
        this.i = cb12;
        e5n e5n = new e5n("uViewM");
        this.j = e5n;
        e5n e5n2 = new e5n("uModelM");
        this.k = e5n2;
        e5n e5n3 = new e5n("uProjectionM");
        this.l = e5n3;
        z4n z4n = new z4n("uTex");
        this.m = z4n;
        z4n z4n2 = new z4n("uSampler2dLut");
        this.n = z4n2;
        z4n z4n3 = new z4n("uSampler3dLut");
        this.o = z4n3;
        z4n z4n4 = new z4n("uHdrToSdrMappingType");
        this.p = z4n4;
        x4n x4n = new x4n("uLogDeviceHdrSdrRatio");
        this.q = x4n;
        c5n c5n = new c5n("uCCMData");
        this.r = c5n;
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.s = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.t = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.u = fArr3;
        this.v = new t4k[]{cb1, cb12, e5n, e5n2, e5n3, z4n, z4n2, z4n3, z4n4, x4n, c5n};
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.v;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return this.w;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        o69 e = super.e(c6i);
        if (c6i == null) {
            if (e != null) {
                e.b();
            }
            ig2.a aVar = ig2.e;
            ig2 b2 = ig2.c.b(x);
            b2.b();
            b2.f();
            this.h.b(0);
            this.i.b(3);
            b2.d();
            float[] fArr = this.s;
            Matrix.setIdentityM(fArr, 0);
            e5n.b(this.j, fArr);
            if (e != null) {
                e.a();
            }
        }
        return e;
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0102 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0103  */
    @Override // com.oplus.aiunit.vision.gsi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(com.oplus.aiunit.vision.eri r33, com.oplus.aiunit.vision.o69 r34) {
        /*
        // Method dump skipped, instructions count: 613
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l3b.i(com.oplus.aiunit.vision.eri, com.oplus.aiunit.vision.o69):void");
    }
}
