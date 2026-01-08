package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: CloudSyncDataManager.java */
/* loaded from: classes9.dex */
public final class hs3 {
    public static volatile hs3 e;

    /* renamed from: a  reason: collision with root package name */
    public final Object f5194a = new Object();
    public volatile boolean c = false;
    public volatile boolean d = true;
    public final Context b = zt4.f13129a;

    public static hs3 b() {
        if (e == null) {
            synchronized (hs3.class) {
                if (e == null) {
                    e = new hs3();
                }
            }
        }
        return e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x012b, code lost:
        if (r10 != null) goto L_0x015c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0464 A[LOOP:2: B:47:0x0180->B:110:0x0464, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0445 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0272 A[EDGE_INSN: B:141:0x0272->B:72:0x0272 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r19, boolean r20) {
        /*
        // Method dump skipped, instructions count: 1151
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hs3.a(boolean, boolean):void");
    }

    public final void c(String str) {
        kg8.f("CloudSyncDataManager", null, new fs3(str, 0));
        synchronized (this.f5194a) {
            while (this.c) {
                try {
                    kg8.e("CloudSyncDataManager", "waitForClearSyncInfoLocked wait...", null);
                    this.f5194a.wait();
                } catch (InterruptedException e2) {
                    kg8.o("CloudSyncDataManager", "waitForClearSyncInfoLocked", e2);
                }
            }
        }
        kg8.e("CloudSyncDataManager", "waitForClearSyncInfoLocked end", null);
    }
}
