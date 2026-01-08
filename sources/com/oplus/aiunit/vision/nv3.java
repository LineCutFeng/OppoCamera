package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.db.CloudDataBaseType;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.track.CloudTrackType;
import java.util.ArrayList;

/* compiled from: CloudTrackHttpAgent.java */
/* loaded from: classes6.dex */
public final class nv3 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7787a;

    /* compiled from: CloudTrackHttpAgent.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final gv3 f7788a = ((CloudPublicBase) CloudDataBase.j(CloudDataBaseType.PUBLIC)).n();
    }

    @WorkerThread
    public static void a(int i) {
        boolean z;
        ArrayList d = a.f7788a.d(CloudTrackType.LOG.ordinal(), i);
        el3.a("CloudTrack", "query size = " + d.size() + ",minTrackUploadCount = " + i);
        if (!d.isEmpty()) {
            boolean z2 = false;
            try {
                String str = xf3.f12084a;
                if (CloudHttpProxy.execute(((z6a) mq3.b().c.b(z6a.class)).a(xc3.a(d))).code == 200) {
                    z = true;
                } else {
                    z = false;
                }
                el3.a("CloudTrackUtils", "upload track success = " + z);
                z2 = z;
            } catch (Exception e) {
                el3.b("CloudTrackUtils", "upload error e = " + e);
            }
            el3.a("CloudTrack", "upload result = " + z2);
            if (z2) {
                int b = a.f7788a.b(d);
                el3.a("CloudTrack", "delete result = " + b);
                if (b > 0 && d.size() == i) {
                    a(i);
                }
            }
        }
    }
}
