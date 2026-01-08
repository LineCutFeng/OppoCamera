package com.oplus.tbl.exoplayer2.extractor.ogg;

import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.extractor.ExtractorInput;
import com.oplus.tbl.exoplayer2.extractor.SeekMap;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public interface OggSeeker {
    @Nullable
    SeekMap createSeekMap();

    long read(ExtractorInput extractorInput);

    void startSeek(long j);
}
