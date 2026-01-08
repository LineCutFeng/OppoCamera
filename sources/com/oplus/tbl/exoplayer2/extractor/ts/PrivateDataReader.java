package com.oplus.tbl.exoplayer2.extractor.ts;

import com.oplus.tbl.exoplayer2.extractor.ExtractorOutput;
import com.oplus.tbl.exoplayer2.extractor.ts.TsPayloadReader;
import com.oplus.tbl.exoplayer2.util.ParsableByteArray;

/* loaded from: classes11.dex */
public class PrivateDataReader implements ElementaryStreamReader {
    private static final int BUFFER_SIZE = 9400;
    private XindxReader privateDataConsumer;
    private final ParsableByteArray privateDataScratch;
    private int sampleBytesRead;
    private boolean writingSample;

    public PrivateDataReader() {
        this(null);
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray) {
        if (this.writingSample) {
            int bytesLeft = parsableByteArray.bytesLeft();
            this.sampleBytesRead += bytesLeft;
            if (this.privateDataScratch.capacity() < this.sampleBytesRead) {
                ParsableByteArray parsableByteArray2 = this.privateDataScratch;
                parsableByteArray2.ensureCapacity(Math.max(parsableByteArray2.capacity() * 2, this.sampleBytesRead));
            }
            parsableByteArray.readBytes(this.privateDataScratch.getData(), this.privateDataScratch.limit(), bytesLeft);
            this.privateDataScratch.setLimit(this.sampleBytesRead);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        XindxReader xindxReader = this.privateDataConsumer;
        if (xindxReader != null) {
            xindxReader.init(extractorOutput, trackIdGenerator);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
        if (this.writingSample) {
            this.writingSample = false;
            XindxReader xindxReader = this.privateDataConsumer;
            if (xindxReader != null) {
                xindxReader.consume(this.privateDataScratch);
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long j, int i) {
        if ((i & 4) != 0) {
            this.writingSample = true;
            this.sampleBytesRead = 0;
            this.privateDataScratch.setLimit(0);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.writingSample = false;
    }

    public PrivateDataReader(XindxReader xindxReader) {
        this.privateDataScratch = new ParsableByteArray((int) BUFFER_SIZE);
        this.privateDataConsumer = xindxReader;
    }
}
