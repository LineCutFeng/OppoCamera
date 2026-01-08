package com.oplus.tblplayer.utils;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.zm7;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.tbl.exoplayer2.ExoPlaybackException;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.logger.Logger;
import java.lang.reflect.Field;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes8.dex */
public class LogUtil {
    private static final NumberFormat NUMBER_TIME_FORMAT;
    private static final SimpleDateFormat SIMPLE_DTAT_FORMAT;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ");
        SIMPLE_DTAT_FORMAT = simpleDateFormat;
        simpleDateFormat.setTimeZone(Calendar.getInstance().getTimeZone());
        NumberFormat instance = NumberFormat.getInstance(Locale.US);
        NUMBER_TIME_FORMAT = instance;
        instance.setMinimumFractionDigits(2);
        instance.setMaximumFractionDigits(2);
        instance.setGroupingUsed(false);
    }

    public static void d(@NonNull String str, String str2) {
        Logger.d(str, str2);
    }

    public static void dfmt(@NonNull String str, String str2, Object... objArr) {
        Logger.d(str, String.format(str2, objArr));
    }

    public static void e(@NonNull String str, String str2) {
        Logger.e(str, str2);
    }

    public static String getDateTimeString(long j) {
        if (j == -9223372036854775807L) {
            return Constants.STRING_VALUE_UNSET;
        }
        return SIMPLE_DTAT_FORMAT.format(Long.valueOf(j));
    }

    public static String getDecoderCountersString(DecoderCounters decoderCounters) {
        StringBuilder sb = new StringBuilder("decoderCountersToString: DecoderCounters[decoderInitCount = ");
        sb.append(decoderCounters.decoderInitCount);
        sb.append(", decoderReleaseCount = ");
        sb.append(decoderCounters.decoderReleaseCount);
        sb.append(", inputBufferCount = ");
        sb.append(decoderCounters.inputBufferCount);
        sb.append(", skippedInputBufferCount = ");
        sb.append(decoderCounters.skippedInputBufferCount);
        sb.append(", renderedOutputBufferCount = ");
        sb.append(decoderCounters.renderedOutputBufferCount);
        sb.append(", skippedOutputBufferCount = ");
        sb.append(decoderCounters.skippedOutputBufferCount);
        sb.append(", droppedBufferCount = ");
        sb.append(decoderCounters.droppedBufferCount);
        sb.append(", maxConsecutiveDroppedBufferCount = ");
        sb.append(decoderCounters.maxConsecutiveDroppedBufferCount);
        sb.append(", droppedToKeyframeCount = ");
        return cic.a(sb, decoderCounters.droppedToKeyframeCount, "]");
    }

    public static String getDiscontinuityReasonString(int i) {
        if (i == 0) {
            return "PERIOD_TRANSITION";
        }
        if (i == 1) {
            return "SEEK";
        }
        if (i == 2) {
            return "SEEK_ADJUSTMENT";
        }
        if (i == 3) {
            return "AD_INSERTION";
        }
        if (i != 4) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "INTERNAL";
    }

    public static String getErrorTypeString(@NonNull ExoPlaybackException exoPlaybackException) {
        int i = exoPlaybackException.type;
        if (i == 0) {
            return "Source";
        }
        if (i == 1) {
            return "Renderer";
        }
        if (i == 2) {
            return "Unexpected";
        }
        if (i != 3) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "Remote";
    }

    public static String getEventTimeString(AnalyticsListener.EventTime eventTime, long j) {
        String str = "window=" + eventTime.windowIndex;
        if (eventTime.mediaPeriodId != null) {
            StringBuilder b = zm7.b(str, ", period=");
            b.append(eventTime.timeline.getIndexOfPeriod(eventTime.mediaPeriodId.periodUid));
            str = b.toString();
            if (eventTime.mediaPeriodId.isAd()) {
                StringBuilder b2 = zm7.b(str, ", adGroup=");
                b2.append(eventTime.mediaPeriodId.adGroupIndex);
                StringBuilder b3 = zm7.b(b2.toString(), ", ad=");
                b3.append(eventTime.mediaPeriodId.adIndexInAdGroup);
                str = b3.toString();
            }
        }
        return "eventTime=" + getNumberTimeString(eventTime.realtimeMs - j) + ", mediaPos=" + getNumberTimeString(eventTime.currentPlaybackPositionMs) + ", " + str;
    }

    public static String getExoPlayerStateString(int i) {
        if (i == 1) {
            return "IDLE";
        }
        if (i == 2) {
            return "BUFFERING";
        }
        if (i == 3) {
            return "READY";
        }
        if (i != 4) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "ENDED";
    }

    public static String getExtractorTypeString(int i) {
        if (i == 0) {
            return "All Extractor";
        }
        if (i == 1) {
            return "Exo Extractor";
        }
        if (i == 2) {
            return "Ffmpeg Extractor";
        }
        if (i != 3) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "Ffmpeg Extractor Prefer";
    }

    public static String getLoadingStateString(int i) {
        if (i == 0) {
            return "LOADING_IDLE";
        }
        if (i == 1) {
            return "LOADING_STARTED";
        }
        if (i != 2) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "LOADING_COMPLETED";
    }

    public static String getNetworkTypeString(int i) {
        if (i == 2) {
            return "Wifi";
        }
        if (i != 5) {
            return Constants.STRING_VALUE_UNSET;
        }
        return EventRuleEntity.ACCEPT_NET_4G;
    }

    public static String getNumberTimeString(long j) {
        if (j == -9223372036854775807L) {
            return Constants.STRING_VALUE_UNSET;
        }
        return NUMBER_TIME_FORMAT.format((double) (((float) j) / 1000.0f));
    }

    public static String getPlayerStateString(int i) {
        if (i == 0) {
            return "Error";
        }
        if (i == 1) {
            return "Idle";
        }
        if (i == 2) {
            return "Initialized";
        }
        if (i == 4) {
            return "Preparing";
        }
        if (i == 8) {
            return "Prepared";
        }
        if (i == 16) {
            return "Started";
        }
        if (i == 32) {
            return "Paused";
        }
        if (i == 64) {
            return "Stopped";
        }
        if (i == 128) {
            return "Completed";
        }
        if (i != 256) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "End";
    }

    public static String getRendererTypeString(int i) {
        if (i == 0) {
            return "Auto Codec";
        }
        if (i == 1) {
            return "Media Codec";
        }
        if (i != 2) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "Ffmpeg Codec";
    }

    public static String getSeekModeString(int i) {
        if (i == 0) {
            return "Seek previous sync";
        }
        if (i == 1) {
            return "Seek next sync";
        }
        if (i == 2) {
            return "Seek closet sync";
        }
        if (i != 3) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "Seek closet";
    }

    public static String getStreamTypeString(int i) {
        if (i == 0) {
            return "VOICE_CALL";
        }
        if (i == 1) {
            return "SYSTEM";
        }
        if (i == 2) {
            return "RING";
        }
        if (i == 3) {
            return "MUSIC";
        }
        if (i == 4) {
            return "ALARM";
        }
        if (i == 5) {
            return "NOTIFICATION";
        }
        if (i != 8) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "DTMF";
    }

    public static String getTrackTypeString(int i) {
        if (i == 1) {
            return "Audio";
        }
        if (i == 2) {
            return "Video";
        }
        if (i != 3) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "Text";
    }

    public static String getVPPFilterFlags(int i) {
        if (i == 1) {
            return "Super-Resolution";
        }
        if (i != 2) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "Screen Image Engine";
    }

    public static String getVideoDropFramePolicyString(int i) {
        switch (i) {
            case 0:
                return "NONE";
            case 1:
                return "FORCE_24FPS";
            case 2:
                return "FORCE_30FPS";
            case 3:
                return "FORCE_HALF_FPS";
            case 4:
                return "FORCE_60FPS";
            case 5:
                return "FORCE_90FPS";
            case 6:
                return "FORCE_120FPS";
            default:
                return Constants.STRING_VALUE_UNSET;
        }
    }

    public static String getVideoScalingModeString(int i) {
        if (i == 1) {
            return "SCALE_TO_FIT";
        }
        if (i != 2) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "SCALE_TO_FIT_WITH_CROPPING";
    }

    public static void i(String str, String str2) {
        Logger.i(str, str2);
    }

    public static void printPlatformBuildInfo() {
        Field[] declaredFields = Build.class.getDeclaredFields();
        for (Field field : declaredFields) {
            String name = field.getName();
            try {
                boolean isAccessible = field.isAccessible();
                field.setAccessible(true);
                Log.d("BuildInfo", name + ": " + field.get(Build.class));
                field.setAccessible(isAccessible);
            } catch (IllegalAccessException | IllegalArgumentException e) {
                df1.a(e, new StringBuilder("printPlatformBuildInfo: "), "BuildInfo");
            }
        }
    }

    public static void w(String str, String str2) {
        Logger.w(str, str2);
    }

    public static void d(@NonNull String str, String str2, Throwable th) {
        Logger.d(str, str2, th);
    }

    public static void e(@NonNull String str, String str2, Throwable th) {
        Logger.e(str, str2, th);
    }

    public static void i(String str, String str2, Throwable th) {
        Logger.i(str, str2, th);
    }

    public static void w(String str, String str2, Throwable th) {
        Logger.w(str, str2, th);
    }
}
