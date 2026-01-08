package com.oplus.tbl.exoplayer2.extractor.flv;

import com.oplus.tbl.exoplayer2.ParserException;
import com.oplus.tbl.exoplayer2.extractor.TrackOutput;
import com.oplus.tbl.exoplayer2.util.ParsableByteArray;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public abstract class TagPayloadReader {
    protected final TrackOutput output;

    /* loaded from: classes11.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    public TagPayloadReader(TrackOutput trackOutput) {
        this.output = trackOutput;
    }

    public final boolean consume(ParsableByteArray parsableByteArray, long j) {
        if (!parseHeader(parsableByteArray) || !parsePayload(parsableByteArray, j)) {
            return false;
        }
        return true;
    }

    public abstract boolean parseHeader(ParsableByteArray parsableByteArray);

    public abstract boolean parsePayload(ParsableByteArray parsableByteArray, long j);

    public abstract void seek();
}
