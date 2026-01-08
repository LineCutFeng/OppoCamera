package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import androidx.annotation.MainThread;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class ky8 extends qo {
    public static final /* synthetic */ int V = 0;
    public final tan A = new tan(0.0f, 0.0f, 0.0f, 1);
    public final g35 B = new g35(new oy8(this), new py8(this), new qy8(this), new ry8(this), new sy8(this), new ty8(this), new uy8(this), new vy8(this), new wy8(this));
    public final ly8 C = new ly8(this);
    public final ved<a> D;
    public final dz8 E;
    public final cz8 F;
    public final gz8 G;
    public final kz8 H;
    public final lz8 I;
    public final hz8 J;
    public final iz8 K;
    public final jz8 L;
    public final ez8 M;
    public final fz8 N;
    public final bz8 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public final Function0<String> z;

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public enum a {
        AUTO_ANIM,
        SNAPBACK_POSITION,
        SNAPBACK_ROTATE,
        SNAPBACK_SCALE,
        ZOOM_IN,
        ZOOM_OUT
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ float $dampingRate;
        final /* synthetic */ float $deltaScaleX;
        final /* synthetic */ float $deltaScaleY;
        final /* synthetic */ float $pivotX;
        final /* synthetic */ float $pivotY;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f, float f2, float f3, float f4, float f5) {
            super(0);
            this.$deltaScaleX = f;
            this.$deltaScaleY = f2;
            this.$pivotX = f3;
            this.$pivotY = f4;
            this.$dampingRate = f5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[scale] delta scale: (" + this.$deltaScaleX + ", " + this.$deltaScaleY + ") around pivot(" + this.$pivotX + ", " + this.$pivotY + "), damping: " + (this.$dampingRate * ((float) 100)) + '%';
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<tx0, Unit> {
        final /* synthetic */ float $dampingRate;
        final /* synthetic */ float $deltaScaleX;
        final /* synthetic */ float $deltaScaleY;
        final /* synthetic */ float $pivotX;
        final /* synthetic */ float $pivotY;
        final /* synthetic */ Function3<Float, Float, Float, Float> $scaleAttenuation;
        final /* synthetic */ ky8 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function3<? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, java.lang.Float> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, Function3<? super Float, ? super Float, ? super Float, Float> function3, float f2, float f3, float f4, float f5, ky8 ky8) {
            super(1);
            this.$deltaScaleX = f;
            this.$scaleAttenuation = function3;
            this.$dampingRate = f2;
            this.$deltaScaleY = f3;
            this.$pivotX = f4;
            this.$pivotY = f5;
            this.this$0 = ky8;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
            invoke(tx0);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0024, code lost:
            if ((r14.c().b == 0.0f) != false) goto L_0x0026;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.tx0 r14) {
            /*
                r13 = this;
                java.lang.String r0 = "$this$changeTransform"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                com.oplus.aiunit.vision.hkh r0 = r14.c()
                float r0 = r0.f5123a
                r1 = 0
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                r2 = 1
                r3 = 0
                if (r0 != 0) goto L_0x0014
                r0 = r2
                goto L_0x0015
            L_0x0014:
                r0 = r3
            L_0x0015:
                if (r0 != 0) goto L_0x0026
                com.oplus.aiunit.vision.hkh r14 = r14.c()
                float r14 = r14.b
                int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
                if (r14 != 0) goto L_0x0023
                r14 = r2
                goto L_0x0024
            L_0x0023:
                r14 = r3
            L_0x0024:
                if (r14 == 0) goto L_0x002e
            L_0x0026:
                java.lang.String r14 = "GestureScrollerAnimControl"
                java.lang.String r0 = "cannot post concat this transform valid"
                r4 = 0
                com.oplus.aiunit.vision.n85.c(r14, r0, r4)
            L_0x002e:
                com.oplus.aiunit.vision.ygc r14 = com.oplus.aiunit.vision.ygc.k()
                float r0 = r13.$deltaScaleX
                kotlin.jvm.functions.Function3<java.lang.Float, java.lang.Float, java.lang.Float, java.lang.Float> r4 = r13.$scaleAttenuation
                float r5 = r13.$dampingRate
                float r6 = r13.$deltaScaleY
                float r7 = r13.$pivotX
                float r8 = r13.$pivotY
                com.oplus.aiunit.vision.ky8 r13 = r13.this$0
                int r9 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r9 != 0) goto L_0x0046
                r9 = r2
                goto L_0x0047
            L_0x0046:
                r9 = r3
            L_0x0047:
                r10 = 1065353216(0x3f800000, float:1.0)
                if (r9 == 0) goto L_0x004d
                r9 = r1
                goto L_0x0066
            L_0x004d:
                java.lang.Float r9 = java.lang.Float.valueOf(r5)
                java.lang.Float r11 = java.lang.Float.valueOf(r10)
                float r12 = r10 / r0
                java.lang.Float r12 = java.lang.Float.valueOf(r12)
                java.lang.Object r9 = r4.invoke(r9, r11, r12)
                java.lang.Number r9 = (java.lang.Number) r9
                float r9 = r9.floatValue()
                float r9 = r9 * r0
            L_0x0066:
                int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r0 != 0) goto L_0x006b
                goto L_0x006c
            L_0x006b:
                r2 = r3
            L_0x006c:
                if (r2 == 0) goto L_0x006f
                goto L_0x0088
            L_0x006f:
                java.lang.Float r0 = java.lang.Float.valueOf(r5)
                java.lang.Float r1 = java.lang.Float.valueOf(r10)
                float r10 = r10 / r6
                java.lang.Float r2 = java.lang.Float.valueOf(r10)
                java.lang.Object r0 = r4.invoke(r0, r1, r2)
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                float r1 = r0 * r6
            L_0x0088:
                r14.X(r9, r1, r7, r8)
                com.oplus.aiunit.vision.ygc r13 = r13.m
                r13.m(r14)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ky8.c.invoke(com.oplus.aiunit.vision.tx0):void");
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<tx0, Unit> {
        final /* synthetic */ ky8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ky8 ky8) {
            super(1);
            this.this$0 = ky8;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
            invoke(tx0);
            return Unit.INSTANCE;
        }

        public final void invoke(tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "$this$changeTransform");
            this.this$0.u.c(this.this$0.r, tx0.h().f5123a, tx0.h().b, tx0.c().f5123a - tx0.h().f5123a, tx0.c().b - tx0.h().b);
            this.this$0.t.c(this.this$0.q, tx0.h().c, tx0.h().d, tx0.c().c - tx0.h().c, tx0.c().d - tx0.h().d);
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function3<Float, Float, Float, Float> {
        public static final e INSTANCE = new e();

        public e() {
            super(3);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Float invoke(Float f, Float f2, Float f3) {
            return invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
        }

        public final Float invoke(float f, float f2, float f3) {
            return Float.valueOf(((f3 - f2) * f) + f2);
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function2<Float, Float, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(2);
        }

        public final void invoke(float f, float f2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ float $dampingX;
        final /* synthetic */ float $dampingY;
        final /* synthetic */ float $distanceX;
        final /* synthetic */ float $distanceY;
        final /* synthetic */ ky8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f, float f2, float f3, float f4, ky8 ky8) {
            super(0);
            this.$distanceX = f;
            this.$distanceY = f2;
            this.$dampingX = f3;
            this.$dampingY = f4;
            this.this$0 = ky8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[scroll] distance: (");
            sb.append(this.$distanceX);
            sb.append(", ");
            sb.append(this.$distanceY);
            sb.append("), damping: (");
            float f = (float) 100;
            sb.append(this.$dampingX * f);
            sb.append("%, ");
            sb.append(this.$dampingY * f);
            sb.append("%), content area: ");
            sb.append(this.this$0.B.k);
            sb.append(", constraint area: ");
            sb.append(this.this$0.B.j);
            return sb.toString();
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<tx0, Unit> {
        final /* synthetic */ float $dampingX;
        final /* synthetic */ float $dampingY;
        final /* synthetic */ float $distanceX;
        final /* synthetic */ float $distanceY;
        final /* synthetic */ ky8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f, float f2, float f3, float f4, ky8 ky8) {
            super(1);
            this.$dampingX = f;
            this.$distanceX = f2;
            this.$dampingY = f3;
            this.$distanceY = f4;
            this.this$0 = ky8;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
            invoke(tx0);
            return Unit.INSTANCE;
        }

        public final void invoke(tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "$this$changeTransform");
            ygc k = ygc.k();
            float f = this.$dampingX;
            float f2 = this.$distanceX;
            float f3 = this.$dampingY;
            float f4 = this.$distanceY;
            ky8 ky8 = this.this$0;
            k.t0((1.0f - f) * f2, (1.0f - f3) * f4);
            ky8.m.m(k);
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<tx0, Unit> {
        final /* synthetic */ ky8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ky8 ky8) {
            super(1);
            this.this$0 = ky8;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
            invoke(tx0);
            return Unit.INSTANCE;
        }

        public final void invoke(tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "$this$changeTransform");
            this.this$0.t.c(this.this$0.q, tx0.h().c, tx0.h().d, tx0.c().c - tx0.h().c, tx0.c().d - tx0.h().d);
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ float $translateHorizontal;
        final /* synthetic */ float $translateVertical;
        final /* synthetic */ ky8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f, float f2, ky8 ky8) {
            super(0);
            this.$translateHorizontal = f;
            this.$translateVertical = f2;
            this.this$0 = ky8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[snapPositionBack] correct offset: (" + this.$translateHorizontal + ", " + this.$translateVertical + "), display area: " + this.this$0.g + ", correct from " + this.this$0.p + ", " + this.this$0.p.h;
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ ky8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(ky8 ky8) {
            super(0);
            this.this$0 = ky8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[snapback] can constraint pose: " + this.this$0.q();
        }
    }

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ float $pivotX;
        final /* synthetic */ float $pivotY;
        final /* synthetic */ ky8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(ky8 ky8, float f, float f2) {
            super(0);
            this.this$0 = ky8;
            this.$pivotX = f;
            this.$pivotY = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[zoomOut] " + this.this$0.z.invoke() + ", zoom to " + (this.this$0.G.invoke().floatValue() * ((float) 100)) + "% around pivot(" + this.$pivotX + ", " + this.$pivotY + "), content size: " + this.this$0.f + ", display size: " + this.this$0.g + ", canConstraintPose=" + this.this$0.q();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ky8(Context context, hwk hwk) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hwk, "onGetLogTag");
        this.z = hwk;
        a[] aVarArr = {a.AUTO_ANIM, a.SNAPBACK_POSITION, a.SNAPBACK_ROTATE, a.SNAPBACK_SCALE, a.ZOOM_IN, a.ZOOM_OUT};
        Intrinsics.checkNotNullParameter(aVarArr, "states");
        ved<a> ved = new ved<>();
        for (int i2 = 0; i2 < 6; i2++) {
            ved.b(aVarArr[i2], false);
        }
        this.D = ved;
        this.E = new dz8(this);
        this.F = new cz8(this);
        this.G = new gz8(this);
        this.H = new kz8(this);
        this.I = new lz8(this);
        this.J = new hz8(this);
        this.K = new iz8(this);
        this.L = new jz8(this);
        this.M = new ez8(this);
        this.N = new fz8(this);
        this.O = new bz8(this);
        this.R = true;
        this.S = true;
        this.T = true;
        this.U = true;
    }

    @MainThread
    public final void A(float f2, float f3) {
        if (n85.f7485a.f5563a) {
            n85.e("GestureScrollerAnimControl", new l(this, f2, f3));
        }
        if (q()) {
            float floatValue = this.G.invoke().floatValue();
            f(floatValue, floatValue, f2, f3);
            this.D.b(a.ZOOM_OUT, true);
            d();
        }
    }

    @Override // com.oplus.aiunit.vision.tx0
    @MainThread
    public final void a(float f2, float f3) {
        y(f2, f3, f.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final void b(boolean z) {
        this.U = z;
    }

    @Override // com.oplus.aiunit.vision.tx0
    @MainThread
    public final boolean d() {
        if (n85.f7485a.f5563a) {
            n85.e("GestureScrollerAnimControl", new k(this));
        }
        boolean z = false;
        if (!q()) {
            return false;
        }
        qz8 qz8 = qz8.INSTANCE;
        hkh hkh = this.j;
        float floatValue = qz8.invoke((qz8) Float.valueOf(hkh.e)).floatValue();
        if (n85.f7485a.f5563a) {
            n85.e("GestureScrollerAnimControl", new pz8(floatValue));
        }
        a aVar = a.SNAPBACK_ROTATE;
        ved<a> ved = this.D;
        ved.b(aVar, true);
        w(floatValue, t(), u());
        if (hkh.e == 0.0f) {
            z = true;
        }
        if (z) {
            ny8 ny8 = new ny8(this);
            float f2 = hkh.f5123a;
            float a2 = kw5.a(hkh.b, f2, 0.5f, f2);
            float floatValue2 = ny8.invoke((ny8) Float.valueOf(a2)).floatValue();
            if (n85.f7485a.f5563a) {
                n85.e("GestureScrollerAnimControl", new my8(a2, floatValue2));
            }
            ved.b(a.SNAPBACK_SCALE, true);
            f(floatValue2, floatValue2, t(), u());
        } else {
            float floatValue3 = this.G.invoke().floatValue();
            f(floatValue3, floatValue3, t(), u());
            ved.b(a.ZOOM_OUT, true);
        }
        return z();
    }

    @Override // com.oplus.aiunit.vision.tx0
    @MainThread
    public final void f(float f2, float f3, float f4, float f5) {
        hkh hkh = this.j;
        x(f2 / hkh.f5123a, f3 / hkh.b, f4, f5);
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final Function0<Float> g() {
        return this.G;
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final Function0<Float> i() {
        return this.J;
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final Function0<Float> j() {
        return this.K;
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final Function0<Float> k() {
        return this.E;
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final void l(boolean z) {
        this.T = z;
    }

    public final float t() {
        tan tan = this.A;
        if (Float.isNaN(tan.b[0])) {
            return this.g.a();
        }
        return tan.b[0];
    }

    public final float u() {
        tan tan = this.A;
        if (Float.isNaN(tan.b[1])) {
            return this.g.b();
        }
        return tan.b[1];
    }

    public final void v() {
        g35 g35 = this.B;
        RectF rectF = g35.j;
        qza qza = this.g;
        rectF.set((float) qza.f9220a, (float) qza.b, (float) qza.c, (float) qza.d);
        RectF rectF2 = g35.k;
        com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar = this.p;
        rectF2.set(aVar.h(), aVar.j(), aVar.i(), aVar.g());
        g35.l = this.G.invoke().floatValue();
        g35.m = this.E.invoke().floatValue();
        hkh hkh = this.j;
        float f2 = hkh.f5123a;
        g35.n = kw5.a(hkh.b, f2, 0.5f, f2);
    }

    @MainThread
    public final void w(float f2, float f3, float f4) {
        float f5 = (f2 % 360.0f) - (this.j.e % 360.0f);
        if (n85.f7485a.f5563a) {
            n85.e("GestureScrollerAnimControl", new mz8(f5, f3, f4));
        }
        if (!this.D.a(a.AUTO_ANIM)) {
            tan tan = this.A;
            tan.b[0] = f3;
            tan.d();
            tan.b[1] = f4;
            tan.d();
        }
        n(new nz8(f5, f3, f4, this), new oz8(this));
    }

    @MainThread
    public final void x(float f2, float f3, float f4, float f5) {
        float f6;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        StackTraceElement stackTraceElement;
        float f7;
        if (!this.D.a(a.AUTO_ANIM)) {
            tan tan = this.A;
            tan.b[0] = f4;
            tan.d();
            tan.b[1] = f5;
            tan.d();
        }
        v();
        float f8 = ((f3 - f2) * 0.5f) + f2;
        g35 g35 = this.B;
        if (!g35.i.invoke().booleanValue()) {
            f6 = 0.0f;
        } else if (f8 > 1.0f) {
            float f9 = g35.n * f8;
            float f10 = g35.m;
            if (f9 > f10) {
                f7 = RangesKt.coerceAtMost(((f9 / f10) - 1.0f) / g35.c.invoke().floatValue(), 1.0f);
                f6 = f7;
            }
            f7 = 0.0f;
            f6 = f7;
        } else {
            float f11 = g35.n * f8;
            float f12 = g35.l;
            if (f11 < f12) {
                f7 = RangesKt.coerceAtMost((1.0f - (f11 / f12)) / g35.b.invoke().floatValue(), 1.0f);
                f6 = f7;
            }
            f7 = 0.0f;
            f6 = f7;
        }
        e eVar = e.INSTANCE;
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            z = false;
        } else {
            z = true;
        }
        Object obj = "Unknown code";
        if (!z) {
            n85.c("GestureScrollerAnimControl", "[scale] delta scaleX isn't finite: " + f2 + ", check your algo carefully!", new Throwable("Illegal algorithm"));
        } else {
            if (f2 == 0.0f) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                StringBuilder sb = new StringBuilder("[scale] warning, an ScaleX to 0% request received from ");
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                if (stackTrace.length >= 2) {
                    stackTraceElement = stackTrace[1];
                } else if (stackTrace.length == 1) {
                    stackTraceElement = stackTrace[0];
                } else {
                    stackTraceElement = obj;
                }
                sb.append(stackTraceElement);
                n85.f("GestureScrollerAnimControl", sb.toString(), null);
            }
        }
        if (Float.isInfinite(f3) || Float.isNaN(f3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            n85.c("GestureScrollerAnimControl", "[scale] delta scaleY isn't finite: " + f3 + ", check your algo carefully!", new Throwable("Illegal algorithm"));
        } else {
            if (f3 == 0.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                StringBuilder sb2 = new StringBuilder("[scale] warning, an ScaleY to 0% request received from ");
                StackTraceElement[] stackTrace2 = new Throwable().getStackTrace();
                if (stackTrace2.length >= 2) {
                    obj = stackTrace2[1];
                } else if (stackTrace2.length == 1) {
                    obj = stackTrace2[0];
                }
                sb2.append(obj);
                n85.f("GestureScrollerAnimControl", sb2.toString(), null);
            }
        }
        if (n85.f7485a.f5563a) {
            n85.e("GestureScrollerAnimControl", new b(f2, f3, f4, f5, f6));
        }
        n(new c(f2, eVar, f6, f3, f4, f5, this), new d(this));
    }

    public final void y(float f2, float f3, Function2<? super Float, ? super Float, Unit> function2) {
        Pair pair;
        float f4;
        boolean z;
        float f5;
        float f6;
        float f7;
        Intrinsics.checkNotNullParameter(function2, "unconsumedDistanceCallback");
        v();
        g35 g35 = this.B;
        boolean booleanValue = g35.h.invoke().booleanValue();
        Float valueOf = Float.valueOf(0.0f);
        if (!booleanValue) {
            pair = TuplesKt.to(valueOf, valueOf);
        } else {
            RectF rectF = g35.k;
            float width = rectF.width();
            RectF rectF2 = g35.j;
            if (width < rectF2.width()) {
                f4 = RangesKt.coerceAtLeast(Math.abs(rectF2.centerX() - (rectF.centerX() + f2)), 0.0f);
            } else if (f2 < 0.0f) {
                f4 = RangesKt.coerceAtLeast(rectF2.right - (rectF.right + f2), 0.0f);
            } else {
                f4 = RangesKt.coerceAtMost(rectF2.left - (rectF.left + f2), 0.0f);
            }
            boolean z2 = true;
            if (Float.isInfinite(f4) || Float.isNaN(f4)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                f5 = (float) MathKt.roundToInt(f4);
            } else {
                f5 = 0.0f;
            }
            if (rectF.height() < rectF2.height()) {
                f6 = RangesKt.coerceAtLeast(Math.abs(rectF2.centerY() - (rectF.centerY() + f3)), 0.0f);
            } else if (f3 < 0.0f) {
                f6 = RangesKt.coerceAtLeast(rectF2.bottom - (rectF.bottom + f3), 0.0f);
            } else {
                f6 = RangesKt.coerceAtMost(rectF2.top - (rectF.top + f3), 0.0f);
            }
            if (Float.isInfinite(f6) || Float.isNaN(f6)) {
                z2 = false;
            }
            if (z2) {
                f7 = (float) MathKt.roundToInt(f6);
            } else {
                f7 = 0.0f;
            }
            Function0<Float> function0 = g35.f4401a;
            float f8 = 1.0f;
            float coerceAtMost = RangesKt.coerceAtMost(Math.abs(f5 / function0.invoke().floatValue()), 1.0f);
            if ((f5 < 0.0f && !g35.d.invoke().booleanValue()) || (f5 > 0.0f && !g35.f.invoke().booleanValue())) {
                coerceAtMost = 1.0f;
            }
            float coerceAtMost2 = RangesKt.coerceAtMost(Math.abs(f7 / function0.invoke().floatValue()), 1.0f);
            if ((f7 >= 0.0f || g35.e.invoke().booleanValue()) && (f7 <= 0.0f || g35.g.invoke().booleanValue())) {
                f8 = coerceAtMost2;
            }
            pair = TuplesKt.to(Float.valueOf(coerceAtMost), Float.valueOf(f8));
        }
        float floatValue = ((Number) pair.component1()).floatValue();
        float floatValue2 = ((Number) pair.component2()).floatValue();
        if (n85.f7485a.f5563a) {
            n85.e("GestureScrollerAnimControl", new g(f2, f3, floatValue, floatValue2, this));
        }
        n(new h(floatValue, f2, floatValue2, f3, this), new i(this));
        function2.invoke(Float.valueOf(floatValue * f2), Float.valueOf(floatValue2 * f3));
    }

    public final boolean z() {
        boolean z;
        float f2;
        float f3;
        boolean z2;
        if (!q()) {
            return false;
        }
        float a2 = this.g.a();
        tan tan = this.A;
        tan.b[0] = a2;
        tan.d();
        tan.b[1] = this.g.b();
        tan.d();
        com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar = this.p;
        float h2 = aVar.h();
        float i2 = aVar.i();
        float j2 = aVar.j();
        float g2 = aVar.g();
        float f4 = i2 - h2;
        float f5 = g2 - j2;
        float f6 = (f4 / 2.0f) + h2;
        float f7 = (f5 / 2.0f) + j2;
        qza qza = this.g;
        int i3 = qza.f9220a;
        int i4 = (h2 > ((float) i3) ? 1 : (h2 == ((float) i3) ? 0 : -1));
        int i5 = qza.c;
        if (i4 > 0 || i2 < ((float) i5) || j2 > ((float) qza.b) || g2 < ((float) qza.d)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return false;
        }
        if (f4 <= ((float) (i5 - i3))) {
            f2 = qza.a() - f6;
        } else if (qza.a() < f6) {
            f2 = RangesKt.coerceAtMost(((float) this.g.f9220a) - h2, 0.0f);
        } else {
            f2 = RangesKt.coerceAtLeast(((float) this.g.c) - i2, 0.0f);
        }
        qza qza2 = this.g;
        if (f5 <= ((float) (qza2.d - qza2.b))) {
            f3 = qza2.b() - f7;
        } else if (qza2.b() < f7) {
            f3 = RangesKt.coerceAtMost(((float) this.g.b) - j2, 0.0f);
        } else {
            f3 = RangesKt.coerceAtLeast(((float) this.g.d) - g2, 0.0f);
        }
        this.D.b(a.SNAPBACK_POSITION, true);
        one one = this.t;
        if (one.d != 1 || one.b()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return false;
        }
        if (n85.f7485a.f5563a) {
            n85.e("GestureScrollerAnimControl", new j(f2, f3, this));
        }
        a(f2, f3);
        return true;
    }
}
