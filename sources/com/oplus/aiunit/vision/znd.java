package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OCloudSyncScanner.kt */
/* loaded from: classes9.dex */
public final class znd extends vm8 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public znd(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 8192;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "OCloudSyncScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        long currentTimeMillis = System.currentTimeMillis();
        kg8.K("OCloudSyncScanner", "onScan, triggerType = " + i, null);
        boolean z = false;
        if (bq4.e("have_bulk_cloud_files_need_to_download", false, 4) && an8.i(this.mContext, true, false)) {
            z = true;
        }
        nl.f("canStartCloudSync, ", z, "OCloudSyncScanner", null);
        if (z) {
            e01.c().a0("sync_type_background_download");
            kg8.K("OCloudSyncScanner", "onScan, scan end. cost = " + (System.currentTimeMillis() - currentTimeMillis) + "ms", null);
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
