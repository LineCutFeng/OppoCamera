package com.oplus.tbl.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.gq;
import com.oplus.tbl.exoplayer2.audio.MpegAudioUtil;
import com.oplus.tbl.exoplayer2.extractor.SeekMap;
import com.oplus.tbl.exoplayer2.extractor.SeekPoint;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.ParsableByteArray;
import com.oplus.tbl.exoplayer2.util.Util;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public final class VbriSeeker implements Seeker {
    private static final String TAG = "VbriSeeker";
    private final long dataEndPosition;
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    private VbriSeeker(long[] jArr, long[] jArr2, long j, long j2) {
        this.timesUs = jArr;
        this.positions = jArr2;
        this.durationUs = j;
        this.dataEndPosition = j2;
    }

    @Nullable
    public static VbriSeeker create(long j, long j2, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int i;
        int i2;
        parsableByteArray.skipBytes(10);
        int readInt = parsableByteArray.readInt();
        if (readInt <= 0) {
            return null;
        }
        int i3 = header.sampleRate;
        long j3 = (long) readInt;
        if (i3 >= 32000) {
            i = 1152;
        } else {
            i = 576;
        }
        long scaleLargeTimestamp = Util.scaleLargeTimestamp(j3, ((long) i) * 1000000, (long) i3);
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
        int readUnsignedShort3 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(2);
        long j4 = j2 + ((long) header.frameSize);
        long[] jArr = new long[readUnsignedShort];
        long[] jArr2 = new long[readUnsignedShort];
        long j5 = j2;
        for (int i4 = 0; i4 < readUnsignedShort; i4++) {
            jArr[i4] = (((long) i4) * scaleLargeTimestamp) / ((long) readUnsignedShort);
            jArr2[i4] = Math.max(j5, j4);
            if (readUnsignedShort3 == 1) {
                i2 = parsableByteArray.readUnsignedByte();
            } else if (readUnsignedShort3 == 2) {
                i2 = parsableByteArray.readUnsignedShort();
            } else if (readUnsignedShort3 == 3) {
                i2 = parsableByteArray.readUnsignedInt24();
            } else if (readUnsignedShort3 != 4) {
                return null;
            } else {
                i2 = parsableByteArray.readUnsignedIntToInt();
            }
            j5 += (long) (i2 * readUnsignedShort2);
        }
        if (!(j == -1 || j == j5)) {
            StringBuilder a2 = gq.a("VBRI data size mismatch: ", j, ", ");
            a2.append(j5);
            Log.w(TAG, a2.toString());
        }
        return new VbriSeeker(jArr, jArr2, scaleLargeTimestamp, j5);
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.dataEndPosition;
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j) {
        int binarySearchFloor = Util.binarySearchFloor(this.timesUs, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.timesUs[binarySearchFloor], this.positions[binarySearchFloor]);
        if (seekPoint.timeUs >= j || binarySearchFloor == this.timesUs.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = binarySearchFloor + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.timesUs[i], this.positions[i]));
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j) {
        return this.timesUs[Util.binarySearchFloor(this.positions, j, true, true)];
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
