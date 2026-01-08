package com.oplus.tbluniformeditor.plugins.filter.utils;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.tbluniformeditor.meicam.bean.NveSourceInfo;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class FilterUtil {
    private static final int ROAD_COUNT = 1;
    private static final int ROAD_MAP_COUNT_HDR = 2;
    private static final int ROAD_MAP_COUNT_SDR = 1;
    private static final String TAG = e93.d("FilterUtil");

    private FilterUtil() {
    }

    public static NveSourceInfo checkAndGetSourceFromPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, boolean z) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor) || checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor)) {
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
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, -1)).intValue();
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkOutputSourceMapIndexError(iArr5, iPluginArgumentsAccessor, intValue)) {
            return null;
        }
        int i4 = iArr5[0];
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (checkOutputSourceMapError(objArr2, iPluginArgumentsAccessor, intValue)) {
            return null;
        }
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        if (checkOutputSourceMapWidthError(iArr6, iPluginArgumentsAccessor, intValue)) {
            return null;
        }
        int[] iArr7 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (checkOutputSourceMapHeightError(iArr7, iPluginArgumentsAccessor, intValue) || checkSourceSizeError(i2, i3, iArr6[i4], iArr7[i4], iPluginArgumentsAccessor)) {
            return null;
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        NveSourceInfo nveSourceInfo = new NveSourceInfo();
        if (!z || str.equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) {
            nveSourceInfo.setInTexId(((Integer) objArr[i]).intValue());
            nveSourceInfo.setOutTexId(((Integer) objArr2[i4]).intValue());
            nveSourceInfo.setInSrcWidth(iArr6[i]);
            nveSourceInfo.setInSrcHeight(iArr7[i4]);
        } else {
            int i5 = iArr2[0][1];
            int i6 = iArr5[1];
            nveSourceInfo.setInTexId(((Integer) objArr[i]).intValue());
            nveSourceInfo.setOutTexId(((Integer) objArr2[i4]).intValue());
            nveSourceInfo.setInGainTexId(((Integer) objArr[i5]).intValue());
            nveSourceInfo.setOutGainTexId(((Integer) objArr2[i6]).intValue());
            nveSourceInfo.setInSrcWidth(iArr6[i]);
            nveSourceInfo.setInSrcHeight(iArr7[i4]);
            nveSourceInfo.setInGainWidth(iArr6[i5]);
            nveSourceInfo.setInGainHeight(iArr7[i6]);
        }
        return nveSourceInfo;
    }

    public static boolean checkCommandError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str) && Const.FILTER_CMD_LIST.contains(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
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
        setResultInfo(iPluginArgumentsAccessor, 202);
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
        setResultInfo(iPluginArgumentsAccessor, 202);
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
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 202);
        return true;
    }

    public static boolean checkIsIndependent(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (checkInputSourceRoadDynamicRangeEditSchemeError(str, iPluginArgumentsAccessor)) {
            return false;
        }
        return str.equals(IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT);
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

    public static boolean getArgFromPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeEditSchemeError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor)) {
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
            return "success";
        }
        if (i == 201) {
            return "error unknown";
        }
        if (i != 202) {
            return onb.a("Excepted error (code: ", i, ")");
        }
        return "invalid parameter";
    }

    public static void setArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, boolean z) {
        String str2 = TAG;
        cj0.c(str2, "[setArgToPipelineDuringGetInputInfo] current input source road dynamic range edit scheme: " + str + ", is independent: " + z);
        if (!z || str.equals("none")) {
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

    public static boolean setArgToPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, boolean z) {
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
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
        if (hashMap != null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_HDR_INFO, hashMap);
        }
        if (!z || str.equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) {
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
}
