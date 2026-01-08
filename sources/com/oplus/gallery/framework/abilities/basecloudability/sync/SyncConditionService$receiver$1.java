package com.oplus.gallery.framework.abilities.basecloudability.sync;

import android.app.job.JobParameters;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SyncConditionService.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/framework/abilities/basecloudability/sync/SyncConditionService$receiver$1", "Landroid/content/BroadcastReceiver;", "basecloudability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SyncConditionService$receiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SyncConditionService f14075a;

    public SyncConditionService$receiver$1(SyncConditionService syncConditionService) {
        this.f14075a = syncConditionService;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        SyncConditionService syncConditionService;
        JobParameters jobParameters;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        if (Intrinsics.areEqual("com.oplus.gallery.cloudsync.sync.condition.job", intent.getAction()) && (jobParameters = (syncConditionService = this.f14075a).f14074a) != null) {
            syncConditionService.jobFinished(jobParameters, intent.getBooleanExtra("wants_reschedule", false));
            syncConditionService.f14074a = null;
        }
    }
}
