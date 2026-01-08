package com.oplus.aiunit.vision;

import java.util.UUID;

/* compiled from: StatIdManager.java */
/* loaded from: classes11.dex */
public final class g7l {

    /* renamed from: a  reason: collision with root package name */
    public String f4451a = null;
    public long b = 0;

    /* compiled from: StatIdManager.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final g7l f4452a = new g7l();
    }

    public final void a() {
        boolean z;
        if (this.b == 0) {
            this.b = kmh.f6385a.b("AppExitTime", 0);
        }
        long currentTimeMillis = System.currentTimeMillis() - this.b;
        if (currentTimeMillis <= 0 || currentTimeMillis >= 30000) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String uuid = UUID.randomUUID().toString();
            this.f4451a = uuid;
            kmh.f6385a.f6075a.put("AppSessionId", uuid);
            return;
        }
        this.f4451a = kmh.f6385a.c("AppSessionId", "");
    }
}
