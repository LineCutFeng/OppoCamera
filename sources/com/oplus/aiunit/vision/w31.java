package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.IntentFilter;
import com.coloros.gallery3d.app.globalbroadcast.GlobalCameraReceiver;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class w31 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        int i = GlobalCameraReceiver.f1283a;
        kg8.i("GlobalCameraReceiver", d79.INSTANCE, 2);
        GlobalCameraReceiver globalCameraReceiver = new GlobalCameraReceiver();
        nf2 nf2 = nf2.f7573a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        IntentFilter intentFilter = new IntentFilter("oplus.intent.action.camerastate");
        nf2.getClass();
        nf2.h(context, globalCameraReceiver, intentFilter);
    }
}
