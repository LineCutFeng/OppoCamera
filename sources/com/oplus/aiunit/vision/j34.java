package com.oplus.aiunit.vision;

import android.view.Display;
import android.view.SurfaceControl;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.nrh;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vw3;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systemdependencies.playback.FrameType;
import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import com.oplus.view.OplusEdrUtils;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: CoBoxPresentationManager.kt */
/* loaded from: classes8.dex */
public final class j34 extends b16 implements nph {
    public static final /* synthetic */ KProperty<Object>[] B = {it1.a(j34.class, "presentationSink", "getPresentationSink()Lcom/oplus/gallery/cobox/preview/CoBoxView;", 0), it1.a(j34.class, "focusLayoutContainer", "getFocusLayoutContainer()Lcom/oplus/gallery/cobox/components/LayoutContainer;", 0)};
    public static final boolean C;
    public final ly3 b;
    public boolean g;
    public boolean h;
    public boolean o;
    public final ReentrantLock p;
    public final Condition q;
    public Display v;
    public boolean x;
    public final String c = "presentation";
    public final Lazy d = LazyKt.lazy(new o(this));
    public final Lazy e = LazyKt.lazy(new m(this));
    public final yfb f = zfb.b(null, new Function2<CoBoxView, CoBoxView, Unit>(this) { // from class: com.oplus.aiunit.vision.j34.n
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(CoBoxView coBoxView, CoBoxView coBoxView2) {
            invoke(coBoxView, coBoxView2);
            return Unit.INSTANCE;
        }

        public final void invoke(CoBoxView coBoxView, CoBoxView coBoxView2) {
            j34.V0((j34) this.receiver, coBoxView, coBoxView2);
        }
    });
    public final yfb i = zfb.a(null, new Function1<hlb, Unit>(this) { // from class: com.oplus.aiunit.vision.j34.e
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hlb hlb) {
            invoke(hlb);
            return Unit.INSTANCE;
        }

        public final void invoke(hlb hlb) {
            Object obj;
            j34 j34 = (j34) this.receiver;
            KProperty<Object>[] kPropertyArr = j34.B;
            j34.getClass();
            if (hlb != null) {
                int i2 = d.b[hlb.b.ordinal()];
                ly3 ly3 = j34.b;
                if (i2 == 1) {
                    obj = new com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.a(ly3.getContext(), PresentationTransformStrategy.ScrollDirection.VERTICAL, ly3.a().g.g());
                } else if (i2 != 2) {
                    obj = new e28();
                } else {
                    obj = new com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.a(ly3.getContext(), PresentationTransformStrategy.ScrollDirection.HORIZONTAL, ly3.a().g.g());
                }
                Intrinsics.checkNotNullParameter(obj, "presentationTransformStrategy");
                s34 s34 = j34.j;
                s34.getClass();
                Intrinsics.checkNotNullParameter(obj, "<set-?>");
                s34.g.setValue(s34, s34.k[3], obj);
                s34.a().k(j34.l);
            }
        }
    });
    public final s34 j = new s34();
    public Function1<? super tii, Unit> k = j.INSTANCE;
    public Function0<ipm> l = i.INSTANCE;
    public Function0<Unit> m = h.INSTANCE;
    public final b n = new b(null);
    public final Lazy r = LazyKt.lazy(new f(this));
    public final Lazy s = LazyKt.lazy(new g(this));
    public final Lazy t = LazyKt.lazy(new l(this));
    public int u = 4194305;
    public final du0 w = new du0(this, 1);
    public tii y = tii.b.a();
    public tii z = tii.b.a();
    public final tii A = tii.b.a();

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(vw3.a aVar);
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class b implements a {

        /* renamed from: a  reason: collision with root package name */
        public Function0<Unit> f5730a;

        public b() {
            this(null);
        }

        @Override // com.oplus.aiunit.vision.j34.a
        public final void a(vw3.a aVar) {
            this.f5730a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && Intrinsics.areEqual(this.f5730a, ((b) obj).f5730a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            Function0<Unit> function0 = this.f5730a;
            if (function0 == null) {
                return 0;
            }
            return function0.hashCode();
        }

        public final String toString() {
            Function0<Unit> function0 = this.f5730a;
            return "EventPortImpl(onPresentationInvalidate=" + function0 + ")";
        }

        public b(Object obj) {
            this.f5730a = null;
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public final class c implements kk9, CoBoxView.e {

        /* renamed from: a  reason: collision with root package name */
        public final TaskManager f5731a;

        public c(TaskManager taskManager) {
            this.f5731a = taskManager;
        }

        @Override // com.oplus.aiunit.vision.kk9
        public final <R> rd8<R> a(Function0<? extends R> function0) {
            Intrinsics.checkNotNullParameter(function0, "onRun");
            TaskManager taskManager = this.f5731a;
            if (taskManager != null) {
                return taskManager.G0(TaskManager.Pipe.Output, true, function0);
            }
            return null;
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5732a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[FrameType.values().length];
            try {
                iArr[FrameType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FrameType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5732a = iArr;
            int[] iArr2 = new int[LayoutManager.LayoutClassification.values().length];
            try {
                iArr2[LayoutManager.LayoutClassification.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LayoutManager.LayoutClassification.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<c> {
        final /* synthetic */ j34 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(j34 j34) {
            super(0);
            this.this$0 = j34;
        }

        @Override // kotlin.jvm.functions.Function0
        public final c invoke() {
            return new c((TaskManager) this.this$0.d.getValue());
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<com.oplus.gallery.cobox.technologies.i> {
        final /* synthetic */ j34 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(j34 j34) {
            super(0);
            this.this$0 = j34;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.cobox.technologies.i invoke() {
            return new com.oplus.gallery.cobox.technologies.i(this.this$0.F());
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0 {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return null;
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function1<tii, Unit> {
        public static final j INSTANCE = new j();

        public j() {
            super(1);
        }

        public final void invoke(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ j34 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(j34 j34) {
            super(0);
            this.this$0 = j34;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            j34 j34 = this.this$0;
            j34.getClass();
            j34.f.setValue(j34, j34.B[0], null);
            ((ak9) this.this$0.t.getValue()).close();
            ((com.oplus.gallery.cobox.technologies.i) this.this$0.s.getValue()).close();
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<ak9> {
        final /* synthetic */ j34 this$0;

        /* compiled from: CoBoxPresentationManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, j34.class, "redrawPreviewIfNeeded", "redrawPreviewIfNeeded()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                j34 j34 = (j34) this.receiver;
                ReentrantLock reentrantLock = j34.p;
                reentrantLock.lock();
                try {
                    if (!j34.o) {
                        if (j34.W0().a(new m34(j34)) != null) {
                            j34.q.await();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    reentrantLock.unlock();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(j34 j34) {
            super(0);
            this.this$0 = j34;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ak9 invoke() {
            ak9 ak9 = new ak9(this.this$0.F(), this.this$0.W0());
            ak9.e = new a(this.this$0);
            return ak9;
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<xj9> {
        final /* synthetic */ j34 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(j34 j34) {
            super(0);
            this.this$0 = j34;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xj9 invoke() {
            return ((TaskManager) this.this$0.d.getValue()).p();
        }
    }

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<TaskManager> {
        final /* synthetic */ j34 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(j34 j34) {
            super(0);
            this.this$0 = j34;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TaskManager invoke() {
            wol wol = this.this$0.b.b().c.get("tasks");
            Intrinsics.checkNotNull(wol, "null cannot be cast to non-null type com.oplus.gallery.cobox.systemdependencies.task.TaskManager");
            return (TaskManager) wol;
        }
    }

    static {
        int i2;
        boolean z = false;
        int i3 = fbn.f4071a;
        if (!(i3 == -1 || (i2 = fbn.b) == -1 || ((i3 != 27 || i2 < 18) && i3 <= 27))) {
            z = true;
        }
        C = z;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j34(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "coBoxContext");
        this.b = ly3;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.p = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(newCondition, "newCondition(...)");
        this.q = newCondition;
        LinkedList linkedList = tii.d;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0090, code lost:
        if (r5 != false) goto L_0x0094;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void V0(com.oplus.aiunit.vision.j34 r4, com.oplus.gallery.cobox.preview.CoBoxView r5, com.oplus.gallery.cobox.preview.CoBoxView r6) {
        /*
            r0 = 0
            if (r5 != 0) goto L_0x0004
            goto L_0x000a
        L_0x0004:
            r4.getClass()
            r5.setGxRunner$libcobox_release(r0)
        L_0x000a:
            android.view.Display r5 = r4.v
            boolean r1 = com.oplus.aiunit.vision.il4.e()
            com.oplus.aiunit.vision.du0 r2 = r4.w
            if (r1 == 0) goto L_0x001b
            if (r5 == 0) goto L_0x001b
            r5.unregisterHdrSdrRatioChangedListener(r2)
            r4.v = r0
        L_0x001b:
            if (r6 != 0) goto L_0x001e
            goto L_0x0025
        L_0x001e:
            com.oplus.aiunit.vision.j34$c r5 = r4.W0()
            r6.setGxRunner$libcobox_release(r5)
        L_0x0025:
            if (r6 == 0) goto L_0x002b
            android.view.Display r0 = r6.getDisplay()
        L_0x002b:
            boolean r5 = com.oplus.aiunit.vision.il4.e()
            r1 = 1
            r3 = 0
            if (r5 == 0) goto L_0x004a
            if (r0 == 0) goto L_0x003d
            boolean r5 = r0.isHdrSdrRatioAvailable()
            if (r5 != r1) goto L_0x003d
            r5 = r1
            goto L_0x003e
        L_0x003d:
            r5 = r3
        L_0x003e:
            if (r5 == 0) goto L_0x004a
            com.oplus.aiunit.vision.i34 r5 = new com.oplus.aiunit.vision.i34
            r5.<init>(r3)
            r0.registerHdrSdrRatioChangedListener(r5, r2)
            r4.v = r0
        L_0x004a:
            if (r6 == 0) goto L_0x0053
            boolean r5 = r4.x
            com.oplus.aiunit.vision.tii r0 = r4.y
            r6.c(r5, r0)
        L_0x0053:
            if (r6 == 0) goto L_0x005c
            boolean r5 = r4.x
            com.oplus.aiunit.vision.tii r0 = r4.z
            r6.b(r5, r0)
        L_0x005c:
            if (r6 == 0) goto L_0x0063
            com.oplus.aiunit.vision.tii r5 = r4.A
            r6.a(r5)
        L_0x0063:
            if (r6 != 0) goto L_0x0066
            goto L_0x006e
        L_0x0066:
            com.oplus.aiunit.vision.l34 r5 = new com.oplus.aiunit.vision.l34
            r5.<init>(r4)
            r6.setOnPreviewAreaChanged(r5)
        L_0x006e:
            kotlin.Lazy r5 = r4.t
            java.lang.Object r5 = r5.getValue()
            com.oplus.aiunit.vision.ak9 r5 = (com.oplus.aiunit.vision.ak9) r5
            r5.k(r6)
            boolean r5 = com.oplus.aiunit.vision.il4.e()
            if (r5 == 0) goto L_0x0093
            if (r6 == 0) goto L_0x008f
            android.view.Display r5 = r6.getDisplay()
            if (r5 == 0) goto L_0x008f
            boolean r5 = r5.isHdrSdrRatioAvailable()
            if (r5 != r1) goto L_0x008f
            r5 = r1
            goto L_0x0090
        L_0x008f:
            r5 = r3
        L_0x0090:
            if (r5 == 0) goto L_0x0093
            goto L_0x0094
        L_0x0093:
            r1 = r3
        L_0x0094:
            r4.g = r1
            boolean r5 = com.oplus.aiunit.vision.j34.C
            r4.h = r5
            r5 = 4194305(0x400001, float:5.877473E-39)
            r4.u = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j34.V0(com.oplus.aiunit.vision.j34, com.oplus.gallery.cobox.preview.CoBoxView, com.oplus.gallery.cobox.preview.CoBoxView):void");
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void B0(hlb hlb) {
        this.i.setValue(this, B[1], hlb);
    }

    @Override // com.oplus.aiunit.vision.nph
    public final xj9 F() {
        return (xj9) this.e.getValue();
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void F0(zri zri, urh urh) {
        Intrinsics.checkNotNullParameter(zri, "contentTarget");
        Intrinsics.checkNotNullParameter(urh, "renderingScope");
        ak9 ak9 = (ak9) this.t.getValue();
        q34 q34 = new q34(this, zri);
        r34 r34 = new r34(this, zri, urh);
        ak9.getClass();
        Intrinsics.checkNotNullParameter(q34, "onDrawComplete");
        Intrinsics.checkNotNullParameter(r34, "onDraw");
        gj.a("GxSurfaceCtrlFboRenderer.render");
        try {
            ReentrantReadWriteLock.ReadLock readLock = ak9.l;
            readLock.lock();
            ak9.c(q34, r34);
            readLock.unlock();
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.nph
    public final tii O() {
        tii previewArea;
        CoBoxView X0 = X0();
        if (X0 != null && (previewArea = X0.getPreviewArea()) != null) {
            return previewArea;
        }
        LinkedList linkedList = tii.d;
        return tii.b.a();
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void P0(boolean z, tii tii) {
        Intrinsics.checkNotNullParameter(tii, "selectedAssetAreaRect");
        CoBoxView X0 = X0();
        if (X0 != null) {
            X0.c(z, tii);
        }
        this.x = z;
        this.y = tii;
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void U(nrh.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.m = dVar;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.b16
    public final void U0() {
        ReentrantLock reentrantLock = this.p;
        reentrantLock.lock();
        try {
            this.o = true;
            this.q.signalAll();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            W0().a(new k(this));
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final c W0() {
        return (c) this.r.getValue();
    }

    public final CoBoxView X0() {
        return (CoBoxView) this.f.getValue(this, B[0]);
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void Y(boolean z, tii tii) {
        Intrinsics.checkNotNullParameter(tii, "hoveredAssetAreaRect");
        CoBoxView X0 = X0();
        if (X0 != null) {
            X0.b(z, tii);
        }
        this.z = tii;
    }

    public final void Y0(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction, int i2) {
        if (C && this.u != i2) {
            SurfaceControl a2 = lkl.a(surfaceControlCompat);
            SurfaceControl.Transaction b2 = lkl.b(transaction);
            OplusEdrUtils.setEdrFlags(a2, b2, i2);
            b2.apply();
            this.u = i2;
        }
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void Z(nrh.e eVar) {
        this.k = eVar;
    }

    @Override // com.oplus.aiunit.vision.nph
    public final boolean a() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.nph
    public final s34 b() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.nph
    public final boolean g() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void i0(boolean z) {
        CoBoxView X0 = X0();
        if (X0 != null) {
            X0.setNeedPreviewAreaChangeAnimation(!z);
        }
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void w() {
        this.m.invoke();
    }

    @Override // com.oplus.aiunit.vision.nph
    public final void y0(nrh.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.l = fVar;
    }
}
