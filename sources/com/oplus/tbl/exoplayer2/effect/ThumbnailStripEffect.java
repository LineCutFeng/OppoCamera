package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.ArrayList;
import java.util.List;

@UnstableApi
/* loaded from: classes11.dex */
final class ThumbnailStripEffect implements GlEffect {
    private int currentThumbnailIndex;
    final int stripHeight;
    final int stripWidth;
    private final List<Long> timestampsMs = new ArrayList();

    public ThumbnailStripEffect(int i, int i2) {
        this.stripWidth = i;
        this.stripHeight = i2;
    }

    public int getNextThumbnailIndex() {
        return this.currentThumbnailIndex;
    }

    public long getNextTimestampMs() {
        if (isDone()) {
            return Long.MIN_VALUE;
        }
        return this.timestampsMs.get(this.currentThumbnailIndex).longValue();
    }

    public int getNumberOfThumbnails() {
        return this.timestampsMs.size();
    }

    public boolean isDone() {
        if (this.currentThumbnailIndex >= this.timestampsMs.size()) {
            return true;
        }
        return false;
    }

    public void onThumbnailDrawn() {
        this.currentThumbnailIndex++;
    }

    public void setTimestampsMs(List<Long> list) {
        this.timestampsMs.clear();
        this.timestampsMs.addAll(list);
        this.currentThumbnailIndex = 0;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public ThumbnailStripShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new ThumbnailStripShaderProgram(context, z, this);
    }
}
