package com.oplus.tblplayer.utils;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.config.Globals;
import com.oplus.tblplayer.ffmpeg.FfmpegLibrary;
import com.oplus.tblplayer.misc.DeviceModelDetection;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes8.dex */
public class FormatUtil {
    private static final String TAG = "FormatUtil";

    private FormatUtil() {
    }

    public static Format copy(Format format, boolean z) {
        try {
            Constructor declaredConstructor = Format.Builder.class.getDeclaredConstructor(Format.class);
            AssertUtil.checkNotNull(declaredConstructor);
            declaredConstructor.setAccessible(true);
            Format.Builder builder = (Format.Builder) declaredConstructor.newInstance(format);
            if (z) {
                int i = format.encoderDelay;
                if (i == 0) {
                    i = 2048;
                }
                LogUtil.d(TAG, "newEncoderDelay " + i);
                builder.setEncoderDelay(i);
            }
            AssertUtil.checkNotNull(builder);
            return builder.build();
        } catch (Exception e) {
            throw new IllegalStateException("Error in instantiating bcap extension", e);
        }
    }

    public static int getFormatTagForSpecialVideo(Format format) {
        String str;
        if (format == null || (str = format.label) == null) {
            return 0;
        }
        if (str.contains("binaural")) {
            return 1;
        }
        if (format.label.contains("bcap2")) {
            return 2;
        }
        return 0;
    }

    public static String getMimeTypeWithMediaExtractor(@NonNull Uri uri, int i) {
        MediaExtractor mediaExtractor;
        try {
            mediaExtractor = new MediaExtractor();
            if (!"content".equals(uri.getScheme())) {
                mediaExtractor.setDataSource(uri.getPath());
            } else if (Globals.getApplicationContext() != null) {
                mediaExtractor.setDataSource(Globals.getApplicationContext(), uri, (Map<String, String>) null);
            } else {
                throw new IOException("The global context is null.");
            }
            return mediaExtractor.getTrackFormat(i).getString(IMediaFormat.KEY_MIME);
        } catch (IOException e) {
            LogUtil.e(TAG, "Use MediaExtractor parse binaural failed." + e.getMessage());
            return null;
        } finally {
            mediaExtractor.release();
        }
    }

    public static String getMimeTypeWithMediaRetriever(@NonNull Uri uri) {
        MediaMetadataRetriever mediaMetadataRetriever;
        try {
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                if (!"content".equals(uri.getScheme())) {
                    mediaMetadataRetriever.setDataSource(uri.getPath());
                } else if (Globals.getApplicationContext() != null) {
                    mediaMetadataRetriever.setDataSource(Globals.getApplicationContext(), uri);
                } else {
                    throw new IOException("The global context is null.");
                }
                String extractMetadata = mediaMetadataRetriever.extractMetadata(7);
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException e) {
                    LogUtil.e(TAG, "Release MediaRetriever failed. " + e.getMessage());
                }
                return extractMetadata;
            } catch (Exception e2) {
                LogUtil.e(TAG, "Use MediaRetriever parse binaural failed. " + e2.getMessage());
                try {
                    mediaMetadataRetriever.release();
                    return null;
                } catch (IOException e3) {
                    LogUtil.e(TAG, "Release MediaRetriever failed. " + e3.getMessage());
                    return null;
                }
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e4) {
                LogUtil.e(TAG, "Release MediaRetriever failed. " + e4.getMessage());
            }
            throw th;
        }
    }

    public static boolean hasFfmpegCodecParameters(Format format) {
        if (!isFfmpegExtractor(format) || format.initializationData.size() <= 0) {
            return false;
        }
        return true;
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

    public static boolean isFfmpegNativeLibraryAvailable() {
        try {
            Boolean bool = Boolean.TRUE;
            int i = FfmpegLibrary.f16183a;
            return bool.equals(FfmpegLibrary.class.getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating ffmpeg extension", e);
        }
    }

    public static boolean isHDR(ColorInfo colorInfo) {
        int i;
        if (colorInfo == null || ((i = colorInfo.colorTransfer) != 6 && i != 7)) {
            return false;
        }
        return true;
    }

    public static boolean isNeedNotifyErrorWithDolbyVideos(Format format) {
        String str;
        if (format == null || (str = format.sampleMimeType) == null || !str.equals("video/dolby-vision") || !DeviceModelDetection.deviceNeedNotifyErrorWithDolbyVideosWorkaround()) {
            return false;
        }
        return true;
    }

    public static boolean isSpecialVideoCodec(Format format) {
        String str;
        if (format == null || (str = format.label) == null || !str.contains("specialVideoCodec")) {
            return false;
        }
        return true;
    }

    public static boolean isUnSupportBrand(Format format) {
        String str;
        if (format == null || (str = format.label) == null || !str.contains(Constants.UNSUPPORTED_AVC1_BRAND_LABEL)) {
            return false;
        }
        return true;
    }

    public static boolean isUnsupportedDolbyVisionProfile(Format format) {
        String str;
        if (format == null || (str = format.label) == null || !str.contains(Constants.UNSUPPORTED_DOLBY_VISION_PROFILE_LABEL)) {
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

    public static Format maybeRemoveFfmpegCodecParameters(Format format) {
        if (!hasFfmpegCodecParameters(format)) {
            return format;
        }
        ArrayList arrayList = new ArrayList(format.initializationData);
        arrayList.remove(format.initializationData.size() - 1);
        return format.buildUpon().setInitializationData(arrayList).build();
    }
}
