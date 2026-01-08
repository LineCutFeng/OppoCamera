package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TileTaskDispatcher.kt */
@SourceDebugExtension({"SMAP\nTileTaskDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileTaskDispatcher.kt\ncom/oplus/gallery/business/contentloading/loader/tile/TileTaskDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n1855#2,2:221\n1855#2,2:223\n1#3:225\n*S KotlinDebug\n*F\n+ 1 TileTaskDispatcher.kt\ncom/oplus/gallery/business/contentloading/loader/tile/TileTaskDispatcher\n*L\n192#1:221,2\n198#1:223,2\n*E\n"})
/* loaded from: classes8.dex */
public final class d9m {
    public final b21 d;
    public volatile goa<a9m> f;

    /* renamed from: a  reason: collision with root package name */
    public final int f3165a = 3;
    public final LinkedBlockingQueue b = new LinkedBlockingQueue();
    public final LinkedBlockingQueue c = new LinkedBlockingQueue();
    public final AtomicInteger g = new AtomicInteger(0);
    public final c9m h = new c9m(this);
    public Handler e = new Handler(de3.a("TileTaskDispatcher").getLooper());

    public d9m(t5o t5o) {
        Intrinsics.checkNotNullParameter(t5o, "session");
        b21 b21 = new b21(this, 4);
        this.d = b21;
        kg8.e("TileTaskDispatcher", "start.", null);
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacks(b21);
        }
        Handler handler2 = this.e;
        if (handler2 != null) {
            handler2.post(b21);
        }
        this.f = null;
    }

    public final void a(t0h t0h) {
        Intrinsics.checkNotNullParameter(t0h, "tileTaskManager");
        kg8.e("TileTaskDispatcher", "addBackgroundTaskManager " + t0h, null);
        LinkedBlockingQueue linkedBlockingQueue = this.c;
        if (!linkedBlockingQueue.contains(t0h)) {
            linkedBlockingQueue.add(t0h);
        }
        this.b.remove(t0h);
        Handler handler = this.e;
        b21 b21 = this.d;
        if (handler != null) {
            handler.removeCallbacks(b21);
        }
        Handler handler2 = this.e;
        if (handler2 != null) {
            handler2.post(b21);
        }
        this.f = null;
    }

    public final void b(t0h t0h) {
        Intrinsics.checkNotNullParameter(t0h, "tileTaskManager");
        LinkedBlockingQueue linkedBlockingQueue = this.b;
        if (!linkedBlockingQueue.contains(t0h)) {
            linkedBlockingQueue.add(t0h);
        }
        this.c.remove(t0h);
        Handler handler = this.e;
        b21 b21 = this.d;
        if (handler != null) {
            handler.removeCallbacks(b21);
        }
        Handler handler2 = this.e;
        if (handler2 != null) {
            handler2.post(b21);
        }
        this.f = null;
    }

    @VisibleForTesting(otherwise = 2)
    public final void c() {
        a9m c;
        goa<a9m> goa;
        if (this.g.get() < this.f3165a) {
            if (this.f == null) {
                Iterator it = this.b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = this.c.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                goa = null;
                                break;
                            }
                            goa = (goa) it2.next();
                            if (!goa.isEmpty()) {
                                break;
                            }
                        }
                    } else {
                        goa = (goa) it.next();
                        if (!goa.isEmpty()) {
                            break;
                        }
                    }
                }
                this.f = goa;
            }
            goa<a9m> goa2 = this.f;
            if (goa2 != null && (c = goa2.c()) != null) {
                kg8.e("TileTaskDispatcher", "launchNextTask " + this.f + ", TileTask: " + c, null);
                this.g.incrementAndGet();
                c.m(new wd8() { // from class: com.oplus.aiunit.vision.b9m
                    @Override // com.oplus.aiunit.vision.wd8
                    public final void a(Future future) {
                        d9m d9m = d9m.this;
                        Intrinsics.checkNotNullParameter(d9m, "this$0");
                        Intrinsics.checkNotNullParameter(future, "it");
                        goa<a9m> goa3 = d9m.f;
                        if (goa3 != null) {
                            if (!goa3.isEmpty()) {
                                goa3 = null;
                            }
                            if (goa3 != null) {
                                d9m.f = null;
                            }
                        }
                        d9m.g.decrementAndGet();
                        Handler handler = d9m.e;
                        b21 b21 = d9m.d;
                        if (handler != null) {
                            handler.removeCallbacks(b21);
                        }
                        Handler handler2 = d9m.e;
                        if (handler2 != null) {
                            handler2.post(b21);
                        }
                    }
                });
                c();
            }
        }
    }

    public final void d() {
        Looper looper;
        kg8.e("TileTaskDispatcher", "release.", null);
        this.b.clear();
        this.c.clear();
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.e;
        if (!(handler2 == null || (looper = handler2.getLooper()) == null)) {
            looper.quitSafely();
        }
        this.e = null;
    }

    public final void e(t0h t0h) {
        Intrinsics.checkNotNullParameter(t0h, "tileTaskManager");
        kg8.e("TileTaskDispatcher", "removeTaskManager " + t0h, null);
        this.b.remove(t0h);
        this.c.remove(t0h);
        if (Intrinsics.areEqual(this.f, t0h)) {
            Handler handler = this.e;
            b21 b21 = this.d;
            if (handler != null) {
                handler.removeCallbacks(b21);
            }
            Handler handler2 = this.e;
            if (handler2 != null) {
                handler2.post(b21);
            }
            this.f = null;
        }
    }
}
