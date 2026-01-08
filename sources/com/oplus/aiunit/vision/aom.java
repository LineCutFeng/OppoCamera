package com.oplus.aiunit.vision;

import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThreadFactory.kt */
/* loaded from: classes10.dex */
public final class aom extends v22 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aom() {
        super(FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK, 19);
        Intrinsics.checkNotNullParameter(FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK, "name");
    }
}
