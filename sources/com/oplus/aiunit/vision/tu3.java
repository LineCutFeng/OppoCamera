package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public final class tu3 extends Lambda implements Function1<SingleTrack, Unit> {
    public static final tu3 INSTANCE = new tu3();

    public tu3() {
        super(1);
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
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        singleTrack.putProperty("login_time", CloudSyncTrackHelper.g(System.currentTimeMillis()));
        singleTrack.save();
    }
}
