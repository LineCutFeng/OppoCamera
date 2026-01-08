package com.oplus.aiunit.vision;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.ak9;
import com.oplus.aiunit.vision.j34;
import com.oplus.aiunit.vision.kj9;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* compiled from: GxSurfaceCtrlFboRenderer.kt */
@SourceDebugExtension({"SMAP\nGxSurfaceCtrlFboRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxSurfaceCtrlFboRenderer.kt\ncom/oplus/gallery/cobox/gfx/graphics/GxSurfaceCtrlFboRenderer\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n41#2,5:253\n1#3:258\n*S KotlinDebug\n*F\n+ 1 GxSurfaceCtrlFboRenderer.kt\ncom/oplus/gallery/cobox/gfx/graphics/GxSurfaceCtrlFboRenderer\n*L\n80#1:253,5\n*E\n"})
/* loaded from: classes8.dex */
public final class ak9 implements AutoCloseable {
    public static final /* synthetic */ KProperty<Object>[] o = {it1.a(ak9.class, TypedValues.AttributesType.S_TARGET, "getTarget()Landroid/view/SurfaceView;", 0)};

    /* renamed from: a  reason: collision with root package name */
    public final xj9 f1962a;
    public final kk9 c;
    public Function0<Unit> e;
    public a g;
    public final jk9 h;
    public zi9 i;
    public SurfaceControlCompat j;
    public final ReentrantReadWriteLock.ReadLock l;
    public final ReentrantReadWriteLock.WriteLock m;
    public final int b = 43;
    public final yfb d = zfb.a(null, new Function1<SurfaceView, Unit>(this) { // from class: com.oplus.aiunit.vision.ik9
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SurfaceView surfaceView) {
            invoke(surfaceView);
            return Unit.INSTANCE;
        }

        public final void invoke(SurfaceView surfaceView) {
            ak9 ak9 = (ak9) this.receiver;
            ReentrantReadWriteLock.WriteLock writeLock = ak9.m;
            writeLock.lock();
            try {
                if (ak9.k.get() && surfaceView != null) {
                    throw new IllegalStateException("GxSurfaceCtrlFboRenderer has been closed, target(" + surfaceView + ") can't be updated again!");
                }
                SurfaceView andSet = ak9.f.getAndSet(surfaceView);
                if (andSet != null) {
                    Intrinsics.checkNotNull(andSet);
                    ak9.a();
                    ak9.a aVar = ak9.g;
                    if (aVar != null) {
                        SurfaceHolder holder = andSet.getHolder();
                        Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
                        holder.removeCallback(aVar);
                    }
                    ak9.g = null;
                    cj.f("GxSurfaceCtrlFboRenderer", new dk9(andSet));
                }
                if (surfaceView != null) {
                    ak9.a aVar2 = new ak9.a(ak9, surfaceView);
                    ak9.g = aVar2;
                    SurfaceHolder holder2 = surfaceView.getHolder();
                    Intrinsics.checkNotNullExpressionValue(holder2, "getHolder(...)");
                    holder2.addCallback(aVar2);
                    cj.f("GxSurfaceCtrlFboRenderer", new ck9(surfaceView));
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
                writeLock.unlock();
            }
        }
    });
    public final AtomicReference<SurfaceView> f = new AtomicReference<>();
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final sed n = new sed();

    /* compiled from: GxSurfaceCtrlFboRenderer.kt */
    /* loaded from: classes8.dex */
    public final class a implements SurfaceHolder.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final SurfaceView f1963a;
        public final /* synthetic */ ak9 b;

        public a(ak9 ak9, SurfaceView surfaceView) {
            Intrinsics.checkNotNullParameter(surfaceView, TypedValues.AttributesType.S_TARGET);
            this.b = ak9;
            this.f1963a = surfaceView;
        }

        /* JADX INFO: finally extract failed */
        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            boolean z;
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            ak9 ak9 = this.b;
            sed sed = ak9.n;
            if (sed.d != i2 || sed.e != i3) {
                ak9.a();
                SurfaceView surfaceView = this.f1963a;
                ReentrantReadWriteLock.WriteLock writeLock = ak9.m;
                writeLock.lock();
                try {
                    Integer valueOf = Integer.valueOf(ak9.b);
                    if (valueOf.intValue() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        i = valueOf.intValue();
                    }
                    ak9.i = new zi9(ak9.f1962a.getResources(), i2, i3, i, ak9.c);
                    ak9.j = new SurfaceControlCompat.Builder().setName("GLFrameBufferRendererTarget").setParent(surfaceView).build();
                    cj.f("GxSurfaceCtrlFboRenderer", new bk9(i, i2, i3, ak9));
                    Unit unit = Unit.INSTANCE;
                    writeLock.unlock();
                    sed sed2 = ak9.n;
                    sed2.d = i2;
                    sed2.e = i3;
                    Function0<Unit> function0 = ak9.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } catch (Throwable th) {
                    writeLock.unlock();
                    throw th;
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            ak9 ak9 = this.b;
            ak9.a();
            sed sed = ak9.n;
            sed.d = 0;
            sed.e = 0;
            ak9.getClass();
        }
    }

    /* compiled from: GxSurfaceCtrlFboRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] done";
        }
    }

    /* compiled from: GxSurfaceCtrlFboRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[destroySurfaceCtrl] clear";
        }
    }

    public ak9(xj9 xj9, j34.c cVar) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(cVar, "gxTaskExecutor");
        this.f1962a = xj9;
        this.c = cVar;
        this.h = new jk9(xj9.J4());
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        this.l = readLock;
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        this.m = writeLock;
    }

    public final void a() {
        ReentrantReadWriteLock.WriteLock writeLock = this.m;
        writeLock.lock();
        try {
            zi9 zi9 = this.i;
            if (zi9 != null) {
                zi9.close();
            }
            this.i = null;
            SurfaceControlCompat surfaceControlCompat = this.j;
            if (surfaceControlCompat != null) {
                if (!surfaceControlCompat.isValid()) {
                    surfaceControlCompat = null;
                }
                if (surfaceControlCompat != null) {
                    new SurfaceControlCompat.Transaction().reparent(surfaceControlCompat, (SurfaceControlCompat) null).commit();
                    surfaceControlCompat.release();
                }
            }
            this.j = null;
            cj.f("GxSurfaceCtrlFboRenderer", c.INSTANCE);
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    public final boolean c(q34 q34, r34 r34) {
        if (!this.k.get()) {
            xj9 xj9 = this.f1962a;
            kh9 J4 = xj9.J4();
            if (J4.f() || J4.b()) {
                SurfaceControlCompat surfaceControlCompat = this.j;
                SyncFenceCompat syncFenceCompat = null;
                if (surfaceControlCompat == null) {
                    cj.g("GxSurfaceCtrlFboRenderer", null, hk9.INSTANCE);
                    return false;
                }
                zi9 zi9 = this.i;
                if (zi9 == null) {
                    cj.g("GxSurfaceCtrlFboRenderer", null, gk9.INSTANCE);
                    return false;
                }
                oi9 c2 = zi9.c();
                if (c2 == null) {
                    cj.d("GxSurfaceCtrlFboRenderer", null, fk9.INSTANCE, 2);
                    return false;
                } else if (c2.a()) {
                    LinkedList linkedList = kj9.d;
                    kj9 a2 = kj9.a.a();
                    r34.invoke((r34) xj9, (xj9) c2, (oi9) a2);
                    if (this.h.f5930a) {
                        syncFenceCompat = SyncFenceCompat.Companion.createNativeSyncFence();
                    }
                    a2.b = syncFenceCompat;
                    SurfaceControlCompat.Transaction buffer = new SurfaceControlCompat.Transaction().setVisibility(surfaceControlCompat, true).setBuffer(surfaceControlCompat, c2.c.f8068a, a2.b, new ek9(a2, zi9, c2));
                    q34.invoke((q34) this.f1962a, (xj9) c2, (oi9) a2, (kj9) buffer, (SurfaceControlCompat.Transaction) surfaceControlCompat);
                    buffer.commit();
                    return true;
                } else {
                    zi9.j3(c2, null);
                    throw new IllegalStateException(c2 + " can't makeCurrent, is invalid?!");
                }
            } else {
                Thread currentThread = Thread.currentThread();
                throw new IllegalStateException(currentThread + " can't bind to " + J4 + " in GxSurfaceCtrlFboRenderer!");
            }
        } else {
            throw new IllegalStateException("GxSurfaceCtrlFboRenderer has been closed, render can't call again!");
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.k.compareAndSet(false, true)) {
            k(null);
            cj.f("GxSurfaceCtrlFboRenderer", b.INSTANCE);
        }
    }

    public final void k(SurfaceView surfaceView) {
        this.d.setValue(this, o[0], surfaceView);
    }
}
