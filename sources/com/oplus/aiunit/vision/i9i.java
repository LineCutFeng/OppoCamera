package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.mcs.aidl.IMcsSdkService;

/* loaded from: classes6.dex */
public final class i9i implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Intent f5404a;
    public final /* synthetic */ j9i b;

    public i9i(j9i j9i, Intent intent) {
        this.b = j9i;
        this.f5404a = intent;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Bundle bundle = new Bundle();
        bundle.putAll(this.f5404a.getExtras());
        try {
            IMcsSdkService.Stub.asInterface(iBinder).process(bundle);
        } catch (Exception e) {
            x7i.a("bindMcsService exception:" + e);
        }
        this.b.f5814a.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
