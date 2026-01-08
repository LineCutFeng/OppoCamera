package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.heytap.addon.os.OplusUsbEnvironment;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SdCardStateManager.kt */
/* loaded from: classes9.dex */
public final class ehj {

    /* renamed from: a  reason: collision with root package name */
    public static String f3693a;
    public static a b;

    /* compiled from: SdCardStateManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            if3.b("onReceive action:", intent.getAction(), "SDCardStateManager", null);
            String str = OplusEnvironment.f14065a;
            Context context2 = zt4.f13129a;
            String str2 = n8n.f7492a;
            Intrinsics.checkNotNullParameter(context2, "context");
            ehj.f3693a = OplusUsbEnvironment.getExternalSdState(context2);
        }
    }
}
