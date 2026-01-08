package com.oplus.tbluniformeditor.plugins.ipufilter.utils;

import android.graphics.ColorSpace;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.tbluniformeditor.ipu.bean.IpuSourceInfo;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class IpuFilterUtil {
    private static final String FILTER_ORIGIN_CMD = "cmd_original";
    private static final String IPU_FILTER_ORIGIN_TYPE = "default";
    private static final int ROAD_COUNT = 1;
    private static final int ROAD_MAP_COUNT_HDR = 2;
    private static final int ROAD_MAP_COUNT_SDR = 1;
    private static final String TAG = e93.d("IpuFilterUtil");

    private IpuFilterUtil() {
    }

    public static IpuSourceInfo checkAndGetSourceFromPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        char c;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            return null;
        }
        float floatValue = ((Float) iPluginArgumentsAccessor.getArg(str, Float.valueOf(1.0f))).floatValue();
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Const.SOFT_LIGHT_TYPE, -1)).intValue();
        Float f = (Float) iPluginArgumentsAccessor.getArg(Const.COLOR_TEMPERATURE, null);
        Float f2 = (Float) iPluginArgumentsAccessor.getArg(Const.LUX_INDEX, null);
        Float f3 = (Float) iPluginArgumentsAccessor.getArg(Const.FILTER_SATURATION, null);
        Rect[] rectArr = (Rect[]) iPluginArgumentsAccessor.getArg(Const.FACE_LIST, null);
        if (checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor)) {
            return null;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor)) {
            return null;
        }
        int sum = Arrays.stream(iArr).sum();
        int[][] iArr2 = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkInputSourceMapIndexError(iArr2, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int i = iArr2[0][0];
        if (checkInputSourceMapPackageError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null), iPluginArgumentsAccessor, sum, i)) {
            return null;
        }
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (checkInputSourceMapError(objArr, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (checkInputSourceMapWidthError(iArr3, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (checkInputSourceMapHeightError(iArr4, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int i2 = iArr3[i];
        int i3 = iArr4[i];
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, -1)).intValue();
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkOutputSourceMapIndexError(iArr5, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int i4 = iArr5[0];
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (checkOutputSourceMapError(objArr2, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        if (checkOutputSourceMapWidthError(iArr6, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int[] iArr7 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (checkOutputSourceMapHeightError(iArr7, iPluginArgumentsAccessor, intValue2) || checkSourceSizeError(i2, i3, iArr6[i4], iArr7[i4], iPluginArgumentsAccessor)) {
            return null;
        }
        String str2 = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, "none");
        HashMap<String, Object> hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
        String str3 = TAG;
        cj0.c(str3, "checkAndGetSourceFromPipeline hdrInfoMap:" + hashMap);
        setResultInfo(iPluginArgumentsAccessor, 0);
        IpuSourceInfo ipuSourceInfo = new IpuSourceInfo();
        ipuSourceInfo.setFilterType(str);
        ipuSourceInfo.setIntensity((int) (floatValue * 100.0f));
        ipuSourceInfo.setSoftLightType(intValue);
        ipuSourceInfo.setHdrInfoMap(hashMap);
        ipuSourceInfo.setColorTemperature(f);
        ipuSourceInfo.setLuxIndex(f2);
        ipuSourceInfo.setFilterSaturation(f3);
        ipuSourceInfo.setFaceList(rectArr);
        int[] iArr8 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr8 == null || iArr8.length <= 0) {
            c = 0;
        } else {
            c = 0;
            ipuSourceInfo.setTextureFormat(iArr8[0]);
        }
        ColorSpace[] colorSpaceArr = (ColorSpace[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COLOR_SPACE, null);
        if (colorSpaceArr != null && colorSpaceArr.length > 0) {
            ipuSourceInfo.setTextureColorSpace(colorSpaceArr[c]);
        }
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr != null && strArr.length > 0) {
            ipuSourceInfo.setHdrScheme(strArr[c]);
        }
        ipuSourceInfo.setHdrEditScheme(str2);
        if (!z || !IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT.equals(str2)) {
            ipuSourceInfo.setInputTextureId(((Integer) objArr[i]).intValue());
            ipuSourceInfo.setOutputTextureId(((Integer) objArr2[i4]).intValue());
            ipuSourceInfo.setTextureWidth(iArr6[i]);
            ipuSourceInfo.setTextureHeight(iArr7[i4]);
        } else {
            int i5 = iArr2[c][1];
            int i6 = iArr5[1];
            ipuSourceInfo.setInputTextureId(((Integer) objArr[i]).intValue());
            ipuSourceInfo.setOutputTextureId(((Integer) objArr2[i4]).intValue());
            ipuSourceInfo.setInGainTexId(((Integer) objArr[i5]).intValue());
            ipuSourceInfo.setOutGainTexId(((Integer) objArr2[i6]).intValue());
            ipuSourceInfo.setTextureWidth(iArr6[i]);
            ipuSourceInfo.setTextureHeight(iArr7[i4]);
            ipuSourceInfo.setInGainWidth(iArr6[i5]);
            ipuSourceInfo.setInGainHeight(iArr7[i6]);
        }
        return ipuSourceInfo;
    }

    public static boolean checkCommandError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202, str);
        return true;
    }

    private static boolean checkInputSourceMapCntError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && (Arrays.stream(iArr).sum() == 1 || Arrays.stream(iArr).sum() == 2)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceMapFormatError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && iArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202, "" + Arrays.toString(iArr));
        return true;
    }

    private static boolean checkInputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceMapIndexError(int[][] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 202);
            return true;
        }
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            i2 += iArr2.length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceMapPackageError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 202);
            return true;
        } else if (Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE.equals(strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 202);
            return true;
        }
    }

    private static boolean checkInputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceRoadCntError(int i, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202, "" + i);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202, Arrays.toString(strArr));
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202, "" + Arrays.toString(strArr));
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202, "" + Arrays.toString(strArr));
        return true;
    }

    public static boolean checkIsInputHDR(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr, iPluginArgumentsAccessor)) {
            return false;
        }
        return strArr[0].equals(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR);
    }

    private static boolean checkOutputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkOutputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkOutputSourceMapIndexError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkOutputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkSourceSizeError(int i, int i2, int i3, int i4, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0 && i == i3 && i2 == i4) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkStringArrayNotEmptyError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    public static void copyHdrInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, IpuSourceInfo ipuSourceInfo) {
        if (ipuSourceInfo.getHdrInfoMap() != null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_HDR_INFO, ipuSourceInfo.getHdrInfoMap());
        } else {
            cj0.f(TAG, "copyHdrInfo error, getHdrInfoMap is null", null);
        }
    }

    public static boolean getArgFromPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor) && !checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor)) {
            return !checkInputSourceMapFormatError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null), iPluginArgumentsAccessor);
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

    public static String getErrorMessage(int i) {
        if (i == 0) {
            return Const.TBL_MSG_IPU_FILTER_SUCCESS;
        }
        if (i == 201) {
            return Const.TBL_MSG_IPU_FILTER_FAIL_UNKNOWN;
        }
        if (i != 202) {
            return onb.a("Excepted error (code: ", i, ")");
        }
        return Const.TBL_MSG_IPU_FILTER_FAIL_INVALID_PARAM;
    }

    public static boolean isOriginalFilterCmd(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            return false;
        }
        if ("default".equals(str) || "cmd_original".equals(str)) {
            return true;
        }
        return false;
    }

    public static void setArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        String str = TAG;
        cj0.c(str, "[setArgToPipelineDuringGetInputInfo] current input source road dynamic range is HDR: " + z);
        String str2 = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (!z || !IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT.equals(str2)) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{2});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0, 1}});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN});
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
    }

    public static boolean setArgToPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr[0]);
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (checkInputSourceRoadDynamicRangeSchemeError(strArr2, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr2[0]);
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (checkInputSourceRoadDynamicRangeSchemeArgsError(strArr3, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, strArr3[0]);
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (checkInputSourceMapFormatError(iArr, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (!z || !IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT.equals(str)) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 2);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0, 1});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN});
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr2, iPluginArgumentsAccessor)) {
            return false;
        }
        int sum = Arrays.stream(iArr2).sum();
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (checkInputSourceMapWidthError(iArr3, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (checkInputSourceMapHeightError(iArr4, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr3);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr4);
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    public static void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, getErrorMessage(i));
    }

    public static void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, String str) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, getErrorMessage(i) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str);
    }
}
