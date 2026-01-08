package com.oplus.aiunit.vision;

import android.app.Application;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.glm;

/* compiled from: CloudTrackV3Agent.java */
/* loaded from: classes6.dex */
public final class qv3 {

    /* renamed from: a  reason: collision with root package name */
    public Application f9182a;
    public boolean b;
    public boolean c;
    public boolean d;

    public qv3() {
        el3.a("CloudTrackV3Agent", "CloudTrackV3Agent()");
    }

    public final void a() {
        if (this.c && !this.d) {
            Application application = this.f9182a;
            if (application == null) {
                el3.b("CloudTrackV3Agent", "checkInit mApplication is null");
                return;
            }
            try {
                glm.d.a aVar = new glm.d.a(CloudDeviceInfoUtil.getDeviceRegionMark(application).toUpperCase());
                aVar.e = true;
                aVar.b = this.b;
                glm.l(this.f9182a, new glm.d(aVar));
                glm.c cVar = new glm.c(new glm.c.a("1815", "dRqAaDbIZNLKJbXwy0XB2Sh8UPK5Knrs"));
                glm.v.getClass();
                h79.f = true;
                glm.d(107600).k(cVar);
                el3.a("CloudTrackV3Agent", "checkTrackInitIfUninitialized init success");
                this.d = true;
            } catch (Exception unused) {
                el3.b("CloudTrackV3Agent", "checkTrackInitIfUninitialized failed ");
            }
        }
    }
}
