package com.oplus.tbl.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.if3;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(@Nullable String str) {
        super(if3.a("Unable to bind a sample queue to TrackGroup with mime type ", str, "."));
    }
}
