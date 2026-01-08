package com.oplus.aiunit.vision;

import android.opengl.Matrix;
import androidx.graphics.opengl.QuadTextureRenderer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformRender.kt */
@SourceDebugExtension({"SMAP\nTransformRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformRender.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/renderer/normal/TransformRender\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,331:1\n1#2:332\n*E\n"})
/* loaded from: classes12.dex */
public final class zqm extends hsi {
    public static final Lazy<q69> p = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<q69> q = LazyKt.lazy(a.INSTANCE);
    public static final float[] r = {0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f};
    public final bb1 e;
    public final bb1 f;
    public final d5n g;
    public final d5n h;
    public final d5n i;
    public final y4n j;
    public final s4k[] k;
    public final Lazy l = LazyKt.lazy(c.INSTANCE);
    public final float[] m;
    public final float[] n;
    public final float[] o;

    /* compiled from: TransformRender.kt */
    /* loaded from: classes12.dex */
    public static final class a extends Lambda implements Function0<q69> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final q69 invoke() {
            q69 q69 = new q69();
            p4k p4k = p4k.d;
            q69.e(p4k.m);
            q69.e(p4k.n);
            q69.e(p4k.l);
            q69.d(p4k.Q);
            q69.c(p4k.R);
            return q69;
        }
    }

    /* compiled from: TransformRender.kt */
    /* loaded from: classes12.dex */
    public static final class b extends Lambda implements Function0<q69> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final q69 invoke() {
            q69 q69 = new q69();
            p4k p4k = p4k.d;
            q69.e(p4k.e);
            q69.e(p4k.g);
            q69.e(p4k.h);
            q69.e(p4k.i);
            q69.e(p4k.j);
            q69.e(p4k.k);
            q69.c(p4k.N);
            q69.c(p4k.P);
            return q69;
        }
    }

    /* compiled from: TransformRender.kt */
    /* loaded from: classes12.dex */
    public static final class c extends Lambda implements Function0<b6i> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b6i invoke() {
            Lazy<q69> lazy = zqm.p;
            return new b6i(zqm.p.getValue(), zqm.q.getValue());
        }
    }

    public zqm() {
        super("TransformRender");
        bb1 bb1 = new bb1(QuadTextureRenderer.aPosition, 3);
        this.e = bb1;
        bb1 bb12 = new bb1(QuadTextureRenderer.aTexCoord, 2);
        this.f = bb12;
        d5n d5n = new d5n("uViewM");
        this.g = d5n;
        d5n d5n2 = new d5n("uModelM");
        this.h = d5n2;
        d5n d5n3 = new d5n("uProjectionM");
        this.i = d5n3;
        y4n y4n = new y4n("uTex");
        this.j = y4n;
        this.k = new s4k[]{bb1, bb12, d5n, d5n2, d5n3, y4n};
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.m = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.n = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.o = fArr3;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final s4k[] d() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final b6i e() {
        return (b6i) this.l.getValue();
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final p69 f(b6i b6i) {
        p69 f = super.f(b6i);
        Intrinsics.checkNotNull(f);
        return f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0188  */
    @Override // com.oplus.aiunit.vision.hsi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(com.oplus.aiunit.vision.fri r29, com.oplus.aiunit.vision.p69 r30) {
        /*
        // Method dump skipped, instructions count: 544
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zqm.j(com.oplus.aiunit.vision.fri, com.oplus.aiunit.vision.p69):void");
    }
}
