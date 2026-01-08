package com.oplus.tblplayer.ffmpeg;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.l73;
import com.oplus.aiunit.vision.onb;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.ParserException;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecUtil;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbl.exoplayer2.util.ParsableByteArray;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.logger.Logger;
import com.oplus.tblplayer.utils.ByteUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class FfmpegUtil {
    private static final int AV_SAMPLE_FMT_FLT = 3;
    private static final int AV_SAMPLE_FMT_NONE = -1;
    private static final int AV_SAMPLE_FMT_S16 = 1;
    private static final int AV_SAMPLE_FMT_U8 = 0;
    public static final boolean DEBUG = false;
    public static final String PCM_24BIT = "pcm_s24le";
    public static final String PCM_32BIT = "pcm_s32le";
    private static final String TAG = "FfmpegUtil";

    public static Format convertDolbyVisionFormat(Format format) {
        Pair<Integer, Integer> codecProfileAndLevel;
        if (format == null || !"video/dolby-vision".equals(format.sampleMimeType) || (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) == null) {
            return format;
        }
        int intValue = ((Integer) codecProfileAndLevel.first).intValue();
        if (intValue == 4 || intValue == 8 || intValue == 16 || intValue == 32 || intValue == 64 || intValue == 128 || intValue == 256) {
            return format.buildUpon().setSampleMimeType("video/hevc").setCodecs(null).build();
        }
        if (intValue == 1 || intValue == 2 || intValue == 512) {
            return format.buildUpon().setSampleMimeType("video/avc").setCodecs(null).build();
        }
        return format;
    }

    public static byte[] convertListToByteArray(List<byte[]> list) {
        int i = 0;
        for (byte[] bArr : list) {
            i += bArr.length;
        }
        byte[] bArr2 = new byte[i];
        int i2 = 0;
        for (byte[] bArr3 : list) {
            System.arraycopy(bArr3, 0, bArr2, i2, bArr3.length);
            i2 += bArr3.length;
        }
        return bArr2;
    }

    public static void d(@NonNull String str, String str2) {
    }

    public static void e(@NonNull String str, String str2) {
        Logger.e(str, str2);
    }

    public static byte[] getFfmpegCodecParametersData(Format format) {
        if (!isFfmpegExtractor(format) || !hasFfmpegCodecParameters(format)) {
            return null;
        }
        return (byte[]) l73.a(format.initializationData, -1);
    }

    public static byte[] getFfmpegExtraData(Format format) {
        if (format != null && !format.initializationData.isEmpty()) {
            int size = format.initializationData.size();
            if (isFfmpegExtractor(format)) {
                if (isFfmpegExtraDataEmpty(format)) {
                    return null;
                }
                size--;
            }
            if (size == 1) {
                return format.initializationData.get(0);
            }
            if (size == 2) {
                byte[] bArr = format.initializationData.get(0);
                byte[] bArr2 = format.initializationData.get(1);
                byte[] bArr3 = new byte[bArr.length + bArr2.length + 6];
                bArr3[0] = (byte) (bArr.length >> 8);
                bArr3[1] = (byte) (bArr.length & 255);
                System.arraycopy(bArr, 0, bArr3, 2, bArr.length);
                bArr3[bArr.length + 2] = 0;
                bArr3[bArr.length + 3] = 0;
                bArr3[bArr.length + 4] = (byte) (bArr2.length >> 8);
                bArr3[bArr.length + 5] = (byte) (bArr2.length & 255);
                System.arraycopy(bArr2, 0, bArr3, bArr.length + 6, bArr2.length);
                return bArr3;
            } else if (size == 3 && format.sampleMimeType.equals("audio/opus")) {
                return format.initializationData.get(0);
            }
        }
        return null;
    }

    public static String getSeekWhenceString(int i) {
        if (i == 0) {
            return "SEEK_SET";
        }
        if (i == 1) {
            return "SEEK_CUR";
        }
        if (i == 2) {
            return "SEEK_END";
        }
        if (i != 65536) {
            return "unknown whence";
        }
        return "AVSEEK_SIZE";
    }

    public static String getTrackTypeString(int i) {
        if (i == 0) {
            return "default";
        }
        if (i == 1) {
            return "audio";
        }
        if (i == 2) {
            return "video";
        }
        if (i == 3) {
            return "text";
        }
        if (i == 5) {
            return TtmlNode.TAG_METADATA;
        }
        if (i == 6) {
            return "camera motion";
        }
        if (i == 7) {
            return "none";
        }
        if (i >= 10000) {
            return onb.a("custom (", i, ")");
        }
        return Constants.STRING_VALUE_UNSET;
    }

    public static Object getVideoOutPutModeString(int i) {
        if (i == -1) {
            return "NONE";
        }
        if (i == 0) {
            return "YUV";
        }
        if (i != 1) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "SURFACE_YUV";
    }

    public static String getVideoSoftRenderModeString(int i) {
        if (i == 0) {
            return "SURFACE";
        }
        if (i == 1) {
            return "OPENGL";
        }
        if (i != 2) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "SURFACE_LEGACY";
    }

    public static boolean hasFfmpegCodecParameters(Format format) {
        List<byte[]> list;
        if (!isFfmpegExtractor(format) || (list = format.initializationData) == null || list.size() <= 0) {
            return false;
        }
        return true;
    }

    public static void i(String str, String str2) {
        Logger.i(str, str2);
    }

    public static void ifmt(@NonNull String str, String str2, Object... objArr) {
        Logger.i(str, String.format(str2, objArr));
    }

    public static boolean isFfmpegExtraDataEmpty(Format format) {
        if (!hasFfmpegCodecParameters(format) || format.initializationData.size() != 1) {
            return false;
        }
        return true;
    }

    public static boolean isFfmpegExtractor(Format format) {
        String str;
        if (format == null || (str = format.label) == null || !str.contains("FfmpegExtractor")) {
            return false;
        }
        return true;
    }

    public static boolean isVideoPixelFormatHwNotSupported(Format format) {
        String str;
        if (format == null || (str = format.label) == null || !str.contains("VideoPixelFormatHwNotSupported")) {
            return false;
        }
        return true;
    }

    public static boolean isVorbisTrack(Track track) {
        if (track == null || track.getType() != 1 || !track.getMimeType().equals("audio/vorbis")) {
            return false;
        }
        return true;
    }

    public static Format maybeRemoveFfmpegCodecParameters(Format format) {
        if (!isFfmpegExtractor(format) || !hasFfmpegCodecParameters(format)) {
            return format;
        }
        ArrayList arrayList = new ArrayList(format.initializationData);
        arrayList.remove(format.initializationData.size() - 1);
        return format.buildUpon().setInitializationData(arrayList).build();
    }

    public static List<byte[]> parseVorbisConfiguration(byte[] bArr) {
        byte b;
        byte b2;
        try {
            if (bArr[0] == 2) {
                int i = 0;
                int i2 = 1;
                while (true) {
                    b = bArr[i2];
                    if (b != -1) {
                        break;
                    }
                    i += 255;
                    i2++;
                }
                int i3 = i2 + 1;
                int i4 = i + b;
                int i5 = 0;
                while (true) {
                    b2 = bArr[i3];
                    if (b2 != -1) {
                        break;
                    }
                    i5 += 255;
                    i3++;
                }
                int i6 = i3 + 1;
                int i7 = i5 + b2;
                if (bArr[i6] == 1) {
                    byte[] bArr2 = new byte[i4];
                    System.arraycopy(bArr, i6, bArr2, 0, i4);
                    int i8 = i6 + i4;
                    if (bArr[i8] == 3) {
                        int i9 = i8 + i7;
                        if (bArr[i9] == 5) {
                            byte[] bArr3 = new byte[bArr.length - i9];
                            System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(bArr2);
                            arrayList.add(bArr3);
                            return arrayList;
                        }
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    throw new ParserException("Error parsing vorbis codec private");
                }
                throw new ParserException("Error parsing vorbis codec private");
            }
            throw new ParserException("Error parsing vorbis codec private");
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ParserException("Error parsing vorbis codec private");
        }
    }

    public static final int pcmEncodingToAVSampleFormat(int i) {
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        if (i != 4) {
            return -1;
        }
        return 3;
    }

    public static void printExtraData(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            i(TAG, ByteUtil.toHexArrayString(bArr, 0, bArr.length));
        }
    }

    public static boolean shouldRequireConvert2AnnexB(Track track) {
        int i;
        if (track == null || track.getType() != 2 || ((!track.getMimeType().equals("video/hevc") && !track.getMimeType().equals("video/avc")) || ((i = track.nalUnitLengthFieldLength) != 3 && i != 4))) {
            return false;
        }
        return true;
    }

    public static boolean shouldRequireParseConfiguration(ParsableByteArray parsableByteArray) {
        boolean z;
        try {
            if (parsableByteArray.limit() > 0) {
                z = true;
                if (parsableByteArray.readUnsignedByte() != 1) {
                    if (parsableByteArray.readUnsignedByte() == 1) {
                    }
                }
                parsableByteArray.setPosition(0);
                return z;
            }
            z = false;
            parsableByteArray.setPosition(0);
            return z;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error reading form bytes.", e);
        }
    }

    public static void d(@NonNull String str, String str2, Throwable th) {
    }

    public static void e(@NonNull String str, String str2, Throwable th) {
        Logger.e(str, str2, th);
    }

    public static void i(String str, String str2, Throwable th) {
        Logger.i(str, str2, th);
    }

    public static void dfmt(@NonNull String str, String str2, Object... objArr) {
    }
}
