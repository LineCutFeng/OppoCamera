package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public final class ru3 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $errorType;
    final /* synthetic */ String $extendJsonParam;
    final /* synthetic */ int $inconsistentType;
    final /* synthetic */ String $processType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ru3(String str, int i, String str2, String str3) {
        super(1);
        this.$errorType = str;
        this.$inconsistentType = i;
        this.$processType = str2;
        this.$extendJsonParam = str3;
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
        singleTrack.putProperty(ProgressHelper.ERROR_TYPE, this.$errorType);
        singleTrack.putProperty("inconsistent_type", Integer.valueOf(this.$inconsistentType));
        singleTrack.putProperty("process_type", this.$processType);
        singleTrack.putProperty("extend_json_param", this.$extendJsonParam);
        singleTrack.save();
    }
}
