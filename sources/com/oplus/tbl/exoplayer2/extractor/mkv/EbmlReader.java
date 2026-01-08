package com.oplus.tbl.exoplayer2.extractor.mkv;

import com.oplus.tbl.exoplayer2.extractor.ExtractorInput;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public interface EbmlReader {
    void init(EbmlProcessor ebmlProcessor);

    boolean read(ExtractorInput extractorInput);

    void reset();
}
