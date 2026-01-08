package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import com.oplus.deepthinker.sdk.app.ServiceHolder;

/* compiled from: UserDomainManager.java */
/* loaded from: classes7.dex */
public final class y8n {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12456a;
    public final ServiceHolder b;

    public y8n(Context context, ServiceHolder serviceHolder) {
        this.f12456a = context;
        this.b = serviceHolder;
    }

    public final void a(Bundle bundle) {
        bundle.putInt("client_pid", Process.myPid());
        bundle.putInt("client_uid", Process.myUid());
        bundle.putString("client_pkg", this.f12456a.getPackageName());
    }
}
