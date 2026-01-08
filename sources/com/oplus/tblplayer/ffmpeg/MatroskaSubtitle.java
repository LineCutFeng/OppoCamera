package com.oplus.tblplayer.ffmpeg;

import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.ParsableByteArray;
import com.oplus.tbl.exoplayer2.util.Util;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes10.dex */
public class MatroskaSubtitle {
    private static final String CODEC_ID_SSA = "TEXT/SSA";
    private static final String CODEC_ID_SUBRIP = "TEXT/SRT";
    private static final String CODEC_ID_VTT = "TEXT/WEBVTT";
    private static final long DIVISOR_FACTOR = 1000;
    private static final int ONE_HOUR_3600_SECOND = 3600;
    private static final int ONE_MINUTE_60_SECOND = 60;
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaSubtitle";
    private static final int VTT_PREFIX_END_TIMECODE_OFFSET = 25;
    private static final String VTT_TIMECODE_FORMAT = "%02d:%02d:%02d.%03d";
    private static final long VTT_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private long mTimecodeScale = -9223372036854775807L;
    private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] VTT_PREFIX = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    private static byte[] formatSubtitleTimecode(long j, String str, long j2) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) (i * 3600)) * 1000000);
        int i2 = (int) (j3 / VideoUtils.MINUTES_TO_MICROSECOND);
        long j4 = j3 - (((long) (i2 * 60)) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    public static byte[] getSsaDialogueFormat() {
        return SSA_DIALOGUE_FORMAT;
    }

    private long scaleTimecodeToUs(long j) {
        if (this.mTimecodeScale == -9223372036854775807L) {
            Log.e(TAG, "Can't scale timecode prior to mTimecodeScale being set.");
        }
        return Util.scaleLargeTimestamp(j, this.mTimecodeScale, 1000);
    }

    private static void setSubtitleEndTime(String str, long j, byte[] bArr) {
        int i;
        byte[] bArr2;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -221151757:
                if (str.equals(CODEC_ID_SUBRIP)) {
                    c = 0;
                    break;
                }
                break;
            case -221151745:
                if (str.equals(CODEC_ID_SSA)) {
                    c = 1;
                    break;
                }
                break;
            case 249899204:
                if (str.equals(CODEC_ID_VTT)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                bArr2 = formatSubtitleTimecode(j, SUBRIP_TIMECODE_FORMAT, 1000);
                i = 19;
                break;
            case 1:
                bArr2 = formatSubtitleTimecode(j, SSA_TIMECODE_FORMAT, 10000);
                i = 21;
                break;
            case 2:
                bArr2 = formatSubtitleTimecode(j, VTT_TIMECODE_FORMAT, 1000);
                i = 25;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
    }

    private int writeSubtitleSampleData(ParsableByteArray parsableByteArray, byte[] bArr, byte[] bArr2, long j, Track track) {
        int length = bArr.length + bArr2.length;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        setSubtitleEndTime(track.mimeType.toUpperCase(), j, bArr3);
        parsableByteArray.reset(Arrays.copyOf(bArr3, length));
        parsableByteArray.setPosition(0);
        parsableByteArray.setLimit(length);
        return length;
    }

    public int writeSampleData(ParsableByteArray parsableByteArray, Track track, byte[] bArr, long j) {
        if (track.mimeType.toUpperCase().equals(CODEC_ID_SUBRIP)) {
            return writeSubtitleSampleData(parsableByteArray, SUBRIP_PREFIX, bArr, j, track);
        }
        if (track.mimeType.toUpperCase().equals(CODEC_ID_SSA)) {
            return writeSubtitleSampleData(parsableByteArray, SSA_PREFIX, bArr, j, track);
        }
        if (track.mimeType.toUpperCase().equals(CODEC_ID_VTT)) {
            return writeSubtitleSampleData(parsableByteArray, VTT_PREFIX, bArr, j, track);
        }
        return -1;
    }
}
