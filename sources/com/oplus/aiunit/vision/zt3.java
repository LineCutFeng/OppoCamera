package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class zt3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ au3 f13128a;
    public final /* synthetic */ StatusType b;
    public final /* synthetic */ int c;

    public /* synthetic */ zt3(au3 au3, StatusType statusType, int i) {
        this.f13128a = au3;
        this.b = statusType;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        au3 au3 = this.f13128a;
        au3.getClass();
        StringBuilder sb = new StringBuilder("onStatusChange type:");
        StatusType statusType = this.b;
        sb.append(statusType);
        sb.append(", result:");
        int i = this.c;
        sb.append(i);
        kg8.b("CloudSyncStatusManager", 3, sb.toString());
        au3.w(statusType, Integer.valueOf(i));
        Log.d("LocalInsertStateUtils", "resetInsertStatus");
        awb.a(false);
    }
}
