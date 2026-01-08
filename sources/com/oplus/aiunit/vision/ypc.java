package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.LinkedList;

/* compiled from: MeicamEngineLimiter.java */
/* loaded from: classes8.dex */
public final class ypc {
    public static volatile ypc b;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList f12658a = new LinkedList();

    /* compiled from: MeicamEngineLimiter.java */
    /* loaded from: classes8.dex */
    public interface a {
        void M0();

        boolean isActive();
    }

    public static ypc c() {
        if (b == null) {
            synchronized (ypc.class) {
                if (b == null) {
                    b = new ypc();
                }
            }
        }
        return b;
    }

    @NonNull
    public final synchronized Boolean a() {
        boolean z;
        z = false;
        int i = 0;
        for (int i2 = 0; i2 < this.f12658a.size(); i2++) {
            if (((a) this.f12658a.get(i2)).isActive()) {
                i++;
            }
        }
        if (i < 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final synchronized void b() {
        if (this.f12658a.size() > 1) {
            ((a) this.f12658a.remove(0)).M0();
            kg8.A("ActivityLimiter", "finishOldestLimitAble limitable size: " + this.f12658a.size());
        }
    }

    public final synchronized void d(a aVar) {
        if (!this.f12658a.contains(aVar)) {
            this.f12658a.add(aVar);
        }
        kg8.A("ActivityLimiter", "register limitable size: " + this.f12658a.size());
        b();
    }

    public final synchronized void e(a aVar) {
        if (aVar != null) {
            this.f12658a.remove(aVar);
            kg8.A("ActivityLimiter", "unregister limitable size: " + this.f12658a.size());
        }
    }
}
