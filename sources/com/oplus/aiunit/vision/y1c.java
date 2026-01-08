package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import androidx.collection.LruCache;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LruBitmapPool.kt */
@SourceDebugExtension({"SMAP\nLruBitmapPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruBitmapPool.kt\ncom/oplus/support/dmp/aiask/work/LruBitmapPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
/* loaded from: classes8.dex */
public final class y1c<K> {
    public LruCache<K, Bitmap> b;
    public int d;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantReadWriteLock f12358a = new ReentrantReadWriteLock();
    public int c = 1;

    /* compiled from: LruBitmapPool.kt */
    /* loaded from: classes8.dex */
    public static final class a implements ComponentCallbacks2 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ y1c<K> f12359a;

        public a(y1c<K> y1c) {
            this.f12359a = y1c;
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "newConfig");
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            Logger.d("LRUBitmapPool", "onLowMemory", new Object[0]);
            this.f12359a.a();
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            y1c<K> y1c = this.f12359a;
            y1c.getClass();
            LruCache<K, Bitmap> lruCache = null;
            if (i > 20) {
                LruCache<K, Bitmap> lruCache2 = y1c.b;
                if (lruCache2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLruCache");
                } else {
                    lruCache = lruCache2;
                }
                lruCache.trimToSize(0);
            } else if (i == 15 || i == 20) {
                LruCache<K, Bitmap> lruCache3 = y1c.b;
                if (lruCache3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLruCache");
                } else {
                    lruCache = lruCache3;
                }
                lruCache.trimToSize(y1c.d / 2);
            }
        }
    }

    public y1c(Context context) {
        ActivityManager activityManager;
        int i;
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = true;
        this.d = -1;
        Object systemService = context.getSystemService("activity");
        if (systemService instanceof ActivityManager) {
            activityManager = (ActivityManager) systemService;
        } else {
            activityManager = null;
        }
        if (activityManager != null) {
            i = activityManager.getMemoryClass();
        } else {
            i = 10;
        }
        int i2 = i * 2097152;
        if (activityManager != null ? activityManager.isLowRamDevice() : z) {
            f = 0.33f;
        } else {
            f = 0.4f;
        }
        int round = Math.round(((float) i2) * f);
        if (round > 66846720) {
            this.d = 510;
        } else {
            this.d = round / 131072;
        }
        this.b = new LruCache<>(this.d);
        context.registerComponentCallbacks(new a(this));
    }

    public final void a() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f12358a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            LruCache<K, Bitmap> lruCache = this.b;
            if (lruCache == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLruCache");
                lruCache = null;
            }
            lruCache.evictAll();
            this.c = 0;
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final void b(String str, Bitmap bitmap) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "key");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f12358a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        if (bitmap != null) {
            try {
                if (bitmap.isRecycled()) {
                    Logger.d("LRUBitmapPool", new b2c(bitmap, this), new Object[0]);
                    while (i2 < i) {
                        readLock.lock();
                        i2++;
                    }
                    writeLock.unlock();
                    return;
                }
                LruCache<K, Bitmap> lruCache = this.b;
                LruCache<K, Bitmap> lruCache2 = null;
                if (lruCache == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLruCache");
                    lruCache = null;
                }
                if (lruCache.size() >= this.d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    LruCache<K, Bitmap> lruCache3 = this.b;
                    if (lruCache3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLruCache");
                        lruCache3 = null;
                    }
                    lruCache3.trimToSize(this.d - 1);
                }
                LruCache<K, Bitmap> lruCache4 = this.b;
                if (lruCache4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLruCache");
                } else {
                    lruCache2 = lruCache4;
                }
                lruCache2.put(str, bitmap);
                Logger.d("LRUBitmapPool", new c2c(bitmap, this), new Object[0]);
                Unit unit = Unit.INSTANCE;
                while (i2 < i) {
                    readLock.lock();
                    i2++;
                }
                writeLock.unlock();
            } finally {
                while (i2 < i) {
                    readLock.lock();
                    i2++;
                }
                writeLock.unlock();
            }
        }
    }
}
