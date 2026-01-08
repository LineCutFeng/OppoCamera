package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareTrackHelper.kt */
/* loaded from: classes8.dex */
public final class b9k extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $status;

    /* compiled from: ShareTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $status;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$status = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "trackAndSendShareDeleteStatus status: " + this.$status;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b9k(String str) {
        super(1);
        this.$status = str;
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
        singleTrack.putProperty("status", this.$status);
        singleTrack.save();
        kg8.c("SecurityTrackHelper", 3, new a(this.$status));
    }
}
