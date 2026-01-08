package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import androidx.hardware.SyncFenceCompat;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxHardwareFrameBufferPool.kt */
@SourceDebugExtension({"SMAP\nGxHardwareFrameBufferPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxHardwareFrameBufferPool.kt\ncom/oplus/gallery/cobox/gfx/graphics/impl/GxHardwareFrameBufferPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1#2:227\n1855#3,2:228\n*S KotlinDebug\n*F\n+ 1 GxHardwareFrameBufferPool.kt\ncom/oplus/gallery/cobox/gfx/graphics/impl/GxHardwareFrameBufferPool\n*L\n170#1:228,2\n*E\n"})
/* loaded from: classes8.dex */
public final class zi9 implements ri9 {

    /* renamed from: a  reason: collision with root package name */
    public final vj9 f13012a;
    public final int b;
    public final int c;
    public final int d;
    public final kk9 g;
    public final ReentrantLock k;
    public final Condition l;
    public final long e = 2816;
    public final int f = 3;
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final LinkedList i = new LinkedList();
    public final HashMap j = new HashMap();

    /* compiled from: GxHardwareFrameBufferPool.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final vi9 f13013a;
        public final oi9 b;
        public SyncFenceCompat c = null;

        public a(vi9 vi9, oi9 oi9) {
            Intrinsics.checkNotNullParameter(vi9, "hwBuffer");
            Intrinsics.checkNotNullParameter(oi9, "frameBuffer");
            this.f13013a = vi9;
            this.b = oi9;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13013a, aVar.f13013a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.b.hashCode() + (this.f13013a.hashCode() * 31)) * 31;
            SyncFenceCompat syncFenceCompat = this.c;
            if (syncFenceCompat == null) {
                i = 0;
            } else {
                i = syncFenceCompat.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            SyncFenceCompat syncFenceCompat = this.c;
            return "BufferRecord(hwBuffer=" + this.f13013a + ", frameBuffer=" + this.b + ", fence=" + syncFenceCompat + ")";
        }
    }

    /* compiled from: GxHardwareFrameBufferPool.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ long $usage;
        final /* synthetic */ zi9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zi9 zi9, long j) {
            super(0);
            this.this$0 = zi9;
            this.$usage = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            zi9 zi9 = this.this$0;
            vi9 e = zi9.f13012a.e(zi9.b, zi9.c, zi9.d, this.$usage);
            HardwareBuffer hardwareBuffer = e.getHardwareBuffer();
            if (hardwareBuffer != null) {
                return new a(e, new oi9(this.this$0.f13012a, hardwareBuffer));
            }
            return null;
        }
    }

    public zi9(vj9 vj9, int i, int i2, int i3, kk9 kk9) {
        Intrinsics.checkNotNullParameter(vj9, "gxResources");
        Intrinsics.checkNotNullParameter(kk9, "gxTaskExecutor");
        this.f13012a = vj9;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.g = kk9;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.k = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(newCondition, "newCondition(...)");
        this.l = newCondition;
    }

    public final a a() {
        a aVar;
        long j = this.e | 2816;
        b bVar = new b(this, j);
        kk9 kk9 = this.g;
        rd8 a2 = kk9.a(bVar);
        if (a2 != null) {
            aVar = (a) a2.a();
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("buildRecord(width=" + this.b + ", height=" + this.c + ", format=" + this.d + ", usage=" + j + ") failed on " + kk9);
    }

    public final oi9 c() {
        a aVar;
        boolean z;
        ReentrantLock reentrantLock = this.k;
        reentrantLock.lock();
        try {
            if (this.h.get()) {
                return null;
            }
            LinkedList linkedList = this.i;
            Iterator it = linkedList.iterator();
            a aVar2 = null;
            while (it.hasNext()) {
                aVar = (a) it.next();
                if (!aVar.b.isClosed()) {
                    if (aVar2 == null) {
                        boolean z2 = false;
                        if (!aVar.b.isClosed()) {
                            SyncFenceCompat syncFenceCompat = aVar.c;
                            if (syncFenceCompat == null || syncFenceCompat.getSignalTimeNanos() != Long.MAX_VALUE) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                z2 = true;
                            }
                        }
                        if (!z2) {
                            aVar2 = aVar;
                        }
                    }
                    it.remove();
                    break;
                }
                it.remove();
            }
            aVar = null;
            HashMap hashMap = this.j;
            if (aVar != null) {
                oi9 oi9 = aVar.b;
                SyncFenceCompat syncFenceCompat2 = aVar.c;
                if (syncFenceCompat2 != null) {
                    syncFenceCompat2.close();
                }
                aVar.c = null;
                hashMap.put(oi9, aVar);
                return oi9;
            }
            if (hashMap.size() + linkedList.size() < this.f) {
                a a2 = a();
                oi9 oi92 = a2.b;
                hashMap.put(oi92, a2);
                return oi92;
            } else if (aVar2 != null) {
                oi9 oi93 = aVar2.b;
                linkedList.remove(aVar2);
                SyncFenceCompat syncFenceCompat3 = aVar2.c;
                if (syncFenceCompat3 != null) {
                    syncFenceCompat3.awaitForever();
                }
                SyncFenceCompat syncFenceCompat4 = aVar2.c;
                if (syncFenceCompat4 != null) {
                    syncFenceCompat4.close();
                }
                aVar2.c = null;
                hashMap.put(oi93, aVar2);
                return oi93;
            } else {
                this.l.await();
                return c();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.h.compareAndSet(false, true)) {
            ReentrantLock reentrantLock = this.k;
            reentrantLock.lock();
            LinkedList<a> linkedList = this.i;
            try {
                for (a aVar : linkedList) {
                    this.g.a(new aj9(aVar, this));
                }
                linkedList.clear();
                this.l.signalAll();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ri9
    public final void j3(oi9 oi9, si9 si9) {
        SyncFenceCompat syncFenceCompat;
        Intrinsics.checkNotNullParameter(oi9, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        ReentrantLock reentrantLock = this.k;
        reentrantLock.lock();
        try {
            a aVar = (a) this.j.remove(oi9);
            if (aVar == null) {
                throw new IllegalArgumentException("GxFrameBuffer not obtained by " + this + ", buffer=" + oi9);
            } else if (!oi9.isClosed()) {
                if (this.h.get()) {
                    this.g.a(new aj9(aVar, this));
                    return;
                }
                if (si9 != null) {
                    syncFenceCompat = si9.c();
                } else {
                    syncFenceCompat = null;
                }
                aVar.c = syncFenceCompat;
                this.i.offer(aVar);
                this.l.signalAll();
                Unit unit = Unit.INSTANCE;
                if (si9 != null) {
                    si9.recycle();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
