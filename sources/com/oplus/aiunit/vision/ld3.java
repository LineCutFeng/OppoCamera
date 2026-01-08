package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;

/* compiled from: CloudAiSyncManager.java */
/* loaded from: classes6.dex */
public final class ld3 {
    public static ld3 c;

    /* renamed from: a  reason: collision with root package name */
    public long f6714a = SDKConfig.CWR_TIME;
    public long b = SDKConfig.CWR_TIME;

    public static ld3 a() {
        synchronized (ld3.class) {
            if (c == null) {
                synchronized (ld3.class) {
                    c = new ld3();
                }
            }
        }
        return c;
    }
}
