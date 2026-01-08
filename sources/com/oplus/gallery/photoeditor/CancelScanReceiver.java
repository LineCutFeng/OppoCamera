package com.oplus.gallery.photoeditor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t3c;
import com.oplus.aiunit.vision.vl3;
import com.oplus.aiunit.vision.w8k;
import com.oplus.aiunit.vision.zt4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelScanReceiver.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/CancelScanReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CancelScanReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f14679a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        kg8.b("CancelScanReceiver", 3, "onReceive");
        if (context != null && intent != null) {
            String packageName = context.getPackageName();
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            String packageName2 = context2.getPackageName();
            w8k.a("[onReceive] receivePackageName is ", packageName, "CancelScanReceiver", 3);
            if (packageName2 != null && packageName.equals(packageName2) && Intrinsics.areEqual(intent.getAction(), "com.oplus.gallery.photoeditor.background_scan_manual_pending_action")) {
                kg8.b("CancelScanReceiver", 3, "[cancelAiBestTakeScanNotification]");
                t3c.a().postDelayed(new vl3(context, 5), 1000);
            }
        }
    }
}
