package com.oplus.tbl.exoplayer2.source.chunk;

import androidx.annotation.Nullable;

/* loaded from: classes11.dex */
public final class ChunkHolder {
    @Nullable
    public Chunk chunk;
    public boolean endOfStream;

    public void clear() {
        this.chunk = null;
        this.endOfStream = false;
    }
}
