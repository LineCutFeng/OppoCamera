package com.oplus.aiunit.vision;

import android.media.ImageWriter;
import android.view.Surface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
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

/* compiled from: GxImageWriterFboRenderer.kt */
@SourceDebugExtension({"SMAP\nGxImageWriterFboRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxImageWriterFboRenderer.kt\ncom/oplus/gallery/cobox/gfx/graphics/GxImageWriterFboRenderer\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n41#2,5:164\n1#3:169\n*S KotlinDebug\n*F\n+ 1 GxImageWriterFboRenderer.kt\ncom/oplus/gallery/cobox/gfx/graphics/GxImageWriterFboRenderer\n*L\n66#1:164,5\n*E\n"})
/* loaded from: classes8.dex */
public final class bj9 implements gs7 {
    public static final /* synthetic */ KProperty<Object>[] l = {it1.a(bj9.class, TypedValues.AttributesType.S_TARGET, "getTarget()Landroid/view/Surface;", 0)};

    /* renamed from: a  reason: collision with root package name */
    public final xj9 f2391a;
    public final int b;
    public final jk9 g;
    public jj9 h;
    public final ReentrantReadWriteLock.ReadLock j;
    public final ReentrantReadWriteLock.WriteLock k;
    public final long c = 66304;
    public final int d = 3;
    public final yfb e = zfb.a(null, new Function1<Surface, Unit>(this) { // from class: com.oplus.aiunit.vision.gj9
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Surface surface) {
            invoke(surface);
            return Unit.INSTANCE;
        }

        public final void invoke(Surface surface) {
            bj9 bj9 = (bj9) this.receiver;
            ReentrantReadWriteLock.WriteLock writeLock = bj9.k;
            writeLock.lock();
            try {
                if (bj9.i.get() && surface != null) {
                    throw new IllegalStateException("GxImageWriterFboRenderer has been closed, target(" + surface + ") can't be updated again!");
                }
                Surface andSet = bj9.f.getAndSet(surface);
                if (andSet != null) {
                    Intrinsics.checkNotNull(andSet);
                    writeLock.lock();
                    jj9 jj9 = bj9.h;
                    if (jj9 != null) {
                        jj9.close();
                    }
                    bj9.h = null;
                    cj.f("GxImageWriterFboRenderer", new cj9(andSet));
                    Unit unit = Unit.INSTANCE;
                    writeLock.unlock();
                }
                if (surface != null) {
                    bj9.a(surface);
                    Unit unit2 = Unit.INSTANCE;
                }
            } finally {
                writeLock.unlock();
            }
        }
    });
    public final AtomicReference<Surface> f = new AtomicReference<>();
    public final AtomicBoolean i = new AtomicBoolean(false);

    /* compiled from: GxImageWriterFboRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] done";
        }
    }

    /* compiled from: GxImageWriterFboRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Surface $attachingTarget;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Surface surface) {
            super(0);
            this.$attachingTarget = surface;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Surface surface = this.$attachingTarget;
            return "[doAttachTarget] attachingTarget=" + surface;
        }
    }

    public bj9(xj9 xj9, int i) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        this.f2391a = xj9;
        this.b = i;
        this.g = new jk9(xj9.J4());
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        this.j = readLock;
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        this.k = writeLock;
    }

    @Override // com.oplus.aiunit.vision.gs7
    public final boolean H8(ren ren, sen sen) {
        Intrinsics.checkNotNullParameter(ren, "onDrawComplete");
        Intrinsics.checkNotNullParameter(sen, "onDraw");
        gj.a("GxImageWriterFboRenderer.render");
        try {
            ReentrantReadWriteLock.ReadLock readLock = this.j;
            readLock.lock();
            boolean c = c(ren, sen);
            readLock.unlock();
            return c;
        } finally {
            gj.c();
        }
    }

    public final void a(Surface surface) {
        ImageWriter build = new ImageWriter.Builder(surface).setHardwareBufferFormat(this.b).setMaxImages(this.d).setUsage(this.c).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        this.h = new jj9(this.f2391a.getResources(), build);
        cj.f("GxImageWriterFboRenderer", new b(surface));
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00f0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(com.oplus.aiunit.vision.ren r13, com.oplus.aiunit.vision.sen r14) {
        /*
        // Method dump skipped, instructions count: 319
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bj9.c(com.oplus.aiunit.vision.ren, com.oplus.aiunit.vision.sen):boolean");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.i.compareAndSet(false, true)) {
            this.e.setValue(this, l[0], null);
            cj.f("GxImageWriterFboRenderer", a.INSTANCE);
        }
    }
}
