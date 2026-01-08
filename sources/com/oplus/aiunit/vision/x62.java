package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: BlockData.kt */
/* loaded from: classes8.dex */
public final class x62 {

    /* renamed from: a  reason: collision with root package name */
    public final x8j f11988a;
    public r4a e;
    public int l;
    public int b = -1;
    public int c = 0;
    public int d = 0;
    public final Canvas f = new Canvas();
    public final Lazy g = LazyKt.lazy(s62.INSTANCE);
    public final Lazy h = LazyKt.lazy(v62.INSTANCE);
    public final Lazy i = LazyKt.lazy(new u62(this));
    public final Lazy j = LazyKt.lazy(new t62(this));
    public final Lazy k = LazyKt.lazy(new r62(this, 0));

    public x62(x8j x8j) {
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        this.f11988a = x8j;
    }

    public static void d(Bitmap bitmap) {
        if (bitmap.isRecycled() || !bitmap.isMutable()) {
            kg8.K("TIMELINE.BlockData", "triggerReUpload, isRecycled =" + bitmap.isRecycled() + " isMutable=" + bitmap.isMutable(), null);
            return;
        }
        bitmap.setConfig(Bitmap.Config.ARGB_8888);
    }

    public final z62 a() {
        return (z62) this.k.getValue();
    }

    public final int[] b() {
        return (int[]) this.j.getValue();
    }

    /* JADX INFO: finally extract failed */
    public final void c() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) this.g.getValue();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < i; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ((Map) this.h.getValue()).clear();
            Unit unit = Unit.INSTANCE;
            for (int i3 = 0; i3 < i; i3++) {
                readLock.lock();
            }
            writeLock.unlock();
            synchronized (this.f) {
                this.f.setBitmap(null);
                Unit unit2 = Unit.INSTANCE;
            }
            r4a r4a = this.e;
            if (r4a != null) {
                r4a.d(null, a().j);
            }
            z62 a2 = a();
            a2.j = null;
            a2.g.setShader(a42.u(null));
            ArraysKt___ArraysJvmKt.fill$default((int[]) this.i.getValue(), 0, 0, 0, 6, (Object) null);
            ArraysKt___ArraysJvmKt.fill$default(b(), -1, 0, 0, 6, (Object) null);
            this.b = -1;
            this.c = 0;
        } catch (Throwable th) {
            for (int i4 = 0; i4 < i; i4++) {
                readLock.lock();
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("type: ");
        sb.append(this.f11988a);
        sb.append(", bIndex: ");
        sb.append(this.b);
        sb.append(", itemRange:");
        int i = this.d;
        sb.append(RangesKt.until(i, this.c + i));
        return sb.toString();
    }
}
