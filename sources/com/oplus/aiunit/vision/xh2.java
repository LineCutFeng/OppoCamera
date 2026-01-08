package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ByteBufferPool.kt */
@SourceDebugExtension({"SMAP\nByteBufferPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteBufferPool.kt\ncom/oplus/gallery/framework/editingability/pipeline/pool/ByteBufferPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
/* loaded from: classes9.dex */
public final class xh2 {
    public static final long e = (long) (((float) 115343360) * fsc.f4264a);
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f12118a;
    public final ArrayList b = new ArrayList();
    public final ReentrantLock c = new ReentrantLock();
    public final a d;

    /* compiled from: ByteBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class a implements ComponentCallbacks2 {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<xh2> f12119a;

        public a(WeakReference<xh2> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "pool");
            this.f12119a = weakReference;
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "newConfig");
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            xh2 xh2 = this.f12119a.get();
            if (xh2 != null) {
                xh2.a();
            }
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            xh2 xh2;
            WeakReference<xh2> weakReference = this.f12119a;
            if (i >= 20) {
                xh2 xh22 = weakReference.get();
                if (xh22 != null) {
                    xh22.a();
                }
            } else if (i == 15 && (xh2 = weakReference.get()) != null) {
                xh2.e(xh2.e / ((long) 2));
            }
        }
    }

    /* compiled from: ByteBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $size;
        final /* synthetic */ xh2 $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(xh2 xh2, int i) {
            super(0);
            this.$this_run = xh2;
            this.$size = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("get: trying to allocate size = ");
            xh2 xh2 = this.$this_run;
            int i = this.$size;
            int i2 = xh2.f;
            xh2.getClass();
            float f = (float) 1048576;
            sb.append(((float) ((long) i)) / f);
            sb.append("MB(not in cache) curCacheSize=");
            sb.append(((float) this.$this_run.c()) / f);
            sb.append("MB");
            return sb.toString();
        }
    }

    /* compiled from: ByteBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<WeakReference<ByteBuffer>, Boolean> {
        final /* synthetic */ Ref.LongRef $total;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.LongRef longRef) {
            super(1);
            this.$total = longRef;
        }

        public final Boolean invoke(WeakReference<ByteBuffer> weakReference) {
            boolean z;
            Intrinsics.checkNotNullParameter(weakReference, "it");
            ByteBuffer byteBuffer = weakReference.get();
            if (byteBuffer != null) {
                this.$total.element += (long) byteBuffer.capacity();
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: ByteBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<WeakReference<ByteBuffer>, Boolean> {
        final /* synthetic */ long $destMaxBufferSize;
        final /* synthetic */ Ref.LongRef $tempBufferSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.LongRef longRef, long j) {
            super(1);
            this.$tempBufferSize = longRef;
            this.$destMaxBufferSize = j;
        }

        public final Boolean invoke(WeakReference<ByteBuffer> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "it");
            Ref.LongRef longRef = this.$tempBufferSize;
            long j = longRef.element;
            int i = 0;
            boolean z = j >= this.$destMaxBufferSize;
            if (z) {
                ByteBuffer byteBuffer = weakReference.get();
                if (byteBuffer != null) {
                    i = byteBuffer.capacity();
                }
                longRef.element = j - ((long) i);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: ByteBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $curBufferSize;
        final /* synthetic */ long $destMaxBufferSize;
        final /* synthetic */ xh2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(xh2 xh2, long j, long j2) {
            super(0);
            this.this$0 = xh2;
            this.$curBufferSize = j;
            this.$destMaxBufferSize = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("trimMemory from:");
            xh2 xh2 = this.this$0;
            long j = this.$curBufferSize;
            int i = xh2.f;
            xh2.getClass();
            float f = (float) j;
            float f2 = (float) 1048576;
            sb.append(f / f2);
            sb.append("MB to:");
            sb.append(((float) this.this$0.c()) / f2);
            sb.append("MB,destMaxBufferSize:");
            xh2 xh22 = this.this$0;
            long j2 = this.$destMaxBufferSize;
            xh22.getClass();
            sb.append(((float) j2) / f2);
            sb.append("MB");
            return sb.toString();
        }
    }

    public xh2(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f12118a = application;
        a aVar = new a(new WeakReference(this));
        this.d = aVar;
        application.registerComponentCallbacks(aVar);
    }

    public final void a() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.b.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ByteBuffer b(int i) {
        ByteBuffer byteBuffer;
        Object obj;
        boolean z;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        ArrayList arrayList = this.b;
        try {
            Iterator it = arrayList.iterator();
            while (true) {
                byteBuffer = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                ByteBuffer byteBuffer2 = (ByteBuffer) ((WeakReference) obj).get();
                if (byteBuffer2 == null || i != byteBuffer2.capacity()) {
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
            WeakReference weakReference = (WeakReference) obj;
            if (weakReference != null) {
                arrayList.remove(weakReference);
                byteBuffer = (ByteBuffer) weakReference.get();
            }
            if (byteBuffer == null) {
                e(e - ((long) i));
                kg8.c("ByteBufferPool", 3, new b(this, i));
                byteBuffer = ByteBuffer.allocate(i);
                Intrinsics.checkNotNullExpressionValue(byteBuffer, "run(...)");
            }
            return byteBuffer;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long c() {
        Ref.LongRef longRef = new Ref.LongRef();
        this.b.removeIf(new azj(new c(longRef), 3));
        return longRef.element;
    }

    public final void d(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            byteBuffer.clear();
            this.b.add(new WeakReference(byteBuffer));
            e(e);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(long j) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            long c2 = c();
            if (c2 >= j) {
                Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = c2;
                this.b.removeIf(new zyj(new d(longRef, j), 4));
                kg8.c("ByteBufferPool", 3, new e(this, c2, j));
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
