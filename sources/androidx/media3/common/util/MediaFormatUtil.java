package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.media.MediaFormat;
import androidx.annotation.Nullable;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import com.oplus.aiunit.vision.bic;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

@UnstableApi
/* loaded from: classes.dex */
public final class MediaFormatUtil {
    public static final String KEY_MAX_BIT_RATE = "max-bitrate";
    public static final String KEY_PCM_ENCODING_EXTENDED = "exo-pcm-encoding-int";
    public static final String KEY_PIXEL_WIDTH_HEIGHT_RATIO_FLOAT = "exo-pixel-width-height-ratio-float";
    private static final int MAX_POWER_OF_TWO_INT = 1073741824;

    private MediaFormatUtil() {
    }

    @SuppressLint({"InlinedApi"})
    public static MediaFormat createMediaFormatFromFormat(Format format) {
        MediaFormat mediaFormat = new MediaFormat();
        maybeSetInteger(mediaFormat, "bitrate", format.bitrate);
        maybeSetInteger(mediaFormat, "max-bitrate", format.peakBitrate);
        maybeSetInteger(mediaFormat, IMediaFormat.KEY_CHANNEL_COUNT, format.channelCount);
        maybeSetColorInfo(mediaFormat, format.colorInfo);
        maybeSetString(mediaFormat, IMediaFormat.KEY_MIME, format.sampleMimeType);
        maybeSetString(mediaFormat, "codecs-string", format.codecs);
        maybeSetFloat(mediaFormat, IMediaFormat.KEY_FRAME_RATE, format.frameRate);
        maybeSetInteger(mediaFormat, "width", format.width);
        maybeSetInteger(mediaFormat, "height", format.height);
        setCsdBuffers(mediaFormat, format.initializationData);
        maybeSetPcmEncoding(mediaFormat, format.pcmEncoding);
        maybeSetString(mediaFormat, "language", format.language);
        maybeSetInteger(mediaFormat, IMediaFormat.KEY_MAX_INPUT_SIZE, format.maxInputSize);
        maybeSetInteger(mediaFormat, IMediaFormat.KEY_SAMPLE_RATE, format.sampleRate);
        maybeSetInteger(mediaFormat, "caption-service-number", format.accessibilityChannel);
        mediaFormat.setInteger(IMediaFormat.KEY_ROTATION, format.rotationDegrees);
        int i = format.selectionFlags;
        setBooleanAsInt(mediaFormat, IMediaFormat.KEY_IS_AUTOSELECT, i & 4);
        setBooleanAsInt(mediaFormat, IMediaFormat.KEY_IS_DEFAULT, i & 1);
        setBooleanAsInt(mediaFormat, IMediaFormat.KEY_IS_FORCED_SUBTITLE, i & 2);
        mediaFormat.setInteger("encoder-delay", format.encoderDelay);
        mediaFormat.setInteger("encoder-padding", format.encoderPadding);
        maybeSetPixelAspectRatio(mediaFormat, format.pixelWidthHeightRatio);
        return mediaFormat;
    }

    public static byte[] getArray(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    @Nullable
    public static ColorInfo getColorInfo(MediaFormat mediaFormat) {
        byte[] bArr;
        if (Util.SDK_INT < 29) {
            return null;
        }
        int integer = mediaFormat.getInteger(IMediaFormat.KEY_COLOR_STANDARD, -1);
        int integer2 = mediaFormat.getInteger(IMediaFormat.KEY_COLOR_RANGE, -1);
        int integer3 = mediaFormat.getInteger(IMediaFormat.KEY_COLOR_TRANSFER, -1);
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer(IMediaFormat.KEY_HDR_STATIC_INFO);
        if (byteBuffer != null) {
            bArr = getArray(byteBuffer);
        } else {
            bArr = null;
        }
        if (!isValidColorSpace(integer)) {
            integer = -1;
        }
        if (!isValidColorRange(integer2)) {
            integer2 = -1;
        }
        if (!isValidColorTransfer(integer3)) {
            integer3 = -1;
        }
        if (integer == -1 && integer2 == -1 && integer3 == -1 && bArr == null) {
            return null;
        }
        return new ColorInfo(integer, integer2, integer3, bArr);
    }

    private static boolean isValidColorRange(int i) {
        if (i == 2 || i == 1 || i == -1) {
            return true;
        }
        return false;
    }

    private static boolean isValidColorSpace(int i) {
        if (i == 2 || i == 1 || i == 6 || i == -1) {
            return true;
        }
        return false;
    }

    private static boolean isValidColorTransfer(int i) {
        if (i == 3 || i == 6 || i == 7 || i == -1) {
            return true;
        }
        return false;
    }

    public static void maybeSetByteBuffer(MediaFormat mediaFormat, String str, @Nullable byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void maybeSetColorInfo(MediaFormat mediaFormat, @Nullable ColorInfo colorInfo) {
        if (colorInfo != null) {
            maybeSetInteger(mediaFormat, IMediaFormat.KEY_COLOR_TRANSFER, colorInfo.colorTransfer);
            maybeSetInteger(mediaFormat, IMediaFormat.KEY_COLOR_STANDARD, colorInfo.colorSpace);
            maybeSetInteger(mediaFormat, IMediaFormat.KEY_COLOR_RANGE, colorInfo.colorRange);
            maybeSetByteBuffer(mediaFormat, IMediaFormat.KEY_HDR_STATIC_INFO, colorInfo.hdrStaticInfo);
        }
    }

    public static void maybeSetFloat(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    public static void maybeSetInteger(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    @SuppressLint({"InlinedApi"})
    private static void maybeSetPcmEncoding(MediaFormat mediaFormat, int i) {
        int i2;
        if (i != -1) {
            maybeSetInteger(mediaFormat, KEY_PCM_ENCODING_EXTENDED, i);
            if (i == 0) {
                i2 = 0;
            } else if (i == 536870912) {
                i2 = 21;
            } else if (i != 805306368) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        i2 = 4;
                        if (i != 4) {
                            return;
                        }
                    }
                }
            } else {
                i2 = 22;
            }
            mediaFormat.setInteger(IMediaFormat.KEY_PCM_ENCODING, i2);
        }
    }

    @SuppressLint({"InlinedApi"})
    private static void maybeSetPixelAspectRatio(MediaFormat mediaFormat, float f) {
        int i;
        mediaFormat.setFloat(KEY_PIXEL_WIDTH_HEIGHT_RATIO_FLOAT, f);
        int i2 = 1073741824;
        if (f < 1.0f) {
            i2 = (int) (f * ((float) 1073741824));
            i = 1073741824;
        } else if (f > 1.0f) {
            i = (int) (((float) 1073741824) / f);
        } else {
            i2 = 1;
            i = 1;
        }
        mediaFormat.setInteger("sar-width", i2);
        mediaFormat.setInteger("sar-height", i);
    }

    public static void maybeSetString(MediaFormat mediaFormat, String str, @Nullable String str2) {
        if (str2 != null) {
            mediaFormat.setString(str, str2);
        }
    }

    private static void setBooleanAsInt(MediaFormat mediaFormat, String str, int i) {
        int i2;
        if (i != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        mediaFormat.setInteger(str, i2);
    }

    public static void setCsdBuffers(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(bic.a("csd-", i), ByteBuffer.wrap(list.get(i)));
        }
    }
}
