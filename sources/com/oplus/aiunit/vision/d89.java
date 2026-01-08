package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GooglePassScanTracker.kt */
/* loaded from: classes9.dex */
public final class d89 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $type;

    /* compiled from: GooglePassScanTracker.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$type = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "trace google pass scan type:" + this.$type;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d89(int i) {
        super(1);
        this.$type = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        singleTrack.putProperty("scan_type", Integer.valueOf(this.$type));
        kg8.c("GooglePassScanTracker", 3, new a(this.$type));
        singleTrack.save();
    }
}
