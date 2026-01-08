package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncSlimmingScanner.kt */
/* loaded from: classes9.dex */
public final class st3 extends vm8 {

    /* compiled from: CloudSyncSlimmingScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ st3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(st3 st3) {
            super(0);
            this.this$0 = st3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(an8.h(this.this$0.mContext, true, this.this$0.mCanScanWhenGalleryRunOnTop));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public st3(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 131072;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "CloudSyncSlimmingScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        super.onScan(i, aej);
        markConditionsOnStartScan();
        long currentTimeMillis = System.currentTimeMillis();
        kg8.G(3, "CloudSyncSlimmingScanner", "onScan cloudSyncSlimmingScanner,triggerType = " + i);
        e01.c().K0(new a(this));
        updateLastScanTime();
        kg8.G(3, "CloudSyncSlimmingScanner", "onScan,cloudSyncSlimmingScanner scan end. cost = " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
