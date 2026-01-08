package com.oplus.tbl.exoplayer2.source;

import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.extractor.Extractor;
import com.oplus.tbl.exoplayer2.extractor.ExtractorInput;
import com.oplus.tbl.exoplayer2.extractor.ExtractorsFactory;
import com.oplus.tbl.exoplayer2.extractor.PositionHolder;
import com.oplus.tbl.exoplayer2.extractor.mp3.Mp3Extractor;
import com.oplus.tbl.exoplayer2.util.Assertions;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {
    @Nullable
    private Extractor extractor;
    @Nullable
    private ExtractorInput extractorInput;
    private final ExtractorsFactory extractorsFactory;
    public boolean isNeedReselectExtractor = false;

    public BundledExtractorsAdapter(ExtractorsFactory extractorsFactory) {
        this.extractorsFactory = extractorsFactory;
    }

    @Override // com.oplus.tbl.exoplayer2.source.ProgressiveMediaExtractor
    public void disableSeekingOnMp3Streams() {
        Extractor extractor = this.extractor;
        if (extractor instanceof Mp3Extractor) {
            ((Mp3Extractor) extractor).disableSeeking();
        }
    }

    @Override // com.oplus.tbl.exoplayer2.source.ProgressiveMediaExtractor
    public long getCurrentInputPosition() {
        ExtractorInput extractorInput = this.extractorInput;
        if (extractorInput != null) {
            return extractorInput.getPosition();
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004d, code lost:
        if (r6.getPosition() != r11) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0063, code lost:
        if (r6.getPosition() != r11) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0085, code lost:
        if (r6.getPosition() != r11) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0088, code lost:
        r1 = false;
     */
    @Override // com.oplus.tbl.exoplayer2.source.ProgressiveMediaExtractor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void init(com.oplus.tbl.exoplayer2.upstream.DataReader r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, com.oplus.tbl.exoplayer2.extractor.ExtractorOutput r15) {
        /*
            r7 = this;
            com.oplus.tbl.exoplayer2.extractor.DefaultExtractorInput r6 = new com.oplus.tbl.exoplayer2.extractor.DefaultExtractorInput
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.extractorInput = r6
            com.oplus.tbl.exoplayer2.extractor.Extractor r8 = r7.extractor
            if (r8 == 0) goto L_0x0014
            boolean r8 = r7.isNeedReselectExtractor
            if (r8 != 0) goto L_0x0014
            return
        L_0x0014:
            com.oplus.tbl.exoplayer2.extractor.ExtractorsFactory r8 = r7.extractorsFactory
            com.oplus.tbl.exoplayer2.extractor.Extractor[] r8 = r8.createExtractors(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L_0x0025
            r8 = r8[r13]
            r7.extractor = r8
            goto L_0x0098
        L_0x0025:
            int r10 = r8.length
            r0 = r13
        L_0x0027:
            if (r0 >= r10) goto L_0x0094
            r1 = r8[r0]
            boolean r2 = r1.sniff(r6)     // Catch: EOFException -> 0x007b, all -> 0x0066
            if (r2 == 0) goto L_0x0059
            boolean r2 = r7.isNeedReselectExtractor     // Catch: EOFException -> 0x007b, all -> 0x0066
            if (r2 == 0) goto L_0x0050
            java.lang.String r2 = r1.toString()     // Catch: EOFException -> 0x007b, all -> 0x0066
            java.lang.String r3 = "Ffmpeg"
            boolean r2 = r2.contains(r3)     // Catch: EOFException -> 0x007b, all -> 0x0066
            if (r2 == 0) goto L_0x0050
            r7.isNeedReselectExtractor = r13     // Catch: EOFException -> 0x007b, all -> 0x0066
            com.oplus.tbl.exoplayer2.extractor.Extractor r1 = r7.extractor
            if (r1 != 0) goto L_0x008a
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L_0x0088
            goto L_0x008a
        L_0x0050:
            r7.extractor = r1     // Catch: EOFException -> 0x007b, all -> 0x0066
            com.oplus.tbl.exoplayer2.util.Assertions.checkState(r14)
            r6.resetPeekPosition()
            goto L_0x0094
        L_0x0059:
            com.oplus.tbl.exoplayer2.extractor.Extractor r1 = r7.extractor
            if (r1 != 0) goto L_0x008a
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L_0x0088
            goto L_0x008a
        L_0x0066:
            r8 = move-exception
            com.oplus.tbl.exoplayer2.extractor.Extractor r7 = r7.extractor
            if (r7 != 0) goto L_0x0073
            long r9 = r6.getPosition()
            int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x0074
        L_0x0073:
            r13 = r14
        L_0x0074:
            com.oplus.tbl.exoplayer2.util.Assertions.checkState(r13)
            r6.resetPeekPosition()
            throw r8
        L_0x007b:
            com.oplus.tbl.exoplayer2.extractor.Extractor r1 = r7.extractor
            if (r1 != 0) goto L_0x008a
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L_0x0088
            goto L_0x008a
        L_0x0088:
            r1 = r13
            goto L_0x008b
        L_0x008a:
            r1 = r14
        L_0x008b:
            com.oplus.tbl.exoplayer2.util.Assertions.checkState(r1)
            r6.resetPeekPosition()
            int r0 = r0 + 1
            goto L_0x0027
        L_0x0094:
            com.oplus.tbl.exoplayer2.extractor.Extractor r10 = r7.extractor
            if (r10 == 0) goto L_0x009e
        L_0x0098:
            com.oplus.tbl.exoplayer2.extractor.Extractor r7 = r7.extractor
            r7.init(r15)
            return
        L_0x009e:
            com.oplus.tbl.exoplayer2.source.UnrecognizedInputFormatException r7 = new com.oplus.tbl.exoplayer2.source.UnrecognizedInputFormatException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "None of the available extractors ("
            r10.<init>(r11)
            java.lang.String r8 = com.oplus.tbl.exoplayer2.util.Util.getCommaDelimitedSimpleClassNames(r8)
            java.lang.String r11 = ") could read the stream."
            java.lang.String r8 = com.oplus.aiunit.vision.vdo.a(r10, r8, r11)
            java.lang.Object r9 = com.oplus.tbl.exoplayer2.util.Assertions.checkNotNull(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            r7.<init>(r8, r9)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.source.BundledExtractorsAdapter.init(com.oplus.tbl.exoplayer2.upstream.DataReader, android.net.Uri, java.util.Map, long, long, com.oplus.tbl.exoplayer2.extractor.ExtractorOutput):void");
    }

    @Override // com.oplus.tbl.exoplayer2.source.ProgressiveMediaExtractor
    public int read(PositionHolder positionHolder) {
        return ((Extractor) Assertions.checkNotNull(this.extractor)).read((ExtractorInput) Assertions.checkNotNull(this.extractorInput), positionHolder);
    }

    @Override // com.oplus.tbl.exoplayer2.source.ProgressiveMediaExtractor
    public void release() {
        Extractor extractor = this.extractor;
        if (extractor != null) {
            extractor.release();
            this.extractor = null;
        }
        this.extractorInput = null;
    }

    @Override // com.oplus.tbl.exoplayer2.source.ProgressiveMediaExtractor
    public void seek(long j, long j2) {
        ((Extractor) Assertions.checkNotNull(this.extractor)).seek(j, j2);
    }
}
