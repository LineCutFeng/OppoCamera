package com.oplus.tblplayer.ffmpeg;

import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.tbl.exoplayer2.ExoPlayerLibraryInfo;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.util.LibraryLoader;
import com.oplus.tblplayer.Constants;
import kotlin.text.Typography;

/* loaded from: classes10.dex */
public final class FfmpegLibrary {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final String AUDIO_APE = "audio/ape";
    static final String AUDIO_ATRAC3 = "audio/atrac3";
    static final String AUDIO_COOK = "audio/cook";
    static final String AUDIO_WMA1 = "audio/wmav1";
    static final String AUDIO_WMA2 = "audio/wmav2";
    static final String AUDIO_WMALOSSLESS = "audio/wmalossless";
    static final String AUDIO_WMAPRO = "audio/wmapro";
    private static final String MIME_TYPE_PREFIX_APPLICATION = "application/";
    private static final String MIME_TYPE_PREFIX_AUDIO = "audio/";
    private static final String MIME_TYPE_PREFIX_TEXT = "text/";
    private static final String MIME_TYPE_PREFIX_VIDEO = "video/";
    private static final String TAG = "FfmpegLibrary";
    private static final String VIDEO_FLV = "video/flv";
    private static final String VIDEO_MSMPEG4 = "video/msmpeg4";
    private static final String VIDEO_WMV1 = "video/wmv1";
    private static final String VIDEO_WMV2 = "video/wmv2";
    private static final String VIDEO_WMV3 = "video/wmv3";

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f16183a = 0;
    private static final LibraryLoader LOADER = new LibraryLoader("ffmpeg", "ffmpegJNI");
    private static final String[] containerWhiteList = {"aac", "aiff", "amr", "ape", "asf", "flac", "loas", Constants.BCP_VIDEO_CONTAINER_MIME, "mp3", "ogg", "rm", "wav"};

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.ffmpeg.tbl");
    }

    private FfmpegLibrary() {
    }

    private static boolean containerInWhiteList(String str) {
        if (str == null) {
            return true;
        }
        for (String str2 : containerWhiteList) {
            if (str2.compareTo(str) == 0) {
                return true;
            }
        }
        return false;
    }

    private static native String ffmpegGetVersion();

    private static native boolean ffmpegHasDecoder(String str);

    public static String getCodecName(String str) {
        if (str == null || str.equals("audio/x-unknown") || str.equals("video/x-unknown")) {
            return null;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c = 0;
                    break;
                }
                break;
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 1;
                    break;
                }
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 2;
                    break;
                }
                break;
            case -1662382439:
                if (str.equals("video/mpeg")) {
                    c = 3;
                    break;
                }
                break;
            case -1662095187:
                if (str.equals("video/webm")) {
                    c = 4;
                    break;
                }
                break;
            case -1662086939:
                if (str.equals(VIDEO_WMV1)) {
                    c = 5;
                    break;
                }
                break;
            case -1662086938:
                if (str.equals(VIDEO_WMV2)) {
                    c = 6;
                    break;
                }
                break;
            case -1662086937:
                if (str.equals(VIDEO_WMV3)) {
                    c = 7;
                    break;
                }
                break;
            case -1662078879:
                if (str.equals("video/wvc1")) {
                    c = '\b';
                    break;
                }
                break;
            case -1606874997:
                if (str.equals("audio/amr-wb")) {
                    c = '\t';
                    break;
                }
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    c = '\n';
                    break;
                }
                break;
            case -1003765268:
                if (str.equals("audio/vorbis")) {
                    c = 11;
                    break;
                }
                break;
            case -585720690:
                if (str.equals(AUDIO_WMA2)) {
                    c = '\f';
                    break;
                }
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    c = '\r';
                    break;
                }
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    c = 14;
                    break;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = 15;
                    break;
                }
                break;
            case 5751993:
                if (str.equals("video/mpeg2")) {
                    c = 16;
                    break;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c = 17;
                    break;
                }
                break;
            case 187078749:
                if (str.equals(AUDIO_APE)) {
                    c = 18;
                    break;
                }
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = 19;
                    break;
                }
                break;
            case 1326293973:
                if (str.equals(VIDEO_MSMPEG4)) {
                    c = 20;
                    break;
                }
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 21;
                    break;
                }
                break;
            case 1331841244:
                if (str.equals(VIDEO_FLV)) {
                    c = 22;
                    break;
                }
                break;
            case 1331848029:
                if (str.equals("video/mp4")) {
                    c = 23;
                    break;
                }
                break;
            case 1503095341:
                if (str.equals("audio/3gpp")) {
                    c = 24;
                    break;
                }
                break;
            case 1504470054:
                if (str.equals("audio/alac")) {
                    c = 25;
                    break;
                }
                break;
            case 1504532961:
                if (str.equals(AUDIO_COOK)) {
                    c = 26;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c = 27;
                    break;
                }
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    c = 28;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c = 29;
                    break;
                }
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c = 30;
                    break;
                }
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    c = TimeNerCollection.TIME_SPLIT_CHAR;
                    break;
                }
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    c = ' ';
                    break;
                }
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c = '!';
                    break;
                }
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = Typography.quote;
                    break;
                }
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    c = '#';
                    break;
                }
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    c = Typography.dollar;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 27:
                return "eac3";
            case 1:
                return "h263";
            case 2:
                return "hevc";
            case 3:
                return "mpegvideo";
            case 4:
            case '!':
                return "vp8";
            case 5:
                return "wmv1";
            case 6:
                return "wmv2";
            case 7:
                return "wmv3";
            case '\b':
                return "vc1";
            case '\t':
                return "amrwb";
            case '\n':
            case 31:
                return "dca";
            case 11:
                return "vorbis";
            case '\f':
                return "wmav2";
            case '\r':
            case 29:
                return "mp3";
            case 14:
                return "mp2";
            case 15:
                return "aac";
            case 16:
                return "mpeg2video";
            case 17:
                return "ac3";
            case 18:
                return "ape";
            case 19:
                return "mpeg4";
            case 20:
                return "msmpeg4";
            case 21:
                return "h264";
            case 22:
                return "flv";
            case 23:
                return "h264";
            case 24:
                return "amrnb";
            case 25:
                return "alac";
            case 26:
                return "cook";
            case 28:
                return "flac";
            case 30:
                return "opus";
            case ' ':
                return "truehd";
            case '\"':
                return "vp9";
            case '#':
                return "pcm_alaw";
            case '$':
                return "pcm_mulaw";
            default:
                return parseFfmpegCodecName(str);
        }
    }

    public static String getVersion() {
        if (isAvailable()) {
            return ffmpegGetVersion();
        }
        return null;
    }

    public static boolean isAvailable() {
        return LOADER.isAvailable();
    }

    private static String parseFfmpegCodecName(String str) {
        if (str.startsWith(MIME_TYPE_PREFIX_AUDIO)) {
            return str.substring(6);
        }
        if (str.startsWith(MIME_TYPE_PREFIX_VIDEO)) {
            return str.substring(6);
        }
        if (str.startsWith(MIME_TYPE_PREFIX_TEXT)) {
            return str.substring(5);
        }
        return null;
    }

    public static void setLibraries(String... strArr) {
        LOADER.setLibraries(strArr);
    }

    public static boolean supportsFormat(Format format) {
        String codecName;
        if (isAvailable() && (codecName = getCodecName(format.sampleMimeType)) != null && ffmpegHasDecoder(codecName)) {
            return true;
        }
        return false;
    }
}
