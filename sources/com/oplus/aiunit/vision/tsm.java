package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.orm;
import com.oplus.aiunit.vision.pv5;
import com.oplus.aiunit.vision.tii;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformSystem.kt */
@SourceDebugExtension({"SMAP\nTransformSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformSystem.kt\ncom/oplus/gallery/cobox/systems/transform/TransformSystem$touchCallback$1\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 GestureCtrlExt.kt\ncom/oplus/gallery/cobox/systems/transform/GestureCtrlExtKt\n*L\n1#1,708:1\n41#2,5:709\n41#2,5:714\n41#2,5:719\n41#2,5:724\n41#2,3:729\n45#2:736\n41#2,5:737\n41#2,3:742\n45#2:749\n41#2,5:750\n41#2,3:755\n45#2:762\n41#2,5:763\n41#2,5:768\n41#2,5:773\n41#2,5:778\n62#3,4:732\n26#3,4:745\n53#3,4:758\n*S KotlinDebug\n*F\n+ 1 TransformSystem.kt\ncom/oplus/gallery/cobox/systems/transform/TransformSystem$touchCallback$1\n*L\n187#1:709,5\n200#1:714,5\n217#1:719,5\n247#1:724,5\n254#1:729,3\n254#1:736\n266#1:737,5\n273#1:742,3\n273#1:749\n303#1:750,5\n317#1:755,3\n317#1:762\n339#1:763,5\n353#1:768,5\n388#1:773,5\n399#1:778,5\n258#1:732,4\n280#1:745,4\n323#1:758,4\n*E\n"})
/* loaded from: classes8.dex */
public final class tsm extends okm.b {

    /* renamed from: a  reason: collision with root package name */
    public float f10495a;
    public float b = 1.0f;
    public boolean c;
    public boolean d;
    public final /* synthetic */ orm e;

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MotionEvent motionEvent) {
            super(0);
            this.$event = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float x = this.$event.getX();
            float y = this.$event.getY();
            return "[onDoubleTap] point: (" + x + ", " + y + ")";
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $entity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ra7 ra7) {
            super(0);
            this.$entity = ra7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return if3.a("[onDoubleTap] Entity('", this.$entity.getName(), "') perform snapback");
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MotionEvent motionEvent) {
            super(0);
            this.$event = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float x = this.$event.getX();
            float y = this.$event.getY();
            return "[onDown] point: (" + x + ", " + y + ")";
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MotionEvent motionEvent) {
            super(0);
            this.$event = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float x = this.$event.getX();
            float y = this.$event.getY();
            return "[onLongPress] point: (" + x + ", " + y + ")";
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MotionEvent motionEvent) {
            super(0);
            this.$event = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float x = this.$event.getX();
            float y = this.$event.getY();
            return "[onMove] point: (" + x + ", " + y + ")";
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ra7 $clickedEntity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ra7 ra7) {
            super(0);
            this.$clickedEntity = ra7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return if3.a("[onSingleTapUp] Entity('", this.$clickedEntity.getName(), "') has been selected");
        }
    }

    /* compiled from: TransformSystem.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(MotionEvent motionEvent) {
            super(0);
            this.$event = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float x = this.$event.getX();
            float y = this.$event.getY();
            return "[onUp] point: (" + x + ", " + y + ")";
        }
    }

    public tsm(orm orm) {
        this.e = orm;
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void a(MotionEvent motionEvent) {
        Unit unit;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        orm orm = this.e;
        gj.a("TransformSystem.transform.onUp");
        try {
            cj.e("TransformSystem", new g(motionEvent));
            ra7 ra7 = orm.v;
            if (ra7 != null) {
                qkm qkm = (qkm) pz9.c(ra7, qkm.f);
            }
            if (!Intrinsics.areEqual((Object) null, orm.v)) {
                orm.v = null;
                rt4 n = orm.n();
                if (n != null) {
                    n.g0(orm.v);
                }
            }
            this.c = false;
            this.d = false;
            ra7 ra72 = orm.x;
            if (ra72 != null) {
                String str = ((gv5) pz9.b(ra72, gv5.d)).b;
                ra7 i = orm.i(orm, motionEvent.getX(), motionEvent.getY());
                ey3 ey3 = orm.s;
                if (i != null) {
                    if (Intrinsics.areEqual(i.getName(), str)) {
                        ey3.getClass();
                        Intrinsics.checkNotNullParameter(ra72, "draggingEntity");
                        ey3.a(new zx3(ra72));
                    } else {
                        ey3.getClass();
                        Intrinsics.checkNotNullParameter(ra72, "draggingEntity");
                        Intrinsics.checkNotNullParameter(i, "dropEntity");
                        ey3.a(new by3(ra72, i));
                    }
                    j(i);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    ey3.getClass();
                    Intrinsics.checkNotNullParameter(ra72, "draggingEntity");
                    ey3.a(new zx3(ra72));
                    j(ra72);
                }
                orm.x = null;
            }
            dsh dsh = (dsh) orm.t.getValue();
            if (dsh != null && dsh.a().h()) {
                dsh.a().e();
            }
            orm.g();
            Unit unit2 = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void b(MotionEvent motionEvent) {
        PresentationTransformStrategy a2;
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        gj.a("TransformSystem.transform.onMove");
        try {
            cj.e("TransformSystem", new e(motionEvent));
            boolean z2 = this.c;
            boolean z3 = false;
            orm orm = this.e;
            if (z2) {
                orm.getClass();
                if (motionEvent.getPointerCount() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z3 = true;
                }
            }
            this.c = z3;
            ra7 ra7 = orm.x;
            if (ra7 != null) {
                ey3 ey3 = orm.s;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ey3.getClass();
                Intrinsics.checkNotNullParameter(ra7, "draggingEntity");
                ey3.a(new ay3(ra7, x, y));
                dsh dsh = (dsh) orm.t.getValue();
                if (!(dsh == null || (a2 = dsh.a()) == null || !a2.h())) {
                    PointF d2 = orm.u.d(motionEvent.getX(), motionEvent.getY());
                    a2.l(motionEvent, d2.x, d2.y);
                }
                orm.g();
            }
            orm.g();
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void c(float f2, float f3, float f4, ldj ldj, float f5, float f6, float f7) {
        Intrinsics.checkNotNullParameter(ldj, "detector");
        gj.a("TransformSystem.transform.onScaleAndRotateEnd");
        try {
            cj.e("TransformSystem", new ysm(f4, f2, f3, ldj, f7, f5, f6));
            this.f10495a = 0.0f;
            this.b = 1.0f;
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0042 A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:3:0x0013, B:5:0x002f, B:7:0x0039, B:12:0x0042, B:15:0x0053, B:16:0x0056, B:18:0x005c, B:19:0x0067, B:21:0x006d, B:22:0x0078, B:24:0x007e, B:25:0x0081), top: B:31:0x0013 }] */
    @Override // com.oplus.aiunit.vision.okm.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(float r15, float r16, float r17, com.oplus.aiunit.vision.ldj r18, float r19, float r20, float r21) {
        /*
            r14 = this;
            r0 = r14
            r9 = r17
            r10 = r21
            java.lang.String r1 = "detector"
            r5 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            com.oplus.aiunit.vision.orm r11 = r0.e
            java.lang.String r1 = "TransformSystem.transform.onScaleAndRotate"
            com.oplus.aiunit.vision.gj.a(r1)
            java.lang.String r12 = "TransformSystem"
            com.oplus.aiunit.vision.wsm r13 = new com.oplus.aiunit.vision.wsm     // Catch: all -> 0x008b
            r1 = r13
            r2 = r17
            r3 = r15
            r4 = r16
            r5 = r18
            r6 = r21
            r7 = r19
            r8 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch: all -> 0x008b
            com.oplus.aiunit.vision.cj.e(r12, r13)     // Catch: all -> 0x008b
            com.oplus.aiunit.vision.ra7 r1 = r11.v     // Catch: all -> 0x008b
            if (r1 == 0) goto L_0x0081
            com.oplus.aiunit.vision.qkm$a r2 = com.oplus.aiunit.vision.qkm.f     // Catch: all -> 0x008b
            com.oplus.aiunit.vision.nn4 r2 = com.oplus.aiunit.vision.pz9.c(r1, r2)     // Catch: all -> 0x008b
            com.oplus.aiunit.vision.qkm r2 = (com.oplus.aiunit.vision.qkm) r2     // Catch: all -> 0x008b
            if (r2 == 0) goto L_0x003f
            boolean r2 = r2.d     // Catch: all -> 0x008b
            r3 = 1
            if (r2 != r3) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r3 = 0
        L_0x0040:
            if (r3 == 0) goto L_0x0081
            com.oplus.aiunit.vision.orm$a r2 = r11.u     // Catch: all -> 0x008b
            r3 = r19
            r4 = r20
            android.graphics.PointF r2 = r2.d(r3, r4)     // Catch: all -> 0x008b
            com.oplus.aiunit.vision.rt4 r3 = r11.n()     // Catch: all -> 0x008b
            if (r3 != 0) goto L_0x0053
            goto L_0x0056
        L_0x0053:
            r3.g0(r1)     // Catch: all -> 0x008b
        L_0x0056:
            com.oplus.aiunit.vision.rt4 r1 = r11.n()     // Catch: all -> 0x008b
            if (r1 == 0) goto L_0x0067
            float r3 = r0.f10495a     // Catch: all -> 0x008b
            float r3 = r10 - r3
            float r4 = r2.x     // Catch: all -> 0x008b
            float r5 = r2.y     // Catch: all -> 0x008b
            r1.P(r3, r4, r5)     // Catch: all -> 0x008b
        L_0x0067:
            com.oplus.aiunit.vision.rt4 r1 = r11.n()     // Catch: all -> 0x008b
            if (r1 == 0) goto L_0x0078
            float r3 = r0.b     // Catch: all -> 0x008b
            float r3 = r9 / r3
            float r4 = r2.x     // Catch: all -> 0x008b
            float r2 = r2.y     // Catch: all -> 0x008b
            r1.G(r3, r4, r2)     // Catch: all -> 0x008b
        L_0x0078:
            com.oplus.aiunit.vision.rt4 r1 = r11.n()     // Catch: all -> 0x008b
            if (r1 == 0) goto L_0x0081
            r1.n0()     // Catch: all -> 0x008b
        L_0x0081:
            r0.f10495a = r10     // Catch: all -> 0x008b
            r0.b = r9     // Catch: all -> 0x008b
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008b
            com.oplus.aiunit.vision.gj.c()
            return
        L_0x008b:
            r0 = move-exception
            com.oplus.aiunit.vision.gj.c()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tsm.d(float, float, float, com.oplus.aiunit.vision.ldj, float, float, float):void");
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void e(float f2, float f3, float f4, ldj ldj, float f5, float f6, float f7) {
        Intrinsics.checkNotNullParameter(ldj, "detector");
        gj.a("TransformSystem.transform.onScaleAndRotateBegin");
        try {
            cj.e("TransformSystem", new xsm(f4, f2, f3, ldj, f7, f5, f6));
            this.f10495a = f7;
            this.b = f4;
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void f(MotionEvent motionEvent, float f2, float f3) {
        PresentationTransformStrategy a2;
        g38 g38;
        Intrinsics.checkNotNullParameter(motionEvent, "eventEnd");
        orm orm = this.e;
        gj.a("TransformSystem.transform.onFling");
        try {
            cj.e("TransformSystem", new usm(f2, f3));
            dsh dsh = (dsh) orm.t.getValue();
            if (!(dsh == null || (a2 = dsh.a()) == null)) {
                orm.a aVar = orm.u;
                vsm vsm = new vsm(a2);
                aVar.getClass();
                Intrinsics.checkNotNullParameter(vsm, "onResult");
                ipm invoke = aVar.f8188a.invoke();
                if (invoke != null) {
                    g38 = invoke.e;
                } else {
                    g38 = null;
                }
                orm.a.a(g38, f2, f3, vsm);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void g() {
        this.e.g();
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void h(MotionEvent motionEvent, float f2, float f3) {
        PresentationTransformStrategy a2;
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, "eventEnd");
        gj.a("TransformSystem.transform.onScroll");
        try {
            boolean z2 = this.c;
            boolean z3 = true;
            orm orm = this.e;
            if (!z2) {
                orm.getClass();
                if (motionEvent.getPointerCount() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    cj.a("TransformSystem", new zsm(f2, f3));
                    Unit unit = Unit.INSTANCE;
                }
            }
            cj.e("TransformSystem", new atm(f2, f3));
            ra7 ra7 = orm.v;
            orm.a aVar = orm.u;
            if (ra7 != null) {
                qkm qkm = (qkm) pz9.c(ra7, qkm.f);
                if (qkm == null || !qkm.d) {
                    z3 = false;
                }
                if (z3) {
                    i(ra7, motionEvent, false);
                    rt4 n = orm.n();
                    if (n != null) {
                        n.g0(ra7);
                    }
                    aVar.b(f2, f3, new btm(orm));
                    rt4 n2 = orm.n();
                    if (n2 != null) {
                        n2.n0();
                    }
                    orm.g();
                }
            }
            orm.o("onScroll");
            dsh dsh = (dsh) orm.t.getValue();
            if (!(dsh == null || (a2 = dsh.a()) == null)) {
                aVar.b(f2, f3, new ctm(a2));
            }
            orm.g();
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    public final void i(ra7 ra7, MotionEvent motionEvent, boolean z) {
        String str;
        dsh dsh;
        PresentationTransformStrategy a2;
        orm orm = this.e;
        if (orm.x == null && this.c && this.d) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            ey3 ey3 = orm.s;
            ey3.getClass();
            Intrinsics.checkNotNullParameter(ra7, "srcEntity");
            if (((Boolean) ey3.a(new cy3(ra7, x, y, z))).booleanValue()) {
                orm.x = ey3.l;
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                Intrinsics.checkNotNullParameter(ra7, "srcEntity");
                ey3.a(new dy3(ra7, x2, y2));
                rt4 n = orm.n();
                if (n != null) {
                    n.A0();
                }
                rt4 n2 = orm.n();
                if (n2 != null) {
                    n2.n0();
                }
                if (!(!Intrinsics.areEqual(ey3.m, pv5.a.o) || (dsh = (dsh) orm.t.getValue()) == null || (a2 = dsh.a()) == null)) {
                    float f2 = orm.u.d(motionEvent.getX(), motionEvent.getY()).x;
                    a2.d(motionEvent);
                }
                gj.a("TransformSystem.transform.onDraggingStart");
                try {
                    t1 m = orm.m();
                    if (m != null) {
                        LinkedList linkedList = tii.d;
                        tii b2 = tii.b.b();
                        clb clb = (clb) pz9.c(ra7, clb.t);
                        if (clb != null) {
                            b2.q3(clb.c, clb.d, clb.e, clb.f);
                        } else {
                            b2.F2();
                            Unit unit = Unit.INSTANCE;
                        }
                        m.E0().f(ra7.getName(), b2);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(b2, null);
                    }
                    Unit unit3 = Unit.INSTANCE;
                    if (z) {
                        str = "longPressed";
                    } else {
                        str = "move";
                    }
                    orm.o("checkDraggingStartEventCondition".concat(str));
                    orm.g();
                } finally {
                    gj.c();
                }
            }
        }
    }

    public final void j(ra7 ra7) {
        orm orm = this.e;
        gj.a("TransformSystem.transform.onDraggingEnd");
        try {
            t1 m = orm.m();
            if (m != null) {
                LinkedList linkedList = tii.d;
                tii b2 = tii.b.b();
                clb clb = (clb) pz9.c(ra7, clb.t);
                if (clb != null) {
                    b2.q3(clb.c, clb.d, clb.e, clb.f);
                } else {
                    b2.F2();
                    Unit unit = Unit.INSTANCE;
                }
                m.E0().r(ra7.getName(), b2);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(b2, null);
            }
            Unit unit3 = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        orm orm = this.e;
        gj.a("TransformSystem.transform.onDoubleUp");
        try {
            cj.e("TransformSystem", new a(motionEvent));
            boolean z = false;
            ra7 j = orm.j(orm, motionEvent.getX(), motionEvent.getY(), false);
            if (j != null) {
                cj.e("TransformSystem", new b(j));
                qkm qkm = (qkm) pz9.c(j, qkm.f);
                if (qkm != null && qkm.d) {
                    z = true;
                }
                if (z) {
                    rt4 n = orm.n();
                    if (n != null) {
                        n.g0(j);
                    }
                    rt4 n2 = orm.n();
                    if (n2 != null) {
                        n2.A0();
                    }
                }
            }
            orm.g();
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void onDown(MotionEvent motionEvent) {
        clb clb;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        orm orm = this.e;
        gj.a("TransformSystem.transform.onDown");
        try {
            cj.e("TransformSystem", new c(motionEvent));
            orm.getClass();
            boolean z = true;
            if (motionEvent.getPointerCount() != 1) {
                z = false;
            }
            this.c = z;
            ra7 k = orm.k(motionEvent.getX(), motionEvent.getY());
            if (!Intrinsics.areEqual(k, orm.v)) {
                orm.v = k;
                rt4 n = orm.n();
                if (n != null) {
                    n.g0(orm.v);
                }
            }
            ra7 ra7 = orm.v;
            if (ra7 != null) {
                qkm qkm = (qkm) pz9.c(ra7, qkm.f);
            }
            ra7 ra72 = orm.v;
            if (!(ra72 == null || (clb = (clb) pz9.c(ra72, clb.t)) == null)) {
                this.d = orm.l(clb, orm.u.d(motionEvent.getX(), motionEvent.getY()));
            }
            orm.g();
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void onLongPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        orm orm = this.e;
        gj.a("TransformSystem.transform.onLongPress");
        try {
            cj.e("TransformSystem", new d(motionEvent));
            ra7 k = orm.k(motionEvent.getX(), motionEvent.getY());
            if (k != null) {
                i(k, motionEvent, true);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.okm.a
    public final void onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        orm orm = this.e;
        gj.a("TransformSystem.transform.onSingleTapUp");
        try {
            ra7 j = orm.j(orm, motionEvent.getX(), motionEvent.getY(), true);
            if (j != null) {
                cj.e("TransformSystem", new f(j));
            }
            orm.g();
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }
}
