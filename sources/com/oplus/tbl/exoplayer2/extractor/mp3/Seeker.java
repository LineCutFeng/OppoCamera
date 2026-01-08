package com.oplus.tbl.exoplayer2.extractor.mp3;

import com.oplus.tbl.exoplayer2.extractor.SeekMap;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public interface Seeker extends SeekMap {

    /* loaded from: classes11.dex */
    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        public UnseekableSeeker() {
            super(-9223372036854775807L);
        }

        @Override // com.oplus.tbl.exoplayer2.extractor.mp3.Seeker
        public long getDataEndPosition() {
            return -1;
        }

        @Override // com.oplus.tbl.exoplayer2.extractor.mp3.Seeker
        public long getTimeUs(long j) {
            return 0;
        }
    }

    long getDataEndPosition();

    long getTimeUs(long j);
}
