package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.heytap.cloudkit.libcommon.track.CloudTrackType;

/* compiled from: CloudTrackManager.java */
/* loaded from: classes6.dex */
public final class pv3 {
    public boolean c = false;

    /* renamed from: a  reason: collision with root package name */
    public final nv3 f8699a = new nv3();
    public final qv3 b = new qv3();

    /* compiled from: CloudTrackManager.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final pv3 f8700a = new pv3();
    }

    public final void a(kv3 kv3) {
        CloudServerConfig cloudServerConfig;
        if (kv3.d && (cloudServerConfig = tsb.e) != null && !cloudServerConfig.isReport) {
            return;
        }
        if (kv3.e != CloudTrackType.NORMAL) {
            this.f8699a.getClass();
            dv3.g(new mv3(kv3, 0));
        } else if (this.b != null) {
            el3.a("CloudTrackManager", "track data by sdk");
            qv3 qv3 = this.b;
            qv3.a();
            if (qv3.d) {
                dv3.g(new bf8(kv3, 1));
            }
        } else {
            el3.a("CloudTrackManager", "track data by statistics");
        }
    }
}
