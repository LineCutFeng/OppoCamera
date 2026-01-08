package co.polarr.processing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import co.polarr.processing.a.b;
import co.polarr.processing.a.c;
import com.android.providers.downloads.Downloads;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.baidu.platform.comapi.UIMsg;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.framework.abilities.scan.memories.FeatureResult;
import com.oplus.sharealbum.net.ConnectServerException;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.oplus.tblplayer.monitor.ErrorCode;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import com.tzutalin.dlib.VisionDetRet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class d {
    private static final int averageWindow = 4;
    private static final float gammaLine = 0.6666667f;
    private static final float gammaPoint = 0.33333334f;
    private static final int heightHashDs = 10;
    private static final int numHashDs = 64;
    private static final int numHashHistogram = 64;
    private static final int sampleStepAggressive = 4;
    private static final int sampleStepDefault = 4;
    private static final float sigmaD2Center = 2.5f;
    private static final float targetMaxMinusMin = 0.2f;
    private static final float thresholdGrayYUV = 0.01f;
    private static final float thresholdStdRGB = 0.1f;
    private static final boolean toDetectFace = true;
    private static final boolean toEstimateSharpness = true;
    private static final boolean toLog = false;
    private static final boolean toLogFeature = false;
    private static final boolean toNormalizeExposure = true;
    private static final boolean toNormalizeSaturation = false;
    private static final boolean toShowDetection = true;
    private static final float wRT = 0.14285715f;
    private static final float wSZ = 0.08f;
    private static final float wVB = 0.71428573f;
    private static final float w_DA = 0.14285715f;
    private static final int widthHashDs = 10;

    /* renamed from: a  reason: collision with root package name */
    private static final double[][] f391a = {new double[]{-1.0d, -1.0d, -1.0d}, new double[]{-1.0d, 8.0d, -1.0d}, new double[]{-1.0d, -1.0d, -1.0d}};
    private static final float[] b = {0.03f, 0.03f, 0.03f, 0.03f, 0.03f, 0.03f, 0.07f, 0.05f, 0.07f, 0.03f, 0.03f, 0.05f, 0.12f, 0.07f, 0.03f, 0.03f, 0.07f, 0.05f, 0.07f, 0.03f, 0.03f, 0.03f, 0.03f, 0.03f, 0.03f};
    private static final float[] c = {0.4124564f, 0.3575761f, 0.1804375f, 0.2126729f, 0.7151522f, 0.072175f, 0.0193339f, 0.119192f, 0.9503041f};
    private static final float[] d = {0.5293459f, 0.3300728f, 0.14058131f, 0.09837433f, 0.873461f, 0.028164653f, 0.016883217f, 0.11767247f, 0.8654443f};
    private static final float[] e = {0.242655f, 0.755158f, 0.002187f};
    private static final float[] f = {0.298839f, 0.586811f, 0.11435f};
    private static final float[] g = {0.968774f, 1.0f, 1.121774f};
    private static final float[] h = {1.009802f, 1.0f, 0.644496f};
    private static final float[] i = {0.995451f, 1.0f, 1.886109f};
    private static final float[] j = {0.8951f, 0.2664f, -0.1614f, -0.7502f, 1.7135f, 0.0367f, 0.0389f, -0.0685f, 1.0296f};
    private static final byte[] k = {0, 0, 0, 0};
    private static final float[] l = {0.00396972f, 0.00570763f, 0.00709698f, 0.00763155f, 0.00709698f, 0.00709698f, 0.00763155f, 0.00709698f, 0.00570763f, 0.00396972f, 0.00570763f, 0.00820639f, 0.01020398f, 0.01097258f, 0.01020398f, 0.01020398f, 0.01097258f, 0.01020398f, 0.00820639f, 0.00570763f, 0.00709698f, 0.01020398f, 0.01268782f, 0.01364351f, 0.01268782f, 0.01268782f, 0.01364351f, 0.01268782f, 0.01020398f, 0.00709698f, 0.00763155f, 0.01097258f, 0.01364351f, 0.01467119f, 0.01364351f, 0.01364351f, 0.01467119f, 0.01364351f, 0.01097258f, 0.00763155f, 0.00709698f, 0.01020398f, 0.01268782f, 0.01364351f, 0.01268782f, 0.01268782f, 0.01364351f, 0.01268782f, 0.01020398f, 0.00709698f, 0.00709698f, 0.01020398f, 0.01268782f, 0.01364351f, 0.01268782f, 0.01268782f, 0.01364351f, 0.01268782f, 0.01020398f, 0.00709698f, 0.00763155f, 0.01097258f, 0.01364351f, 0.01467119f, 0.01364351f, 0.01364351f, 0.01467119f, 0.01364351f, 0.01097258f, 0.00763155f, 0.00709698f, 0.01020398f, 0.01268782f, 0.01364351f, 0.01268782f, 0.01268782f, 0.01364351f, 0.01268782f, 0.01020398f, 0.00709698f, 0.00570763f, 0.00820639f, 0.01020398f, 0.01097258f, 0.01020398f, 0.01020398f, 0.01097258f, 0.01020398f, 0.00820639f, 0.00570763f, 0.00396972f, 0.00570763f, 0.00709698f, 0.00763155f, 0.00709698f, 0.00709698f, 0.00763155f, 0.00709698f, 0.00570763f, 0.00396972f};
    private static final float[] m = {0.00567297f, 0.00815654f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.00815654f, 0.00567297f, 0.00815654f, 0.00815654f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.00815654f, 0.00815654f, 0.010142f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.010142f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.010142f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.010142f, 0.010142f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.010142f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.01090593f, 0.010142f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.010142f, 0.00815654f, 0.00815654f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.00815654f, 0.00815654f, 0.00567297f, 0.00815654f, 0.010142f, 0.01090593f, 0.010142f, 0.010142f, 0.01090593f, 0.010142f, 0.00815654f, 0.00567297f};
    private static final float[] n = {0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.00638321f, 0.00638321f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.00638321f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.00638321f, 0.00638321f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.00638321f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f, 0.01100482f, 0.01141176f, 0.01100482f, 0.00986903f, 0.0082305f, 0.00638321f, 0.00638321f, 0.0082305f, 0.00986903f, 0.01100482f, 0.01141176f};
    private static final float[] o = {-0.5f, -0.5f, -0.5f, -0.5f, -0.5f, -0.5f, -0.5f, -0.5f, -0.5f, -0.5f, -0.3888889f, -0.3888889f, -0.3888889f, -0.3888889f, -0.3888889f, -0.3888889f, -0.3888889f, -0.3888889f, -0.3888889f, -0.3888889f, -0.2777778f, -0.2777778f, -0.2777778f, -0.2777778f, -0.2777778f, -0.2777778f, -0.2777778f, -0.2777778f, -0.2777778f, -0.2777778f, -0.16666667f, -0.16666667f, -0.16666667f, -0.16666667f, -0.16666667f, -0.16666667f, -0.16666667f, -0.16666667f, -0.16666667f, -0.16666667f, -0.055555556f, -0.055555556f, -0.055555556f, -0.055555556f, -0.055555556f, -0.055555556f, -0.055555556f, -0.055555556f, -0.055555556f, -0.055555556f, 0.055555556f, 0.055555556f, 0.055555556f, 0.055555556f, 0.055555556f, 0.055555556f, 0.055555556f, 0.055555556f, 0.055555556f, 0.055555556f, 0.16666667f, 0.16666667f, 0.16666667f, 0.16666667f, 0.16666667f, 0.16666667f, 0.16666667f, 0.16666667f, 0.16666667f, 0.16666667f, 0.2777778f, 0.2777778f, 0.2777778f, 0.2777778f, 0.2777778f, 0.2777778f, 0.2777778f, 0.2777778f, 0.2777778f, 0.2777778f, 0.3888889f, 0.3888889f, 0.3888889f, 0.3888889f, 0.3888889f, 0.3888889f, 0.3888889f, 0.3888889f, 0.3888889f, 0.3888889f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f};
    private static final float[] p = {-0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f, -0.5f, -0.3888889f, -0.2777778f, -0.16666667f, -0.055555556f, 0.055555556f, 0.16666667f, 0.2777778f, 0.3888889f, 0.5f};
    private static final int[] q = {833, 488, -258, -343, -580, -686, -41, 50, 881, 27, 653, 999, -583, Constant.CODE_POWER_SAVE_MODEL_ERROR, 658, -527, -268, -965, -295, ErrorCode.REASON_DS_HTTP_INVALID_CONTENT, 835, -478, -85, 254, -734, Downloads.Impl.STATUS_PAUSED_BY_APP, 422, -482, -749, -892, 861, Const.CODE_INVALID_INPUT_MAP, 785, -152, -674, 590, 5, -327, -530, -57, UIMsg.MsgDefine.MSG_USERINFO_SECURE, -305, 661, -943, 317, 728, -444, -667, -82, ArcSpotlightOffscreen.ASVL_PAF_RGB32_R8G8B8A8, -45, -709, -777, 703, -390, -115, 236, 99, -453, -140, -508, 653, 480, 615, AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP, -788, -586, Downloads.Impl.STATUS_PENDING, 867, 700, -891, 616, -234, -973, 847, 121, 562, 17, -793, 618, 635, 23, 486, -594, 795, 223, 590, -649, 927, -431, 177, com.oplus.tbluniformeditor.plugins.transform.Const.TRANSFORM_CODE_INPUT_MAP_INDEX_INVALID, 158, 85, -407, -470, 732, -65, -194, ModuleType.TYPE_LAUNCHER, -182, 852, 501, 427, EventType.SCENE_MODE_DOWNLOAD, 275, -514, 526, -608, -460, -451, -345, -138, -349, 457, UIMsg.MsgDefine.MSG_MSG_CENTER, -796, 552, -897, -259, -99, -210, EventType.SCENE_MODE_VIDEO, 267, -621, -49, 989, 863, 518, 100, 482, 787, -61, 959, 837, 930, 17, 379, -65, 861, 608, 648, -721, Downloads.Impl.STATUS_UNKNOWN_ERROR, Const.CODE_INVALID_INPUT_MAP_HEIGHT, -308, -681, 896, -921, -408, 985, -17, -919, 281, -150, 563, 702, -775, 654, -296, 473, -290, 940, 402, 44, -671, -847, 177, 416, -358, TypedValues.CycleType.TYPE_WAVE_OFFSET, 835, 757, -167, 451, 501, -585, Downloads.Impl.STATUS_UNHANDLED_REDIRECT, 835, -982, -321, 934, -298, -466, -625, 657, com.oplus.tbluniformeditor.plugins.aiwatermark.constvalue.Constant.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, 600, 3, 5, 746, -212, -306, -641, -375, 42, 797, -756, -63, 563, 522, 519, -172, -418, 891, -71, 46, -696, 51, Constant.CODE_POWER_SAVE_MODEL_ERROR, 862, -468, -484, -698, -561, 600, 574, -58, -388, -79, -280, 874, -448, 622, 318, 891, -727, -941, com.oplus.tbluniformeditor.plugins.aiwatermark.constvalue.Constant.CODE_INVALID_INPUT_MAP_WIDTH, 97, -469, 804, -277, -242, AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL, 259, -462, -960, 454, 450, Constant.CODE_EXECUTE_CANCELED, -92, Const.CODE_INVALID_INPUT_MAP_COUNT, 925, -543, 852, 906, 370, 729, -638, -384, 857, -482, 806, -465, -291, -420, 304, 928, 452, -752, -272, 609, -27, -708, -502, Constant.CODE_COMPLETE_RESULT_NULL, com.oplus.tbluniformeditor.plugins.aiwatermark.constvalue.Constant.CODE_INVALID_INPUT_MAP, 411, 821, -357, -400, ErrorCode.REASON_DS_HTTP_INVALID_CONTENT, 748, -902, 981, -608, 387, 892, -359, 359, -458, -215, 799, 263, -922, Constant.CODE_LOW_MEMORY_ERROR, -869, 297, com.oplus.tbluniformeditor.plugins.transform.Const.TRANSFORM_CODE_OUTPUT_MAP_HEIGHT_INVALID, -617, 504, -32, -458, -754, -969, -634, -871, -794, -980, -218, 284, 279, 512, Downloads.Impl.STATUS_PENDING, 445, -772, Const.CODE_INVALID_INPUT_MAP_PACKAGE, Downloads.Impl.STATUS_INSUFFICIENT_SPACE_ERROR, -367, 784, 440, 564, Const.CODE_INPUT_MAP_INDEX_NULL, 674, 126, -51, -718, 682, -40, 613, 407, -68, 122, EventType.SCENE_MODE_AUDIO_CALL, 985, -644, 688, -835, 860, 778, -454, -868, 625, 70, -143, -200, 373, -335, -657, 668, -787, -435, 276, 806, -368, AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP, -23, ConnectServerException.REQUEST_DNS_FROM_SERVER_FAIL, 108, 191, 279, -593, 476, -279, 503, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_PREPROCESS_ERROR, 956, EventType.SCENE_MODE_VIDEO, 451, 599, 383, 241, -499, Constant.CODE_REACH_DAY_LIMIT_ERROR, -689, 98, -376, -36, 266, 503, 467, -939, -976, -474, -299, -243, 571, Const.CODE_INVALID_OUTPUT_MAP_INDEX, 449, -318, -892, 534, -615, 636, 838, -117, 656, -351, Constant.CODE_OVERLOAD_ERROR, -690, 422, -483, 984, -451, -601, -808, 396, 706, 821, -244, -100, 508, -574, 900, -972, -233, -99, 821, 254, 519, 120, Const.CODE_LOAD_LIBRARY_FAIL, 107, Downloads.Impl.STATUS_CANNOT_RESUME, 936, -988, 568, -10, 238, 849, 607, 228, 943, -955, -713, -230, 778, -411, -746, ErrorCode.DETAIL_HTTP_CODE_OTHER, 480, -981, 486, EventType.SCENE_MODE_AUDIO_IN, -770, -251, -104, -782, -925, -815, -31, 15, 453, -436, Downloads.Impl.STATUS_WAITING_TO_RETRY, 185, Const.CODE_INVALID_OUTPUT_MAP_HEIGHT, ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, -859, 443, 285, -234, -357, CloudHttpStatusCode.HTTP_UNINIT_CLOUD, -727, 351, 651, -538, -855, -419, -602, -776, 761, Const.CODE_INVALID_INPUT_MAP, -58, -946, -196, -548, -103, 675, 905, 589, 81, 689, 442, 382, -56, 242, 350, 971, -882, AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL, Constant.CODE_LOW_MEMORY_ERROR, 895, 676, 511, -892, -351, -8, -289, 57, -210, -324, -940, 236, -806, -230, -563, -461, 273, -486, 697, -870, com.heytap.nearx.cloudconfig.stat.Const.STEP_CHECK_UPDATE_FAILED, 393, -207, -799, Constant.CODE_SEGMENT_RESULT_NULL, 849, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_ADD_EFFECT_ERROR, -824, 186, -353, 645, Const.CODE_INVALID_INPUT_MAP_WIDTH, -350, 792, 954, -912, -154, 557, ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, -830, -729, 655, -175, -88, 92, 579, -399, -409, 776, -747, -12, -84, 512, -852, 785, -452, -559, -376, 472, 624, -455, -989, -894, -816, 179, 295, -193, 679, -912, EventType.SCENE_MODE_MUSIC_PLAY, 302, 832, -285, 556, 108, 286, 872, 316, -341, -113, 568, 108, 259, 160, 276, -926, -316, 82, -262, 300, -758, 151, 167, 143, 225, -149, -924, -965, -505, -372, 312, 648, 402, -799, -567, 538, -116, -32, -844, -980, 521, 589, -38, Const.CODE_INVALID_INPUT_MAP_FORMAT, -658, 762, -244, -966, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_PROCESS_IMAGE_ERROR, 955, 438, -514, AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP, 883, -429, 35, -880, -204, 608, -797, -975, -643, 753, 144, 588, 243, 24, -348, 526, 510, -498, 52, 167, -324, TsExtractor.TS_STREAM_TYPE_AC3, 79, Constant.CODE_EXECUTE_REQUESTER_NULL, 74, -538, -564, 602, 474, -766, 595, -370, 952, 628, 667, -567, 726, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_INIT_ERROR, -807, 57, -87, 98, EventType.SCENE_MODE_VIDEO, -723, 478, -533, 615, 833, -741, 701, 949, 317, -3, 987, -282, -152, 566, 817, -335, -132, 353, 144, -317, 643, 963, 985, Downloads.Impl.STATUS_PAUSED_BY_APP, 308, 453, -400, -832, -458, 446, 613, -715, 552, -914, 93, -350, ConnectServerException.REQUEST_DNS_FROM_SERVER_FAIL, 353, -596, -603, -749, -826, 434, -149, 34, -405, 533, -376, 456, -164, -219, -573, Constant.CODE_SEGMENT_SEGMENTING_PROGRESS_INVALID, -764, -751, 146, -72, -761, -571, 760, -319, 639, 757, -798, -317, -452, -353, 139, -910, -185, 758, 78, 966, -929, -385, -964, -816, 450, 622, -558, 451, 626, 736, -412, 751, 173, 752, -591, -235, 260, 155, -714, 863, -463, -471, 466, AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL, 254, -383, -103, -947, 560, 948, -783, 838, 959, 631, -908, -243, -854, 423, -68, 974, -104, -480, 267, Downloads.Impl.STATUS_PAUSED_BY_APP, 144, -301, -563, -770, -560, 303, -746, -330, 609, -747, 303, -18, 746, 638, 446, 227, 780, -962, -447, 889, -523, 764, 379, 438, -274, 510, -732, 513, 24, 474, -765, 829, -482, 249, 911, -778, -806, 475, -833, 702, -702, -821, 853, -734, -285, -141, 818, -450, -937, 807, 774, -520, 381, -887, 118, -729, -453, 349, -32, 246, 890, 827, 576, -180, -446, -821, 849, 188, 444, 563, 882, 779, -559, -61, Constant.CODE_EXECUTE_REQUESTER_NULL, 632, -7, -959, -458, -82, -533, 888, 201, -575, 532, 756, -966, 634, -617, 923, -593, -373, -495, 861, 388, 169, 926, -389, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, -15, -587, 602, -553, 82, -754, 279, -445, 671, -325, -51, 49, -675, -969, -478, 679, -654, -34, -336, -425, 259, -682, 744, -9, -326, -306, -458, 895, 13, 80, -619, -863, -620, -17, 223, 474, -813, -527, -562, -961, -29, -605, 416, -165, com.oplus.tbluniformeditor.plugins.aiwatermark.constvalue.Constant.CODE_INVALID_OUTPUT_MAP_WIDTH, -1, -904, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_INIT_ERROR, 771, -338, -261, -914, -746, -228, 504, -420, 359, -916, -268, -921, -608, -239, 227, 371, -265, -767, 376, -287, 143, 294, 703, -944, -414, 934, -16, 58, TsExtractor.TS_STREAM_TYPE_DTS, -358, 357, 932, 510, 200, 604, 764, -696, -134, 944, -477, -515, 786, 554, -420, -85, 595, 843, -827, -148, -843, 912, -511, -393, 790, 444, TypedValues.CycleType.TYPE_WAVE_PHASE, -489, 794, 245, 106, 197, -909, 647, -861, 279, -338, 455, -155, 974, 868, -408, 652, 168, -446, 516, -899, Constant.CODE_NETWORK_UNAVAILABLE, 54, com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.CODE_IPU_BEAUTY_INIT_ERROR, -786, -347, 19, -353, com.oplus.tbluniformeditor.plugins.aiwatermark.constvalue.Constant.CODE_INVALID_INPUT_MAP, -198, 744, -418, 124, 487, -484, 873, Constant.CODE_PROCESS_ERROR, 257, 937, 379, 620, -492, -880, 786, -53, 67, 385, -149, -7, 904, 125, 77, 27, -610, 900};
    private static final float[] r = {0.0f, 0.022314915f, 0.032630756f, 0.04677062f, 0.06571028f, 0.090491444f, 0.12215067f, 0.1616212f, 0.20961139f, 0.2664683f, 0.33203995f, 0.4055545f, 0.4855369f, 0.56978285f, 0.65540624f, 0.7389685f, 0.8166865f, 0.8847059f, 0.9394131f, 0.97775126f, 0.9975031f, 0.9975031f, 1.0f};

    /* loaded from: classes.dex */
    public static class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Map f392a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;

        public a(float f, float f2, Map map) {
            this.f392a = map;
            this.b = f;
            this.c = f2;
        }

        @Override // co.polarr.processing.a.b.a
        public final void a(List<VisionDetRet> list) {
            ArrayList arrayList = new ArrayList();
            for (VisionDetRet visionDetRet : list) {
                co.polarr.processing.entities.b bVar = new co.polarr.processing.entities.b();
                bVar.f400a = visionDetRet.getFaceLandmarks();
                bVar.b = new Rect(visionDetRet.getLeft(), visionDetRet.getTop(), visionDetRet.getRight(), visionDetRet.getBottom());
                arrayList.add(bVar);
            }
            d.b(this.f392a, this.b, this.c, arrayList);
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Comparator<co.polarr.processing.entities.b> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(co.polarr.processing.entities.b bVar, co.polarr.processing.entities.b bVar2) {
            co.polarr.processing.entities.b bVar3 = bVar;
            co.polarr.processing.entities.b bVar4 = bVar2;
            int height = bVar3.b.height() * bVar3.b.width();
            int height2 = bVar4.b.height() * bVar4.b.width();
            if (height > height2) {
                return -1;
            }
            if (height < height2) {
                return 1;
            }
            return 0;
        }
    }

    private static float a(float f2) {
        if (f2 < 1.0f) {
            return 1.0f;
        }
        if (f2 > 5.0f) {
            return 5.0f;
        }
        float f3 = (float) ((int) f2);
        return ((double) (f2 - f3)) >= 0.5d ? (float) (((double) f3) + 1.0d) : f3;
    }

    private static List<List<Object>> b(Map<String, Long> map) {
        ArrayList arrayList = new ArrayList();
        for (String str : map.keySet()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(str);
            arrayList2.add(map.get(str));
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    private static float a(co.polarr.processing.entities.a aVar) {
        float f2 = aVar.b * -1.0f;
        return (aVar.c * -1.0f) + f2 + aVar.f399a + 2.0f;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x027b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(java.util.Map<java.lang.String, java.lang.Object> r23, float r24, float r25, java.util.List<co.polarr.processing.entities.b> r26) {
        /*
        // Method dump skipped, instructions count: 642
        */
        throw new UnsupportedOperationException("Method not decompiled: co.polarr.processing.d.b(java.util.Map, float, float, java.util.List):void");
    }

    private static float a(Map<String, Object> map, String str) {
        if (map.containsKey(str)) {
            return ((Float) map.get(str)).floatValue();
        }
        return 0.0f;
    }

    private static co.polarr.processing.entities.b a(List<PointF> list, Rect rect) {
        co.polarr.processing.entities.b bVar = new co.polarr.processing.entities.b();
        for (int i2 = 0; i2 <= 32; i2 += 2) {
            PointF pointF = list.get(i2 / 2);
            bVar.f400a.add(new Point(Math.round(pointF.x), Math.round(pointF.y)));
        }
        for (int i3 = 33; i3 <= 63; i3++) {
            PointF pointF2 = list.get(i3);
            bVar.f400a.add(new Point(Math.round(pointF2.x), Math.round(pointF2.y)));
        }
        for (int i4 = 84; i4 <= 103; i4++) {
            PointF pointF3 = list.get(i4);
            bVar.f400a.add(new Point(Math.round(pointF3.x), Math.round(pointF3.y)));
        }
        if (rect == null || rect.isEmpty()) {
            bVar.b = co.polarr.processing.a.b.c(bVar.f400a);
        } else {
            bVar.b = rect;
        }
        return bVar;
    }

    public static Map<String, Object> a(Context context, boolean z, boolean z2, Bitmap bitmap) {
        Bitmap a2;
        boolean z3;
        Context context2;
        boolean z4;
        boolean z5;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (bitmap.getWidth() > 300 || bitmap.getHeight() > 300) {
            a2 = c.a(bitmap, 300, 300);
            z3 = true;
            context2 = context;
            z4 = z;
            z5 = z2;
        } else {
            z3 = false;
            context2 = context;
            z4 = z;
            z5 = z2;
            a2 = bitmap;
        }
        return a(context2, z4, z5, a2, width, height, z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r3v12. Raw type applied. Possible types: java.util.Map<java.lang.String, java.lang.Object>, java.util.Map */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x06ff  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0712  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0723  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.Map<java.lang.String, java.lang.Object> a(android.content.Context r37, boolean r38, boolean r39, android.graphics.Bitmap r40, int r41, int r42, boolean r43) {
        /*
        // Method dump skipped, instructions count: 1886
        */
        throw new UnsupportedOperationException("Method not decompiled: co.polarr.processing.d.a(android.content.Context, boolean, boolean, android.graphics.Bitmap, int, int, boolean):java.util.Map");
    }

    public static Map<String, Object> a(Context context, boolean z, boolean z2, co.polarr.processing.entities.c cVar) {
        Bitmap a2 = c.a(cVar.c, 300, 300);
        if (a2 == null) {
            return null;
        }
        return a(context, z, z2, a2, cVar.f401a, cVar.b, true);
    }

    private static Map<String, Object> a(Map<String, Object> map) {
        map.put("tag_removal", 1);
        map.put(FeatureResult.KEY_RATING_ALL, Float.valueOf(-10000.0f));
        return map;
    }

    public static void a(Context context, Bitmap bitmap, Map<String, Object> map) {
        co.polarr.processing.a.b.a(context, bitmap, new a((float) bitmap.getWidth(), (float) bitmap.getHeight(), map));
    }

    public static void a(Map<String, Object> map, float f2, float f3, List<List<PointF>> list, List<Rect> list2) {
        if (!(list == null || list2 == null || list.size() != list2.size())) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                List<PointF> list3 = list.get(i2);
                if (list3.size() == 106) {
                    arrayList.add(a(list3, list2.get(i2)));
                }
            }
            b(map, f2, f3, arrayList);
        }
    }

    private static void a(Map<String, Long> map, long j2, String str) {
        map.put(str, Long.valueOf(System.currentTimeMillis() - j2));
    }
}
