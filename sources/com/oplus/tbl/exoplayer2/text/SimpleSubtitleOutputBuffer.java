package com.oplus.tbl.exoplayer2.text;

import com.oplus.tbl.exoplayer2.decoder.OutputBuffer;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public final class SimpleSubtitleOutputBuffer extends SubtitleOutputBuffer {
    private final OutputBuffer.Owner<SubtitleOutputBuffer> owner;

    public SimpleSubtitleOutputBuffer(OutputBuffer.Owner<SubtitleOutputBuffer> owner) {
        this.owner = owner;
    }

    @Override // com.oplus.tbl.exoplayer2.decoder.OutputBuffer
    public final void release() {
        this.owner.releaseOutputBuffer(this);
    }
}
