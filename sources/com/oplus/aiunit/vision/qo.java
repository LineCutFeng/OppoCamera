package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Size;
import android.view.Choreographer;
import android.view.animation.Interpolator;
import androidx.annotation.MainThread;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.hkh;
import com.oplus.aiunit.vision.mne;
import com.oplus.aiunit.vision.qo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.photopager.animationcontrol.scrollerimpl.BoundingBox;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public abstract class qo implements tx0 {
    public static final a y = a.INSTANCE;
    public Function1<? super Boolean, Unit> b;
    public final ygc k;
    public final ygc l;
    public final ygc m;
    public final one t;
    public final one u;
    public final mne v;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9080a = true;
    public final ux0 c = new ux0();
    public final py0 d = new py0(null);
    public Function1<? super tx0, Unit> e = d.INSTANCE;
    public Size f = new Size(0, 0);
    public qza g = new qza(0, 0, 0, 0);
    public final hkh h = hkh.b.a();
    public final hkh i = hkh.b.a();
    public final hkh j = hkh.b.a();
    public final com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a n = new com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a();
    public final com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a o = new com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a();
    public final com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a p = new com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a();
    public long q = 250;
    public long r = 250;
    public long s = 250;
    public final Choreographer w = Choreographer.getInstance();
    public final po x = new po(this);

    /* compiled from: AbsScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Float, Float> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }

        public final Float invoke(float f) {
            return Float.valueOf(1.0f - ((float) Math.pow((double) (1.0f - f), (double) 2.5f)));
        }
    }

    /* compiled from: AbsScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[abortAnimation]";
        }
    }

    /* compiled from: AbsScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[forceFinish]";
        }
    }

    /* compiled from: AbsScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<tx0, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        public final void invoke(tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "<anonymous parameter 0>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
            invoke(tx0);
            return Unit.INSTANCE;
        }
    }

    public qo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        xli<hkh> xli = hkh.h;
        ygc k = ygc.k();
        Intrinsics.checkNotNullExpressionValue(k, "obtain()");
        this.k = k;
        ygc k2 = ygc.k();
        Intrinsics.checkNotNullExpressionValue(k2, "obtain()");
        this.l = k2;
        ygc k3 = ygc.k();
        Intrinsics.checkNotNullExpressionValue(k3, "obtain()");
        this.m = k3;
        this.t = new one(context, new Interpolator() { // from class: com.oplus.aiunit.vision.mo
            {
                qo.a aVar = qo.y;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                qo.a aVar = qo.y;
                Intrinsics.checkNotNullParameter(aVar, "$tmp0");
                return aVar.invoke((qo.a) Float.valueOf(f)).floatValue();
            }
        });
        one one = new one(context, new Interpolator() { // from class: com.oplus.aiunit.vision.no
            {
                qo.a aVar = qo.y;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                qo.a aVar = qo.y;
                Intrinsics.checkNotNullParameter(aVar, "$tmp0");
                return aVar.invoke((qo.a) Float.valueOf(f)).floatValue();
            }
        });
        one.c(0, 1.0f, 1.0f, 0.0f, 0.0f);
        one.f8127a.c();
        one.b.c();
        one.a();
        this.u = one;
        this.v = new mne(context, new oo());
    }

    @Override // com.oplus.aiunit.vision.tx0
    @MainThread
    public final void abortAnimation() {
        n85.b("AbsScrollerAnimControl", b.INSTANCE);
        one one = this.u;
        one.f8127a.l = true;
        one.b.l = true;
        one one2 = this.t;
        one2.f8127a.l = true;
        one2.b.l = true;
        this.v.f7247a.f = true;
        ygc ygc = this.l;
        ygc ygc2 = this.m;
        oc7.a(ygc, ygc2);
        oc7.b(ygc2, this.j);
        akd.d(ygc, this.o);
        akd.d(ygc2, this.p);
        s("abortAnimation");
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final hkh c() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final hkh e() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final hkh h() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.tx0
    public final boolean m() {
        int a2 = this.c.a();
        if (a2 == 1 || a2 == 2) {
            return true;
        }
        return false;
    }

    public final void n(Function1<? super tx0, Unit> function1, Function1<? super tx0, Unit> function12) {
        Intrinsics.checkNotNullParameter(function1, "calcFinalTransform");
        Intrinsics.checkNotNullParameter(function12, "setupInterpolateScroller");
        function1.invoke(this);
        hkh hkh = this.j;
        ygc ygc = this.m;
        oc7.b(ygc, hkh);
        akd.d(ygc, this.p);
        function12.invoke(this);
        s("changeTransform");
    }

    public final void o(qza qza, qza qza2, float f) {
        if (q()) {
            ygc ygc = this.l;
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar = this.o;
            akd.d(ygc, aVar);
            xli<hkh> xli = hkh.h;
            hkh a2 = hkh.b.a();
            ygc ygc2 = this.m;
            oc7.b(ygc2, a2);
            hkh a3 = hkh.b.a();
            oc7.b(ygc, a3);
            aVar.getClass();
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar2 = new com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a();
            BoundingBox.a(aVar2, aVar);
            BoundingBox.a(aVar2.h, aVar.h);
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar3 = this.p;
            aVar3.getClass();
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar4 = new com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a();
            BoundingBox.a(aVar4, aVar3);
            BoundingBox.a(aVar4.h, aVar3.h);
            aVar.k((float) this.f.getWidth(), (float) this.f.getHeight());
            aVar3.k((float) this.f.getWidth(), (float) this.f.getHeight());
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar5 = this.n;
            aVar5.k((float) this.f.getWidth(), (float) this.f.getHeight());
            akd.d(ygc, aVar);
            akd.d(ygc2, aVar3);
            ky8 ky8 = (ky8) this;
            Intrinsics.checkNotNullParameter(qza, "savedDisplayArea");
            Intrinsics.checkNotNullParameter(qza2, "currentDisplayArea");
            Intrinsics.checkNotNullParameter(a3, "savedCurrentPose");
            Intrinsics.checkNotNullParameter(a2, "savedFinalPose");
            Intrinsics.checkNotNullParameter(aVar2, "savedCurrentAabb");
            Intrinsics.checkNotNullParameter(aVar4, "savedFinalAabb");
            ky8.A(0.0f, 0.0f);
            ky8.p();
            ygc ygc3 = ky8.m;
            ygc ygc4 = ky8.k;
            oc7.a(ygc3, ygc4);
            akd.d(ygc4, ky8.n);
            oc7.b(ygc4, ky8.h);
            float t = ky8.t();
            float u = ky8.u();
            if (aVar2.i() - aVar2.h() > 0.0f && aVar2.g() - aVar2.j() > 0.0f) {
                float f2 = a3.f5123a;
                if (Math.abs((((a3.b - f2) * 0.5f) + f2) - f) >= 0.001f && (qza.e || Intrinsics.areEqual(qza, qza2))) {
                    boolean z = ky8.T;
                    boolean z2 = ky8.U;
                    ky8.T = false;
                    ky8.U = false;
                    float i = (aVar2.i() + aVar2.h()) * 0.5f;
                    float g = (aVar2.g() + aVar2.j()) * 0.5f;
                    ky8.w(a3.e, i, g);
                    ky8.p();
                    com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar6 = ky8.o;
                    float i2 = (aVar6.i() + aVar6.h()) * 0.5f;
                    float g2 = 0.5f * (aVar6.g() + aVar6.j());
                    float max = Math.max(aVar2.i() - aVar2.h(), aVar2.g() - aVar2.j()) / Math.max(aVar6.i() - aVar6.h(), aVar6.g() - aVar6.j());
                    ky8.x(max, max, i2, g2);
                    ky8.p();
                    ky8.a(i - i2, g - g2);
                    if (!Intrinsics.areEqual(qza, qza2)) {
                        ky8.a(qza2.a() - qza.a(), qza2.b() - qza.b());
                    }
                    ky8.p();
                    ky8.T = z;
                    ky8.U = z2;
                    ky8.w(a2.e, t, u);
                }
            }
            ygc ygc5 = this.k;
            akd.d(ygc5, aVar5);
            oc7.b(ygc5, this.h);
            a3.n0();
            a2.n0();
        }
    }

    @MainThread
    public final void p() {
        n85.b("AbsScrollerAnimControl", c.INSTANCE);
        one one = this.t;
        one.f8127a.c();
        one.b.c();
        one one2 = this.u;
        one2.f8127a.c();
        one2.b.c();
        mne.a aVar = this.v.f7247a;
        aVar.b = aVar.c;
        aVar.f = true;
        ygc ygc = this.m;
        ygc ygc2 = this.l;
        oc7.a(ygc, ygc2);
        oc7.b(ygc2, this.i);
        akd.d(ygc2, this.o);
        akd.d(ygc, this.p);
        s("forceFinish");
    }

    public final boolean q() {
        if (this.g.e || this.f.getWidth() <= 0 || this.f.getHeight() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
        if (r1 == false) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float r() {
        /*
            r6 = this;
            com.oplus.aiunit.vision.hkh r0 = r6.j
            float r1 = r0.f5123a
            float r0 = r0.b
            r2 = 1056964608(0x3f000000, float:0.5)
            float r0 = com.oplus.aiunit.vision.kw5.a(r0, r1, r2, r1)
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x001c
            boolean r1 = java.lang.Float.isNaN(r0)
            if (r1 != 0) goto L_0x001c
            r1 = r2
            goto L_0x001d
        L_0x001c:
            r1 = r3
        L_0x001d:
            r4 = 0
            if (r1 == 0) goto L_0x002a
            int r1 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r1 != 0) goto L_0x0026
            r1 = r2
            goto L_0x0027
        L_0x0026:
            r1 = r3
        L_0x0027:
            if (r1 != 0) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r2 = r3
        L_0x002b:
            com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a r1 = r6.p
            if (r2 == 0) goto L_0x003e
            float r3 = r1.i()
            float r5 = r1.h()
            float r3 = r3 - r5
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 / r0
            goto L_0x0045
        L_0x003e:
            android.util.Size r3 = r6.f
            int r3 = r3.getWidth()
            float r3 = (float) r3
        L_0x0045:
            if (r2 == 0) goto L_0x0056
            float r2 = r1.g()
            float r1 = r1.j()
            float r2 = r2 - r1
            float r1 = java.lang.Math.abs(r2)
            float r1 = r1 / r0
            goto L_0x005d
        L_0x0056:
            android.util.Size r0 = r6.f
            int r0 = r0.getHeight()
            float r1 = (float) r0
        L_0x005d:
            com.oplus.aiunit.vision.qza r6 = r6.g
            int r0 = r6.c
            int r2 = r6.f9220a
            int r0 = r0 - r2
            float r0 = (float) r0
            int r2 = r6.d
            int r6 = r6.b
            int r2 = r2 - r6
            float r6 = (float) r2
            int r2 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x008a
            int r2 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x0074
            goto L_0x008a
        L_0x0074:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x008a
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x007d
            goto L_0x008a
        L_0x007d:
            float r2 = r3 / r1
            float r4 = r0 / r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0088
            float r4 = r0 / r3
            goto L_0x008a
        L_0x0088:
            float r4 = r6 / r1
        L_0x008a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qo.r():float");
    }

    public final void s(String str) {
        boolean z = n85.f7485a.f5563a;
        boolean z2 = this.f9080a;
        if (z) {
            String str2 = "[invalidate] canInvalidate=" + z2 + " from:" + str;
            Intrinsics.checkNotNullParameter("AbsScrollerAnimControl", TriggerEvent.NOTIFICATION_TAG);
            Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
            n85.b.invoke("AbsScrollerAnimControl", null, new p85(str2));
        }
        if (z2) {
            Choreographer choreographer = this.w;
            po poVar = this.x;
            choreographer.removeFrameCallback(poVar);
            choreographer.postFrameCallback(poVar);
        }
    }
}
