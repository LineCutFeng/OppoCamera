package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g38;
import com.oplus.gallery.cobox.components.AspectMode;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ContentTransformManager.kt */
@SourceDebugExtension({"SMAP\nContentTransformManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentTransformManager.kt\ncom/oplus/gallery/cobox/systemdependencies/transform/CoBoxContentTransformManager\n+ 2 NeverUsed.kt\ncom/oplus/gallery/cobox/misc/NeverUsedKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,704:1\n23#2,2:705\n1#3:707\n*S KotlinDebug\n*F\n+ 1 ContentTransformManager.kt\ncom/oplus/gallery/cobox/systemdependencies/transform/CoBoxContentTransformManager\n*L\n277#1:705,2\n*E\n"})
/* loaded from: classes8.dex */
public final class fy3 extends b16 implements rt4 {
    public final Function0<Long> b;
    public final Function1<? super Boolean, Unit> c;
    public final String d = "contentTransform";
    public boolean e = true;
    public ra7 f;
    public a g;

    /* compiled from: ContentTransformManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final clb f4336a;
        public final jcc b;
        public final pt4 c;
        public final fs4 d;

        public a(clb clb, jcc jcc, pt4 pt4, fs4 fs4) {
            Intrinsics.checkNotNullParameter(clb, "layout");
            Intrinsics.checkNotNullParameter(jcc, "material");
            Intrinsics.checkNotNullParameter(pt4, "transform");
            this.f4336a = clb;
            this.b = jcc;
            this.c = pt4;
            this.d = fs4;
        }

        public final float a() {
            b71 b71 = this.b.b;
            if (b71 != null) {
                return (float) c71.b(b71);
            }
            return 0.0f;
        }

        public final float b() {
            b71 b71 = this.b.b;
            if (b71 != null) {
                return (float) c71.d(b71);
            }
            return 0.0f;
        }

        public final float c() {
            clb clb = this.f4336a;
            return clb.f - clb.d;
        }

        public final float d() {
            clb clb = this.f4336a;
            return clb.e - clb.c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f4336a, aVar.f4336a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.b.hashCode();
            int hashCode2 = (this.c.hashCode() + ((hashCode + (this.f4336a.hashCode() * 31)) * 31)) * 31;
            fs4 fs4 = this.d;
            if (fs4 == null) {
                i = 0;
            } else {
                i = fs4.hashCode();
            }
            return hashCode2 + i;
        }

        public final String toString() {
            return "Requirements(layout=" + this.f4336a + ", material=" + this.b + ", transform=" + this.c + ", animating=" + this.d + ")";
        }
    }

    /* compiled from: ContentTransformManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4337a;

        static {
            int[] iArr = new int[AspectMode.values().length];
            try {
                iArr[AspectMode.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AspectMode.Fill.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4337a = iArr;
        }
    }

    /* compiled from: ContentTransformManager.kt */
    @SourceDebugExtension({"SMAP\nContentTransformManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentTransformManager.kt\ncom/oplus/gallery/cobox/systemdependencies/transform/CoBoxContentTransformManager$makeDefaultIfNeed$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,704:1\n1#2:705\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<Float, g38, Unit> {
        final /* synthetic */ float $imageAspect;
        final /* synthetic */ a $requirements;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar, float f) {
            super(2);
            this.$requirements = aVar;
            this.$imageAspect = f;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, g38 g38) {
            invoke(f.floatValue(), g38);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x00d4  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x00e0  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x011b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(float r14, com.oplus.aiunit.vision.g38 r15) {
            /*
            // Method dump skipped, instructions count: 317
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fy3.c.invoke(float, com.oplus.aiunit.vision.g38):void");
        }
    }

    /* compiled from: ContentTransformManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ float $angle;
        final /* synthetic */ float $axisX;
        final /* synthetic */ float $axisY;
        final /* synthetic */ g38 $delta;
        final /* synthetic */ a $requirements;
        final /* synthetic */ float $transformedAxisX;
        final /* synthetic */ float $transformedAxisY;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f, float f2, float f3, float f4, float f5, a aVar, g38 g38) {
            super(0);
            this.$angle = f;
            this.$axisX = f2;
            this.$axisY = f3;
            this.$transformedAxisX = f4;
            this.$transformedAxisY = f5;
            this.$requirements = aVar;
            this.$delta = g38;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ht4 ht4;
            float f = this.$angle;
            float f2 = this.$axisX;
            float f3 = this.$axisY;
            float f4 = this.$transformedAxisX;
            float f5 = this.$transformedAxisY;
            float d = this.$requirements.d();
            float c = this.$requirements.c();
            float b = this.$requirements.b();
            float a2 = this.$requirements.a();
            g38 g38 = this.$delta;
            a aVar = this.$requirements;
            fs4 fs4 = aVar.d;
            if (fs4 == null || (ht4 = fs4.p) == null) {
                ht4 = aVar.c.l;
            }
            StringBuilder a3 = d0f.a("[performRotate] rotate: ", f, "° at (", f2, ", ");
            zl2.a(a3, f3, ")>(", f4, ", ");
            zl2.a(a3, f5, "), layout: (", d, ", ");
            zl2.a(a3, c, "), texture: (", b, ", ");
            a3.append(a2);
            a3.append("), delta: ");
            a3.append(g38);
            a3.append(", pose: ");
            a3.append(ht4);
            return a3.toString();
        }
    }

    /* compiled from: ContentTransformManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ float $axisX;
        final /* synthetic */ float $axisY;
        final /* synthetic */ g38 $delta;
        final /* synthetic */ a $requirements;
        final /* synthetic */ float $scale;
        final /* synthetic */ float $transformedAxisX;
        final /* synthetic */ float $transformedAxisY;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f, float f2, float f3, float f4, float f5, a aVar, g38 g38) {
            super(0);
            this.$scale = f;
            this.$axisX = f2;
            this.$axisY = f3;
            this.$transformedAxisX = f4;
            this.$transformedAxisY = f5;
            this.$requirements = aVar;
            this.$delta = g38;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ht4 ht4;
            float f = this.$scale * ((float) 100);
            float f2 = this.$axisX;
            float f3 = this.$axisY;
            float f4 = this.$transformedAxisX;
            float f5 = this.$transformedAxisY;
            float d = this.$requirements.d();
            float c = this.$requirements.c();
            float b = this.$requirements.b();
            float a2 = this.$requirements.a();
            g38 g38 = this.$delta;
            a aVar = this.$requirements;
            fs4 fs4 = aVar.d;
            if (fs4 == null || (ht4 = fs4.p) == null) {
                ht4 = aVar.c.l;
            }
            StringBuilder a3 = d0f.a("[performScale] scale: ", f, "% at (", f2, ", ");
            zl2.a(a3, f3, ")>(", f4, ", ");
            zl2.a(a3, f5, "), layout: (", d, ", ");
            zl2.a(a3, c, "), texture: (", b, ", ");
            a3.append(a2);
            a3.append("), delta: ");
            a3.append(g38);
            a3.append(", pose: ");
            a3.append(ht4);
            return a3.toString();
        }
    }

    /* compiled from: ContentTransformManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ g38 $delta;
        final /* synthetic */ float $distanceX;
        final /* synthetic */ float $distanceY;
        final /* synthetic */ a $requirements;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f, float f2, a aVar, g38 g38) {
            super(0);
            this.$distanceX = f;
            this.$distanceY = f2;
            this.$requirements = aVar;
            this.$delta = g38;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ht4 ht4;
            float f = this.$distanceX;
            float f2 = this.$distanceY;
            float d = this.$requirements.d();
            float c = this.$requirements.c();
            float b = this.$requirements.b();
            float a2 = this.$requirements.a();
            g38 g38 = this.$delta;
            a aVar = this.$requirements;
            fs4 fs4 = aVar.d;
            if (fs4 == null || (ht4 = fs4.p) == null) {
                ht4 = aVar.c.l;
            }
            StringBuilder a3 = d0f.a("[performScroll] scroll: (", f, ", ", f2, "), layout: (");
            zl2.a(a3, d, ", ", c, "), texture: (");
            zl2.a(a3, b, ", ", a2, "), delta: ");
            a3.append(g38);
            a3.append(", pose: ");
            a3.append(ht4);
            return a3.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fy3(ly3 ly3, xw3 xw3, yw3 yw3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "context");
        Intrinsics.checkNotNullParameter(xw3, "onGetTimestamp");
        Intrinsics.checkNotNullParameter(yw3, "onModificationChanged");
        this.b = xw3;
        this.c = yw3;
    }

    @Override // com.oplus.aiunit.vision.rt4
    public final void A0() {
        a aVar;
        if (this.e && (aVar = this.g) != null) {
            if (j0()) {
                Unit unit = Unit.INSTANCE;
            } else {
                fs4 fs4 = aVar.d;
                if (fs4 != null) {
                    fs4.g = this.b.invoke().longValue();
                    fs4.n.s();
                } else {
                    aVar.c.i.s();
                }
                V0();
            }
            W0(false);
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.rt4
    public final void G(float f2, float f3, float f4) {
        a aVar;
        if (this.e && (aVar = this.g) != null) {
            pt4 pt4 = aVar.c;
            if (!Float.isNaN(pt4.j)) {
                clb clb = aVar.f4336a;
                float f5 = f3 - clb.c;
                float f6 = f4 - clb.d;
                LinkedList linkedList = g38.g;
                g38 a2 = g38.a.a();
                try {
                    a2.s();
                    a2.q1(f2, f2, f5, f6);
                    fs4 fs4 = aVar.d;
                    if (fs4 != null) {
                        fs4.n.U0(a2);
                    } else {
                        pt4.i.U0(a2);
                    }
                    cj.a("CoBoxContentTransformManager", new e(f2, f3, f4, f5, f6, aVar, a2));
                    V0();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(a2, null);
                    W0(true);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(a2, th);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.rt4
    public final void P(float f2, float f3, float f4) {
        a aVar;
        if (this.e && (aVar = this.g) != null) {
            pt4 pt4 = aVar.c;
            if (!Float.isNaN(pt4.j)) {
                clb clb = aVar.f4336a;
                float f5 = f3 - clb.c;
                float f6 = f4 - clb.d;
                LinkedList linkedList = g38.g;
                g38 a2 = g38.a.a();
                try {
                    a2.s();
                    a2.Y0(f2, f5, f6);
                    fs4 fs4 = aVar.d;
                    if (fs4 != null) {
                        fs4.n.U0(a2);
                    } else {
                        pt4.i.U0(a2);
                    }
                    cj.a("CoBoxContentTransformManager", new d(f2, f3, f4, f5, f6, aVar, a2));
                    V0();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(a2, null);
                    W0(true);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(a2, th);
                        throw th2;
                    }
                }
            }
        }
    }

    public final void V0() {
        q38 d2;
        a aVar = this.g;
        if (aVar != null) {
            fs4 fs4 = aVar.d;
            pt4 pt4 = aVar.c;
            if (fs4 != null) {
                fs4.g = this.b.invoke().longValue();
                fs4.m.m(pt4.h);
                fs4.o.m(pt4.i);
                g38 g38 = fs4.k;
                g38.m(pt4.g);
                ht4 ht4 = fs4.q;
                ht4.a();
                it4.a(ht4, g38);
                g38 g382 = fs4.j;
                g382.s();
                g382.U0(fs4.l);
                g382.U0(fs4.n);
                ht4 ht42 = fs4.p;
                ht42.a();
                it4.a(ht42, g382);
            } else {
                pt4.g.s();
                g38 g383 = pt4.g;
                g383.U0(pt4.h);
                g383.U0(pt4.i);
                ht4 ht43 = pt4.l;
                ht43.a();
                it4.a(ht43, g383);
            }
            a aVar2 = this.g;
            if (aVar2 != null) {
                fs4 fs42 = aVar2.d;
                if (fs42 != null) {
                    ht4 ht44 = fs42.p;
                    d2 = it4.d(ht44);
                    try {
                        float[] fArr = d2.f8797a;
                        fs42.b = fArr[0];
                        fs42.c = fArr[1];
                        fs42.d = fArr[2];
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(d2, null);
                        fs42.e = it4.c(ht44) / aVar2.c();
                        fs42.f = it4.b(ht44);
                        cj.a("CoBoxContentTransformManager", new gy3(fs42));
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    pt4 pt42 = aVar2.c;
                    ht4 ht45 = pt42.l;
                    d2 = it4.d(ht45);
                    try {
                        float[] fArr2 = d2.f8797a;
                        pt42.b = fArr2[0];
                        pt42.c = fArr2[1];
                        pt42.d = fArr2[2];
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(d2, null);
                        pt42.e = it4.c(ht45) / aVar2.c();
                        pt42.f = it4.b(ht45);
                        cj.a("CoBoxContentTransformManager", new hy3(pt42));
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
        }
    }

    public final void W0(boolean z) {
        this.c.invoke(Boolean.valueOf(z));
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.rt4
    public final void e0(float f2, float f3) {
        a aVar;
        if (this.e && (aVar = this.g) != null) {
            pt4 pt4 = aVar.c;
            if (!Float.isNaN(pt4.j)) {
                LinkedList linkedList = g38.g;
                g38 a2 = g38.a.a();
                try {
                    a2.s();
                    a2.L1(f2, f3, 0.0f);
                    fs4 fs4 = aVar.d;
                    if (fs4 != null) {
                        fs4.n.U0(a2);
                    } else {
                        pt4.i.U0(a2);
                    }
                    cj.a("CoBoxContentTransformManager", new f(f2, f3, aVar, a2));
                    V0();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(a2, null);
                    W0(true);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(a2, th);
                        throw th2;
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rt4
    public final void g0(ra7 ra7) {
        if (!Intrinsics.areEqual(ra7, this.f)) {
            a aVar = null;
            this.g = null;
            this.f = ra7;
            if (ra7 != null) {
                aVar = new a((clb) pz9.b(ra7, clb.t), (jcc) pz9.b(ra7, jcc.l), (pt4) pz9.b(ra7, pt4.n), (fs4) pz9.c(ra7, fs4.s));
            }
            this.g = aVar;
        }
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.d;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:78:0x011f, code lost:
        if (r1 == false) goto L_0x0121;
     */
    @Override // com.oplus.aiunit.vision.rt4
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean j0() {
        /*
        // Method dump skipped, instructions count: 326
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fy3.j0():boolean");
    }

    @Override // com.oplus.aiunit.vision.rt4
    public final void l(g38 g38) {
        a aVar;
        Intrinsics.checkNotNullParameter(g38, "transform");
        if (this.e && (aVar = this.g) != null) {
            pt4 pt4 = aVar.c;
            if (!Float.isNaN(pt4.j)) {
                fs4 fs4 = aVar.d;
                if (fs4 != null) {
                    fs4.n.U0(g38);
                } else {
                    pt4.i.U0(g38);
                }
                V0();
                W0(true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rt4
    public final void n0() {
        fs4 fs4;
        a aVar = this.g;
        if (aVar != null && (fs4 = aVar.d) != null) {
            fs4.g = -fs4.h;
            pt4 pt4 = aVar.c;
            pt4.h.m(fs4.l);
            pt4.i.m(fs4.n);
            g38 g38 = fs4.j;
            g38 g382 = pt4.g;
            g382.m(g38);
            ht4 ht4 = pt4.l;
            ht4.a();
            it4.a(ht4, g382);
        }
    }

    @Override // com.oplus.aiunit.vision.rt4
    public final void setEnabled(boolean z) {
        this.e = z;
    }
}
