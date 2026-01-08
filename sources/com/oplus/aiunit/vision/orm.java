package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.m54;
import com.oplus.aiunit.vision.pv5;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.qkm;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systems.transform.TransformSystem$onUpdateEntities$lambda$4$$inlined$obtain$libcobox_release$1;
import com.oplus.gallery.cobox.systems.transform.TransformSystem$onUpdateEntities$lambda$4$$inlined$obtain$libcobox_release$2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformSystem.kt */
@SourceDebugExtension({"SMAP\nTransformSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformSystem.kt\ncom/oplus/gallery/cobox/systems/transform/TransformSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,708:1\n41#2,3:709\n45#2:737\n1855#3,2:712\n191#4,2:714\n193#4,2:719\n195#4,2:725\n243#4,8:727\n198#4:736\n372#5,3:716\n375#5,4:721\n1#6:735\n1#6:738\n*S KotlinDebug\n*F\n+ 1 TransformSystem.kt\ncom/oplus/gallery/cobox/systems/transform/TransformSystem\n*L\n429#1:709,3\n429#1:737\n435#1:712,2\n451#1:714,2\n451#1:719,2\n451#1:725,2\n451#1:727,8\n451#1:736\n451#1:716,3\n451#1:721,4\n451#1:735\n*E\n"})
/* loaded from: classes8.dex */
public final class orm extends e6l {
    public hlb l;
    public zri m;
    public ra7 v;
    public ra7 w;
    public ra7 x;
    public final e54 g = c(dtm.INSTANCE);
    public final e54 h = c(rrm.INSTANCE);
    public final e54 i = c(osm.INSTANCE);
    public final e54 j = c(hsm.INSTANCE);
    public final e54 k = c(ksm.INSTANCE);
    public final Lazy n = LazyKt.lazy(new trm(this));
    public final Lazy o = LazyKt.lazy(new psm(this));
    public final Lazy p = LazyKt.lazy(new lsm(this));
    public final Lazy q = LazyKt.lazy(new jsm(this));
    public final Lazy r = LazyKt.lazy(new fsm(this));
    public final ey3 s = new ey3(new wrm(this), new xrm(this), new yrm(this), zrm.INSTANCE, new asm(this), new bsm(this), new csm(this), new dsm(this), new esm(this), new urm(this), new vrm(this));
    public final Lazy t = LazyKt.lazy(new nsm(this));
    public final a u = new a(new gsm(this));
    public final tsm y = new tsm(this);

    /* compiled from: TransformSystem.kt */
    @SourceDebugExtension({"SMAP\nTransformSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformSystem.kt\ncom/oplus/gallery/cobox/systems/transform/TransformSystem$CoordinateMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,708:1\n1#2:709\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Function0<ipm> f8188a;

        /* compiled from: TransformSystem.kt */
        /* renamed from: com.oplus.aiunit.vision.orm$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0376a extends Lambda implements Function0<String> {
            final /* synthetic */ String $targetName;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0376a(String str) {
                super(0);
                this.$targetName = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return if3.a("[mapPointTo", this.$targetName, "] TransformBuffer not found, can't map coordinate, will bypass mapping");
            }
        }

        /* compiled from: TransformSystem.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function2<Float, Float, PointF> {
            public static final b INSTANCE = new b();

            public b() {
                super(2);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ PointF invoke(Float f, Float f2) {
                return invoke(f.floatValue(), f2.floatValue());
            }

            public final PointF invoke(float f, float f2) {
                return new PointF(f, f2);
            }
        }

        public a(gsm gsm) {
            Intrinsics.checkNotNullParameter(gsm, "onGetTransformBuffer");
            this.f8188a = gsm;
        }

        public static Object a(g38 g38, float f, float f2, Function2 function2) {
            th = null;
            if (g38 != null) {
                LinkedList linkedList = q38.c;
                q38 b2 = q38.a.b(f, f2, 0.0f, 0.0f);
                float[] fArr = b2.f8797a;
                g38.t0(g38, b2);
                try {
                    Object invoke = function2.invoke(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
                    if (invoke != null) {
                        return invoke;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        CloseableKt.closeFinally(b2, th);
                    }
                }
            }
            cj.d("TransformSystem", th, new nrm("Layout"), 2);
            return function2.invoke(Float.valueOf(f), Float.valueOf(f2));
        }

        public static Object c(String str, g38 g38, float f, float f2, Function2 function2) {
            th = null;
            if (g38 != null) {
                LinkedList linkedList = q38.c;
                q38 d = q38.a.d(f, f2, 4);
                float[] fArr = d.f8797a;
                g38.t0(g38, d);
                try {
                    Object invoke = function2.invoke(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
                    if (invoke != null) {
                        return invoke;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        CloseableKt.closeFinally(d, th);
                    }
                }
            }
            cj.d("TransformSystem", th, new C0376a(str), 2);
            return function2.invoke(Float.valueOf(f), Float.valueOf(f2));
        }

        public final void b(float f, float f2, Function2 function2) {
            g38 g38;
            Intrinsics.checkNotNullParameter(function2, "onResult");
            ipm invoke = this.f8188a.invoke();
            if (invoke != null) {
                g38 = invoke.e;
            } else {
                g38 = null;
            }
            a(g38, f, f2, function2);
        }

        public final PointF d(float f, float f2) {
            return (PointF) e(f, f2, b.INSTANCE);
        }

        public final <R> R e(float f, float f2, Function2<? super Float, ? super Float, ? extends R> function2) {
            g38 g38;
            Intrinsics.checkNotNullParameter(function2, "onResult");
            ipm invoke = this.f8188a.invoke();
            if (invoke != null) {
                g38 = invoke.e;
            } else {
                g38 = null;
            }
            return (R) c("Layout", g38, f, f2, function2);
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8189a;

        static {
            int[] iArr = new int[LayoutManager.LayoutClassification.values().length];
            try {
                iArr[LayoutManager.LayoutClassification.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8189a = iArr;
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $cause;
        final /* synthetic */ ra7 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ra7 ra7, String str) {
            super(0);
            this.$it = ra7;
            this.$cause = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ra7 ra7 = this.$it;
            String str = this.$cause;
            return "[markSelectStateInvalidate] selectedEntity=" + ra7 + ", " + str;
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ orm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(orm orm) {
            super(1);
            this.this$0 = orm;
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
            orm orm = this.this$0;
            ra7 ra7 = (ra7) CollectionsKt.firstOrNull(m9i.a());
            orm.m = ra7 != null ? (zri) pz9.c(ra7, zri.w) : null;
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ orm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(orm orm) {
            super(1);
            this.this$0 = orm;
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
            this.this$0.s.l = (ra7) CollectionsKt.firstOrNull(m9i.a());
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ orm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(orm orm) {
            super(1);
            this.this$0 = orm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            int i;
            pv5 pv5;
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            orm orm = this.this$0;
            ra7 ra7 = (ra7) CollectionsKt.firstOrNull(m9i.a());
            LayoutManager.LayoutClassification layoutClassification = null;
            orm.l = ra7 != null ? (hlb) pz9.c(ra7, hlb.g) : null;
            orm orm2 = this.this$0;
            ey3 ey3 = orm2.s;
            hlb hlb = orm2.l;
            LayoutManager.LayoutClassification layoutClassification2 = hlb != null ? hlb.b : null;
            if (layoutClassification2 == null) {
                i = -1;
            } else {
                i = b.f8189a[layoutClassification2.ordinal()];
            }
            boolean z = true;
            if (i == 1) {
                pv5 = pv5.a.o;
            } else if (i != 2) {
                pv5 = pv5.b.m;
            } else {
                pv5 = pv5.a.o;
            }
            ey3.getClass();
            Intrinsics.checkNotNullParameter(pv5, "<set-?>");
            ey3.m = pv5;
            v2b v2b = (v2b) this.this$0.q.getValue();
            okm A = v2b != null ? v2b.A() : null;
            if (A != null) {
                hlb hlb2 = this.this$0.l;
                if ((hlb2 != null ? hlb2.b : null) != LayoutManager.LayoutClassification.VERTICAL) {
                    if (hlb2 != null) {
                        layoutClassification = hlb2.b;
                    }
                    if (layoutClassification != LayoutManager.LayoutClassification.HORIZONTAL) {
                        z = false;
                    }
                }
                A.a(z);
            }
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ra7 ra7) {
            super(0);
            this.$entity = ra7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return if3.a("[setSelectedEntity] '", this.$entity.getName(), "' is unselected");
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ra7 ra7) {
            super(0);
            this.$entity = ra7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return if3.a("[setSelectedEntity] '", this.$entity.getName(), "' is selected");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public orm() {
        super("transform", mrm.INSTANCE);
        Intrinsics.checkNotNullParameter("transform", "name");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.ra7 i(com.oplus.aiunit.vision.orm r4, float r5, float r6) {
        /*
            com.oplus.aiunit.vision.ra7 r0 = r4.k(r5, r6)
            com.oplus.aiunit.vision.srm r1 = new com.oplus.aiunit.vision.srm
            r1.<init>(r4, r5, r6)
            kotlin.Lazy r5 = kotlin.LazyKt.lazy(r1)
            r6 = 1
            r1 = 0
            if (r0 == 0) goto L_0x0036
            com.oplus.aiunit.vision.jcc$a r2 = com.oplus.aiunit.vision.jcc.l
            com.oplus.aiunit.vision.nn4 r2 = com.oplus.aiunit.vision.pz9.c(r0, r2)
            com.oplus.aiunit.vision.jcc r2 = (com.oplus.aiunit.vision.jcc) r2
            if (r2 == 0) goto L_0x0036
            com.oplus.aiunit.vision.b71 r3 = r2.c
            if (r3 == 0) goto L_0x0031
            boolean r3 = r2.g
            if (r3 != 0) goto L_0x002f
            boolean r3 = r2.h
            if (r3 != 0) goto L_0x002f
            boolean r3 = r2.i
            if (r3 != 0) goto L_0x002f
            boolean r2 = r2.j
            if (r2 == 0) goto L_0x0031
        L_0x002f:
            r2 = r6
            goto L_0x0032
        L_0x0031:
            r2 = r1
        L_0x0032:
            if (r2 != r6) goto L_0x0036
            r2 = r6
            goto L_0x0037
        L_0x0036:
            r2 = r1
        L_0x0037:
            if (r2 != 0) goto L_0x003a
            goto L_0x0087
        L_0x003a:
            com.oplus.aiunit.vision.clb$a r2 = com.oplus.aiunit.vision.clb.t
            com.oplus.aiunit.vision.nn4 r2 = com.oplus.aiunit.vision.pz9.c(r0, r2)
            com.oplus.aiunit.vision.clb r2 = (com.oplus.aiunit.vision.clb) r2
            if (r2 == 0) goto L_0x0051
            java.lang.Object r3 = r5.getValue()
            android.graphics.PointF r3 = (android.graphics.PointF) r3
            boolean r2 = l(r2, r3)
            if (r2 != r6) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r6 = r1
        L_0x0052:
            if (r6 == 0) goto L_0x0055
            goto L_0x0087
        L_0x0055:
            java.lang.Object r5 = r5.getValue()
            android.graphics.PointF r5 = (android.graphics.PointF) r5
            com.oplus.aiunit.vision.e54 r4 = r4.g
            java.util.LinkedHashSet r4 = r4.b
            java.util.Iterator r4 = r4.iterator()
        L_0x0063:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0083
            java.lang.Object r6 = r4.next()
            r0 = r6
            com.oplus.aiunit.vision.ra7 r0 = (com.oplus.aiunit.vision.ra7) r0
            com.oplus.aiunit.vision.clb$a r2 = com.oplus.aiunit.vision.clb.t
            com.oplus.aiunit.vision.nn4 r0 = com.oplus.aiunit.vision.pz9.c(r0, r2)
            com.oplus.aiunit.vision.clb r0 = (com.oplus.aiunit.vision.clb) r0
            if (r0 == 0) goto L_0x007f
            boolean r0 = l(r0, r5)
            goto L_0x0080
        L_0x007f:
            r0 = r1
        L_0x0080:
            if (r0 == 0) goto L_0x0063
            goto L_0x0084
        L_0x0083:
            r6 = 0
        L_0x0084:
            r0 = r6
            com.oplus.aiunit.vision.ra7 r0 = (com.oplus.aiunit.vision.ra7) r0
        L_0x0087:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.orm.i(com.oplus.aiunit.vision.orm, float, float):com.oplus.aiunit.vision.ra7");
    }

    public static final ra7 j(orm orm, float f2, float f3, boolean z) {
        Unit unit;
        ra7 k = orm.k(f2, f3);
        if (k != null) {
            if (!z || !Intrinsics.areEqual(orm.w, k)) {
                cj.a("TransformSystem", rsm.INSTANCE);
            } else {
                cj.a("TransformSystem", qsm.INSTANCE);
                k = null;
            }
            orm.p(k);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            cj.a("TransformSystem", ssm.INSTANCE);
            orm.p(null);
        }
        return orm.w;
    }

    public static boolean l(clb clb, PointF pointF) {
        boolean z;
        boolean z2;
        float f2 = clb.c;
        float f3 = clb.e;
        float f4 = pointF.x;
        if (f2 > f4 || f4 > f3) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float f5 = clb.d;
            float f6 = clb.f;
            float f7 = pointF.y;
            if (f5 > f7 || f7 > f6) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void e(y06 y06, uol uol) {
        okm A;
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.e(y06, uol);
        this.g.c(n9i.INSTANCE);
        this.h.c(n9i.INSTANCE);
        this.i.c(new d(this));
        this.j.c(new e(this));
        this.k.c(new f(this));
        v2b v2b = (v2b) this.q.getValue();
        if (v2b != null && (A = v2b.A()) != null) {
            A.d(this.y);
        }
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void f() {
        okm A;
        v2b v2b = (v2b) this.q.getValue();
        if (!(v2b == null || (A = v2b.A()) == null)) {
            A.b(this.y);
        }
        this.g.d();
        this.h.d();
        this.i.d();
        this.j.d();
        this.k.d();
        this.l = null;
        super.f();
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        qkm.a aVar;
        s1 E0;
        m54 m54;
        boolean z;
        yk7 yk7;
        boolean z2;
        okm A;
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("TransformSystem.transform");
        try {
            cj.e("TransformSystem", new msm(j));
            v2b v2b = (v2b) this.q.getValue();
            if (!(v2b == null || (A = v2b.A()) == null)) {
                A.c();
            }
            rt4 n = n();
            boolean z3 = true;
            if (n != null) {
                LinkedHashSet linkedHashSet = e54.b;
                ism ism = ism.INSTANCE;
                Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
                Intrinsics.checkNotNullParameter(ism, "predicate");
                Iterator it = linkedHashSet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        yk7 = null;
                        break;
                    }
                    yk7 = ism.invoke((ism) it.next());
                    if (yk7 != null) {
                        break;
                    }
                }
                if (yk7 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n.setEnabled(z2);
            }
            Iterator it2 = e54.b.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                aVar = qkm.f;
                if (!hasNext) {
                    break;
                }
                ra7 ra7 = (ra7) it2.next();
                rt4 n2 = n();
                if (n2 != null) {
                    n2.g0(ra7);
                }
                rt4 n3 = n();
                if (n3 != null) {
                    n3.j0();
                }
                qkm qkm = (qkm) pz9.c(ra7, aVar);
                if (qkm == null || !qkm.b) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    p(ra7);
                }
            }
            ra7 ra72 = this.w;
            if (ra72 != null) {
                qkm qkm2 = (qkm) pz9.c(ra72, aVar);
                if (qkm2 == null || !qkm2.b) {
                    z3 = false;
                }
                if (!z3) {
                    o("onUpdateEntities:Unselected");
                }
            }
            rt4 n4 = n();
            if (n4 != null) {
                n4.g0(null);
            }
            t1 m = m();
            if (!(m == null || (E0 = m.E0()) == null)) {
                ReentrantLock reentrantLock = m54.e;
                reentrantLock.lock();
                LinkedHashMap linkedHashMap = m54.c;
                Object obj = linkedHashMap.get(m54.l.class);
                if (obj == null) {
                    cj.a("CoboxSystemLifeEvent", TransformSystem$onUpdateEntities$lambda$4$$inlined$obtain$libcobox_release$1.INSTANCE);
                    obj = new Pools.SimplePool(32);
                    linkedHashMap.put(m54.l.class, obj);
                }
                m54 m542 = (m54) ((Pools.SimplePool) obj).acquire();
                if (m542 == null) {
                    Function0 function0 = (Function0) m54.d.get(m54.l.class);
                    if (function0 != null) {
                        m54 = (m54) function0.invoke();
                    } else {
                        m54 = null;
                    }
                    if (!(m54 instanceof m54.l)) {
                        m54 = null;
                    }
                    m542 = (m54.l) m54;
                    if (m542 == null) {
                        cj.g("CoboxSystemLifeEvent", null, TransformSystem$onUpdateEntities$lambda$4$$inlined$obtain$libcobox_release$2.INSTANCE);
                        m542 = (m54) m54.l.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                }
                Intrinsics.checkNotNull(m542);
                m542.b.a(j);
                m54.l lVar = (m54.l) m542;
                reentrantLock.unlock();
                E0.d(lVar);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    public final ra7 k(float f2, float f3) {
        String str;
        a aVar = this.u;
        aVar.getClass();
        prm prm = prm.INSTANCE;
        Intrinsics.checkNotNullParameter(prm, "onResult");
        PointF pointF = (PointF) aVar.e(f2, f3, new qrm(aVar, prm));
        msi msi = (msi) this.o.getValue();
        Object obj = null;
        if (msi != null) {
            str = msi.b0(pointF.x, pointF.y);
        } else {
            str = null;
        }
        Iterator it = this.g.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((ra7) next).getName(), str)) {
                obj = next;
                break;
            }
        }
        return (ra7) obj;
    }

    public final t1 m() {
        return (t1) this.n.getValue();
    }

    public final rt4 n() {
        return (rt4) this.r.getValue();
    }

    public final void o(String str) {
        Intrinsics.checkNotNullParameter(str, "cause");
        ra7 ra7 = this.w;
        if (ra7 != null) {
            cj.a("TransformSystem", new c(ra7, str));
        }
        p(null);
    }

    public final void p(ra7 ra7) {
        if (!Intrinsics.areEqual(ra7, this.w)) {
            ra7 ra72 = this.w;
            qkm.a aVar = qkm.f;
            if (ra72 != null) {
                cj.a("TransformSystem", new g(ra72));
                qkm qkm = (qkm) pz9.c(ra72, aVar);
                if (qkm != null) {
                    qkm.b = false;
                }
            }
            if (ra7 != null) {
                cj.a("TransformSystem", new h(ra7));
                qkm qkm2 = (qkm) pz9.c(ra7, aVar);
                if (qkm2 != null) {
                    qkm2.b = true;
                }
            }
            this.w = ra7;
        }
    }
}
