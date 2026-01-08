package com.oplusos.vfxsdk.doodleengine.toolkit;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.ipemanager.sdk.ISdkAidlInterface;
import com.oplus.ipemanager.sdk.PencilManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Toolkit.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$stylusReceiver$1", "Landroid/content/BroadcastReceiver;", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class Toolkit$stylusReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Toolkit f16269a;

    public Toolkit$stylusReceiver$1(Toolkit toolkit) {
        this.f16269a = toolkit;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        ISdkAidlInterface iSdkAidlInterface = PencilManager.h.b;
        boolean z = false;
        if (iSdkAidlInterface == null) {
            Log.e("PencilManager", "isDemoModeEnable error, interface is null");
        } else {
            try {
                z = iSdkAidlInterface.isDemoModeEnable();
            } catch (RemoteException e) {
                Log.e("PencilManager", "isDemoModeEnable error = " + e);
            }
        }
        if (z) {
            Log.d(Toolkit.TAG, "it is demo mode");
            return;
        }
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual("com.oplus.ipemanager.action.PENCIL_DOUBLE_CLICK", str)) {
            Toolkit toolkit = this.f16269a;
            if (!toolkit.foreGroundRunning || !toolkit.penViewChangedListener.c()) {
                Log.d(Toolkit.TAG, "foreGroundRunning: " + toolkit.foreGroundRunning + ", foldFactor: " + toolkit.foldFactor + ' ');
                return;
            }
            toolkit.triggerStylusDoubleClick();
        }
    }
}
