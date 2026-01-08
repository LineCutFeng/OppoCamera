package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.aiunit.vision.m54;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.tii;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.afx.AudioFrameBuffer;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systems.presentation.PresentationSystem$onUpdateEntities$lambda$5$$inlined$obtain$libcobox_release$1;
import com.oplus.gallery.cobox.systems.presentation.PresentationSystem$onUpdateEntities$lambda$5$$inlined$obtain$libcobox_release$2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* compiled from: PresentationSystem.kt */
@SourceDebugExtension({"SMAP\nPresentationSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationSystem.kt\ncom/oplus/gallery/cobox/systems/presentation/PresentationSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,440:1\n41#2,5:441\n41#2,5:447\n41#2,5:452\n41#2,5:482\n1855#3:446\n1856#3:457\n191#4,2:458\n193#4,2:463\n195#4,2:469\n243#4,8:471\n198#4:480\n372#5,3:460\n375#5,4:465\n1#6:479\n1#6:481\n*S KotlinDebug\n*F\n+ 1 PresentationSystem.kt\ncom/oplus/gallery/cobox/systems/presentation/PresentationSystem\n*L\n127#1:441,5\n160#1:447,5\n167#1:452,5\n356#1:482,5\n155#1:446\n155#1:457\n186#1:458,2\n186#1:463,2\n186#1:469,2\n186#1:471,8\n186#1:480\n186#1:460,3\n186#1:465,4\n186#1:479\n*E\n"})
/* loaded from: classes8.dex */
public final class nrh extends e6l {
    public static final /* synthetic */ KProperty<Object>[] w = {it1.a(nrh.class, "layoutContainer", "getLayoutContainer()Lcom/oplus/gallery/cobox/components/LayoutContainer;", 0)};
    public zri q;
    public yk7 r;
    public xi7 s;
    public final Lazy g = LazyKt.lazy(new jrh(this));
    public final Lazy h = LazyKt.lazy(new mrh(this));
    public final Lazy i = LazyKt.lazy(new hrh(this));
    public final Lazy j = LazyKt.lazy(new wrh(this));
    public final Lazy k = LazyKt.lazy(new grh(this));
    public final Lazy l = LazyKt.lazy(new vrh(this));
    public final Lazy m = LazyKt.lazy(new ash(this));
    public final e54 n = c(lrh.INSTANCE);
    public final e54 o = c(zrh.INSTANCE);
    public final e54 p = c(irh.INSTANCE);
    public final yfb t = zfb.b(null, new krh(this));
    public final e54 u = c(bsh.INSTANCE);
    public final zri v = new zri();

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ nrh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(nrh nrh) {
            super(1);
            this.this$0 = nrh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            nrh nrh = this.this$0;
            KProperty<Object>[] kPropertyArr = nrh.w;
            nrh.getClass();
            KProperty<?> kProperty = nrh.w[0];
            nrh.t.setValue(nrh, kProperty, (hlb) mh5.a(m9i, hlb.g));
        }
    }

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ nrh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(nrh nrh) {
            super(1);
            this.this$0 = nrh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            this.this$0.r = (yk7) mh5.a(m9i, yk7.s);
        }
    }

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ nrh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(nrh nrh) {
            super(1);
            this.this$0 = nrh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            this.this$0.q = (zri) mh5.a(m9i, zri.w);
        }
    }

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ nrh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(nrh nrh) {
            super(0);
            this.this$0 = nrh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.v.i = null;
        }
    }

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<tii, Unit> {
        public e(Object obj) {
            super(1, obj, nrh.class, "redrawPreviewIfNeeded", "redrawPreviewIfNeeded(Lcom/oplus/gallery/cobox/math3d/geometry/Rect;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            zri zri;
            Intrinsics.checkNotNullParameter(tii, "p0");
            nrh nrh = (nrh) this.receiver;
            KProperty<Object>[] kPropertyArr = nrh.w;
            nrh.getClass();
            if (!tii.u2() && (zri = nrh.q) != null) {
                cj.f("PresentationSystem", new xrh(tii));
                msi msi = (msi) nrh.m.getValue();
                if (msi != null) {
                    msi.K0(new yrh(zri, nrh, tii));
                }
            }
        }
    }

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<ipm> {
        public f(Object obj) {
            super(0, obj, nrh.class, "findRenderTargetTransformBuffer", "findRenderTargetTransformBuffer()Lcom/oplus/gallery/cobox/components/TransformBuffer;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ipm invoke() {
            zri zri = ((nrh) this.receiver).q;
            if (zri != null) {
                return zri.s;
            }
            return null;
        }
    }

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateAssetAreaHoveration] overlayAsset is media";
        }
    }

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateAssetAreaSelection] overlayAsset is media";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nrh() {
        super("presentation", frh.INSTANCE);
        Intrinsics.checkNotNullParameter("presentation", "name");
    }

    public static void i(zri zri, zri zri2) {
        zri2.b = zri.b;
        zri2.c = zri.c;
        zri2.d = zri.d;
        zri2.e = zri.d;
        p38 p38 = zri.f;
        Intrinsics.checkNotNullParameter(p38, "<set-?>");
        zri2.f = p38;
        wj4 wj4 = zri.h;
        Intrinsics.checkNotNullParameter(wj4, "<set-?>");
        zri2.h = wj4;
        zri2.q = zri.q;
        zri2.k = zri.k;
        zri2.l = zri.l;
        zri2.n = zri.n;
        zri2.o = zri.o;
        tii tii = zri.g;
        Intrinsics.checkNotNullParameter(tii, "<set-?>");
        zri2.g = tii;
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void e(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.e(y06, uol);
        this.n.c(new a(this));
        this.p.c(new b(this));
        this.o.c(new c(this));
        this.u.c(n9i.INSTANCE);
        l().U(new d(this));
        l().Z(new e(this));
        l().y0(new f(this));
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void f() {
        super.f();
        this.n.d();
        this.p.d();
        this.u.d();
        this.o.d();
        this.t.setValue(this, w[0], null);
        this.r = null;
        l().Z(null);
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        xi7 xi7;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        s1 E0;
        m54 m54;
        tch k;
        boolean z6;
        AudioFrameBuffer audioFrameBuffer;
        boolean z7;
        Lazy lazy = this.k;
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("PresentationSystem.presentation");
        try {
            yk7 yk7 = this.r;
            if (yk7 != null) {
                xi7 = yk7.n;
            } else {
                xi7 = null;
            }
            this.s = xi7;
            tch k2 = k();
            boolean z8 = true;
            if (k2 == null || !k2.I0()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                cj.e("PresentationSystem", new orh(j));
                return;
            }
            cj.e("PresentationSystem", new prh(j));
            zri zri = this.q;
            if (zri == null || !zri.u) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                cj.e("PresentationSystem", qrh.INSTANCE);
                return;
            }
            float f2 = zri.d;
            float f3 = zri.e;
            if (f2 > 0.0f && f3 > 0.0f) {
                if (this.s != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    tch k3 = k();
                    if (k3 == null || !k3.m()) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (!z7) {
                        cj.f("PresentationSystem", srh.INSTANCE);
                        tch k4 = k();
                        if (k4 != null) {
                            k4.v();
                        }
                        return;
                    }
                }
                for (ra7 ra7 : e54.b) {
                    zri zri2 = (zri) pz9.c(ra7, zri.w);
                    yc1 yc1 = (yc1) pz9.c(ra7, yc1.i);
                    gj.a("PresentationSystem.presentation.renderAudio");
                    if (yc1 != null) {
                        ((xc1) lazy.getValue()).N(yc1.b, 12);
                        if (((xc1) lazy.getValue()).a0() && (audioFrameBuffer = (AudioFrameBuffer) yc1.e.poll()) != null) {
                            ((xc1) lazy.getValue()).C(audioFrameBuffer);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    gj.c();
                    gj.a("PresentationSystem.presentation.renderVideo");
                    if (zri2 != null) {
                        l().F0(zri2, new urh(this, zri2));
                        n(zri2);
                        m(zri2);
                        i(zri2, this.v);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    gj.c();
                }
                if (this.s != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    tch k5 = k();
                    if (k5 == null || !k5.I0()) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (!z6) {
                        cj.f("PresentationSystem", trh.INSTANCE);
                        tch k6 = k();
                        if (k6 != null) {
                            k6.d0();
                        }
                    }
                }
                if (this.s != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    tch k7 = k();
                    if (k7 == null || !k7.I0()) {
                        z8 = false;
                    }
                    if (!z8 && (k = k()) != null) {
                        k.d0();
                    }
                }
                j();
                t1 t1Var = (t1) this.i.getValue();
                if (!(t1Var == null || (E0 = t1Var.E0()) == null)) {
                    ReentrantLock reentrantLock = m54.e;
                    reentrantLock.lock();
                    LinkedHashMap linkedHashMap = m54.c;
                    Object obj = linkedHashMap.get(m54.g.class);
                    if (obj == null) {
                        cj.a("CoboxSystemLifeEvent", PresentationSystem$onUpdateEntities$lambda$5$$inlined$obtain$libcobox_release$1.INSTANCE);
                        obj = new Pools.SimplePool(32);
                        linkedHashMap.put(m54.g.class, obj);
                    }
                    m54 m542 = (m54) ((Pools.SimplePool) obj).acquire();
                    if (m542 == null) {
                        Function0 function0 = (Function0) m54.d.get(m54.g.class);
                        if (function0 != null) {
                            m54 = (m54) function0.invoke();
                        } else {
                            m54 = null;
                        }
                        if (!(m54 instanceof m54.g)) {
                            m54 = null;
                        }
                        m542 = (m54.g) m54;
                        if (m542 == null) {
                            cj.g("CoboxSystemLifeEvent", null, PresentationSystem$onUpdateEntities$lambda$5$$inlined$obtain$libcobox_release$2.INSTANCE);
                            m542 = (m54) m54.g.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        }
                    }
                    Intrinsics.checkNotNull(m542);
                    m542.b.a(j);
                    m54.g gVar = (m54.g) m542;
                    reentrantLock.unlock();
                    E0.d(gVar);
                }
                Unit unit3 = Unit.INSTANCE;
                return;
            }
            cj.f("PresentationSystem", new rrh(f2, f3));
        } finally {
            gj.c();
        }
    }

    public final void j() {
        hlb hlb = (hlb) this.t.getValue(this, w[0]);
        if (hlb != null && !hlb.e) {
            hlb.e = true;
            t1 t1Var = (t1) this.i.getValue();
            if (t1Var != null && !Intrinsics.areEqual(t1Var.Q0().i(), d77.f3141a)) {
                t1Var.E0().v(t1Var.Q0().i());
            }
        }
    }

    public final tch k() {
        return (tch) this.l.getValue();
    }

    public final nph l() {
        return (nph) this.j.getValue();
    }

    public final void m(zri zri) {
        Object obj;
        Object obj2;
        boolean z;
        Iterator it = this.u.b.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            qkm qkm = (qkm) pz9.c((ra7) obj2, qkm.f);
            if (qkm == null || !qkm.c) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        ra7 ra7 = (ra7) obj2;
        if (ra7 != null) {
            clb clb = (clb) pz9.b(ra7, clb.t);
            b71 b71 = ((jcc) pz9.b(ra7, jcc.l)).d;
            if (b71 != null) {
                obj = c71.c(b71);
            }
            if (obj instanceof yhc) {
                cj.e("PresentationSystem", g.INSTANCE);
                return;
            }
            LinkedList linkedList = q38.c;
            q38 d2 = q38.a.d(clb.c, clb.d, 4);
            ipm ipm = zri.s;
            g38.t0(ipm.f, d2);
            q38 d3 = q38.a.d(clb.e, clb.f, 4);
            g38.t0(ipm.f, d3);
            nph l = l();
            LinkedList linkedList2 = tii.d;
            float[] fArr = d2.f8797a;
            float f2 = fArr[0];
            float[] fArr2 = zri.g.f8797a;
            float coerceIn = RangesKt.coerceIn(f2, fArr2[0], fArr2[2]);
            float f3 = fArr[1];
            float[] fArr3 = zri.g.f8797a;
            float coerceIn2 = RangesKt.coerceIn(f3, fArr3[1], fArr3[3]);
            float[] fArr4 = d3.f8797a;
            float f4 = fArr4[0];
            float[] fArr5 = zri.g.f8797a;
            float coerceIn3 = RangesKt.coerceIn(f4, fArr5[0], fArr5[2]);
            float f5 = fArr4[1];
            float[] fArr6 = zri.g.f8797a;
            l.Y(true, tii.b.c(coerceIn, coerceIn2, coerceIn3, RangesKt.coerceIn(f5, fArr6[1], fArr6[3])));
            obj = Unit.INSTANCE;
        }
        if (obj == null) {
            nph l2 = l();
            LinkedList linkedList3 = tii.d;
            l2.Y(false, tii.b.a());
        }
    }

    public final void n(zri zri) {
        Object obj;
        Object obj2;
        boolean z;
        Iterator it = this.u.b.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            qkm qkm = (qkm) pz9.c((ra7) obj2, qkm.f);
            if (qkm == null || !qkm.b) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        ra7 ra7 = (ra7) obj2;
        if (ra7 != null) {
            clb clb = (clb) pz9.b(ra7, clb.t);
            b71 b71 = ((jcc) pz9.b(ra7, jcc.l)).d;
            if (b71 != null) {
                obj = c71.c(b71);
            }
            if (obj instanceof yhc) {
                cj.e("PresentationSystem", h.INSTANCE);
                return;
            }
            LinkedList linkedList = q38.c;
            q38 d2 = q38.a.d(clb.c, clb.d, 4);
            ipm ipm = zri.s;
            g38.t0(ipm.f, d2);
            q38 d3 = q38.a.d(clb.e, clb.f, 4);
            g38.t0(ipm.f, d3);
            nph l = l();
            LinkedList linkedList2 = tii.d;
            float[] fArr = d2.f8797a;
            float f2 = fArr[0];
            float[] fArr2 = zri.g.f8797a;
            float coerceIn = RangesKt.coerceIn(f2, fArr2[0], fArr2[2]);
            float f3 = fArr[1];
            float[] fArr3 = zri.g.f8797a;
            float coerceIn2 = RangesKt.coerceIn(f3, fArr3[1], fArr3[3]);
            float[] fArr4 = d3.f8797a;
            float f4 = fArr4[0];
            float[] fArr5 = zri.g.f8797a;
            float coerceIn3 = RangesKt.coerceIn(f4, fArr5[0], fArr5[2]);
            float f5 = fArr4[1];
            float[] fArr6 = zri.g.f8797a;
            l.P0(true, tii.b.c(coerceIn, coerceIn2, coerceIn3, RangesKt.coerceIn(f5, fArr6[1], fArr6[3])));
            obj = Unit.INSTANCE;
        }
        if (obj == null) {
            nph l2 = l();
            LinkedList linkedList3 = tii.d;
            l2.P0(false, tii.b.a());
        }
    }
}
