package com.oplus.travelengine.databroadcast;

import android.content.Context;
import android.os.Bundle;
import com.oplus.travelengine.databroadcast.RingingService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f16210a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ a(Context context, Bundle bundle) {
        this.f16210a = context;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RingingService.DataBroadcastBinder.sendBroadcast$lambda$0(this.f16210a, this.b);
    }
}
