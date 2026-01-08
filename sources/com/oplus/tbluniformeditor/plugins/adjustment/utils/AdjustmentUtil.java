package com.oplus.tbluniformeditor.plugins.adjustment.utils;

import android.graphics.ColorSpace;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.tbluniformeditor.meicam.bean.NveSourceInfo;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class AdjustmentUtil {
    private static final int MAX_BITMAP_LENGTH = 960;
    private static final int ROAD_COUNT = 1;
    private static final int ROAD_MAP_COUNT_AUTO_HDR = 3;
    private static final int ROAD_MAP_COUNT_AUTO_SDR = 2;
    private static final int ROAD_MAP_COUNT_NORMAL_HDR = 2;
    private static final int ROAD_MAP_COUNT_NORMAL_SDR = 1;
    private static final String TAG = e93.d("AdjustmentUtil");
    private static final ArrayList<Integer> ROAD_MAP_COUNT_LIST = new ArrayList<>(Arrays.asList(1, 2, 2, 3));

    private AdjustmentUtil() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x026e  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0235  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.tbluniformeditor.meicam.bean.NveSourceInfo checkAndGetSourceFromPipeline(@androidx.annotation.NonNull com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r18, @androidx.annotation.NonNull java.lang.String r19, boolean r20) {
        /*
        // Method dump skipped, instructions count: 666
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.checkAndGetSourceFromPipeline(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, java.lang.String, boolean):com.oplus.tbluniformeditor.meicam.bean.NveSourceInfo");
    }

    public static boolean checkCommandError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str) && Const.ADJUSTMENT_CMD_LIST.contains(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    public static String checkDynamicRangeScheme(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if ((!strArr[0].equals("sdr") || !strArr2[0].equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) && strArr[0].equals(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR)) {
            if (strArr2[0].equals(IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR)) {
                return IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR;
            }
            if (strArr2[0].equals(IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR)) {
                return IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR;
            }
        }
        return IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE;
    }

    public static boolean checkInputSourceHDRInfoError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (((HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null)) != null) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceMapCntError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && ROAD_MAP_COUNT_LIST.contains(Integer.valueOf(Arrays.stream(iArr).sum()))) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceMapFormatError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && iArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceMapIndexError(int[][] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 102);
            return true;
        }
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            i2 += iArr2.length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceMapPackageError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 102);
            return true;
        } else if (Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE.equals(strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 102);
            return true;
        }
    }

    private static boolean checkInputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceRoadCntError(int i, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceRoadColorSpaceError(ColorSpace[] colorSpaceArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (colorSpaceArr != null && colorSpaceArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    public static boolean checkIsIndependent(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (checkInputSourceRoadDynamicRangeEditSchemeError(str, iPluginArgumentsAccessor)) {
            return false;
        }
        return str.equals(IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT);
    }

    private static boolean checkOutputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkOutputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkOutputSourceMapIndexError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkOutputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    public static boolean checkSourceInfoError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull NveSourceInfo nveSourceInfo) {
        if (nveSourceInfo.getFaceRectList() != null) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private static boolean checkSourceSizeError(int i, int i2, int i3, int i4, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0 && i == i3 && i2 == i4) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    public static boolean getArgFromPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeEditSchemeError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor) && !checkInputSourceMapFormatError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null), iPluginArgumentsAccessor)) {
            return !checkInputSourceRoadColorSpaceError((ColorSpace[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COLOR_SPACE, null), iPluginArgumentsAccessor);
        }
        return false;
    }

    public static boolean getArgFromPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor)) {
            return false;
        }
        int sum = Arrays.stream(iArr).sum();
        if (checkInputSourceMapWidthError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null), iPluginArgumentsAccessor, sum)) {
            return false;
        }
        return !checkInputSourceMapHeightError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null), iPluginArgumentsAccessor, sum);
    }

    public static String getColorSpace(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (((ColorSpace[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COLOR_SPACE, null))[0] == ColorSpace.get(ColorSpace.Named.DISPLAY_P3)) {
            return Const.NVE_COLOR_SPACE_DISPLAY_P3;
        }
        return Const.NVE_COLOR_SPACE_SRGB;
    }

    public static String getErrorMessage(int i) {
        if (i == 0) {
            return "success";
        }
        if (i == 101) {
            return "error unknown";
        }
        if (i != 102) {
            return onb.a("Excepted error (code: ", i, ")");
        }
        return "invalid param";
    }

    public static void setArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, boolean z) {
        String str2 = TAG;
        cj0.c(str2, "[setArgToPipelineDuringGetInputInfo] current input source road dynamic range edit scheme: " + str + ", is independent: " + z);
        String str3 = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (!checkCommandError(str3, iPluginArgumentsAccessor)) {
            str3.getClass();
            char c = 65535;
            switch (str3.hashCode()) {
                case -1862909044:
                    if (str3.equals(Const.CMD_ADJUSTMENT_NORMAL)) {
                        c = 0;
                        break;
                    }
                    break;
                case 459430559:
                    if (str3.equals(Const.CMD_ADJUSTMENT_VIGNETTE)) {
                        c = 1;
                        break;
                    }
                    break;
                case 1646840212:
                    if (str3.equals(Const.CMD_ADJUSTMENT_AUTO)) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    setNormalArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor, str, z);
                    break;
                case 2:
                    setAutoArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor, str, z);
                    break;
                default:
                    cj0.f(str2, "[setArgToPipelineDuringGetInputInfo] fail: invalid command", null);
                    setResultInfo(iPluginArgumentsAccessor, 102);
                    return;
            }
            setResultInfo(iPluginArgumentsAccessor, 0);
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x012d, code lost:
        if (r2.equals(com.oplus.tbluniformeditor.plugins.adjustment.data.Const.CMD_ADJUSTMENT_AUTO) == false) goto L_0x0125;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean setArgToPipelineDuringGetOutputInfo(@androidx.annotation.NonNull com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r16, @androidx.annotation.NonNull java.lang.String r17, boolean r18) {
        /*
        // Method dump skipped, instructions count: 454
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.setArgToPipelineDuringGetOutputInfo(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, java.lang.String, boolean):boolean");
    }

    private static void setAutoArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, boolean z) {
        if (!z || str.equals("none")) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{2});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0, 1}});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, "bitmap"});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
            return;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{3});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0, 1, 2}});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, "bitmap"});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
    }

    private static void setNormalArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, boolean z) {
        if (!z || str.equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
            return;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{2});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0, 1}});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN});
    }

    public static void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, getErrorMessage(i));
    }
}
