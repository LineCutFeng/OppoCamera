package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bk1;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

/* compiled from: TrackBalanceManager.kt */
/* loaded from: classes11.dex */
public final class slm implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tlm f9981a;
    public final /* synthetic */ bk1 b;

    public slm(tlm tlm, bk1 bk1) {
        this.f9981a = tlm;
        this.b = bk1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        List<Long> list = this.b.c;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            tlm tlm = this.f9981a;
            List<Long> list2 = this.b.c;
            tlm.getClass();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            bnd.e.b(new rlm(tlm, list2, concurrentHashMap));
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                this.f9981a.d.a(this.b.f2399a, ((Number) entry.getKey()).longValue(), ((Number) entry.getValue()).longValue());
            }
            tlm tlm2 = this.f9981a;
            tlm2.getClass();
            bnd.e.b(new qlm(tlm2));
        }
        List<Long> list3 = this.b.b;
        if (list3 != null) {
            for (Number number : list3) {
                long longValue = number.longValue();
                this.f9981a.getClass();
                this.f9981a.d.b(this.b.f2399a, (longValue / 60000) * 60000, 1);
            }
        }
        bk1 bk1 = this.b;
        synchronized (bk1) {
            bk1.b = null;
            bk1.c = null;
            bk1.e.getClass();
            Lazy lazy = bk1.d;
            KProperty kProperty = bk1.b.f2400a[0];
            ((ConcurrentLinkedQueue) lazy.getValue()).offer(bk1);
        }
    }
}
