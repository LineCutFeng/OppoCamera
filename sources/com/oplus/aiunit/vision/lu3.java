package com.oplus.aiunit.vision;

import com.baidu.mapapi.SDKInitializer;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public final class lu3 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $errorCode;
    final /* synthetic */ int $errorDataCount;
    final /* synthetic */ boolean $isRetry;
    final /* synthetic */ String $module;
    final /* synthetic */ int $processFailReason;
    final /* synthetic */ boolean $processSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lu3(String str, boolean z, int i, int i2, boolean z2, int i3) {
        super(1);
        this.$module = str;
        this.$isRetry = z;
        this.$errorCode = i;
        this.$errorDataCount = i2;
        this.$processSuccess = z2;
        this.$processFailReason = i3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        singleTrack.putProperty("module", this.$module);
        singleTrack.putProperty("is_retry", Boolean.valueOf(this.$isRetry));
        singleTrack.putProperty(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(this.$errorCode));
        singleTrack.putProperty("error_data_count", Integer.valueOf(this.$errorDataCount));
        singleTrack.putProperty("error_process_result", Boolean.valueOf(this.$processSuccess));
        ln0.a(this.$processFailReason, singleTrack, "error_process_fail_reason");
    }
}
