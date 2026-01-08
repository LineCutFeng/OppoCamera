package com.oplus.tbluniformeditor.plugins.imagereplace.engine;

import android.graphics.ColorSpace;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.imagereplace.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class ImageReplaceAlgoHelper {
    private static final int ROAD_COUNT = 1;
    private static final String ROAD_DYNAMIC_RANGE_EDIT_SCHEME_COMBINE = "combine";
    private static final String ROAD_DYNAMIC_RANGE_EDIT_SCHEME_INDEPENDENT = "independent";
    private static final String ROAD_DYNAMIC_RANGE_EDIT_SCHEME_NONE = "none";
    private static final String ROAD_DYNAMIC_RANGE_HDR = "hdr";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_LOCAL_HDR = "local_hdr";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_SDR = "hdr_none";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_ULTRA_HDR = "ultra_hdr";
    private static final String ROAD_DYNAMIC_RANGE_SDR = "sdr";
    private static final int ROAD_MAP_COUNT_HDR = 2;
    private static final int ROAD_MAP_COUNT_SDR = 1;
    private static final String TAG = e93.d("ImageReplaceAlgoHelper");

    public static SourceInfo checkAndGetSourceFromPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return null;
        }
        int sum = Arrays.stream((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null)).sum();
        int[][] iArr = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkInputSourceMapIndexError(iArr, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int i = iArr[0][0];
        if (checkInputSourceMapPackageError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null), iPluginArgumentsAccessor, sum, i)) {
            return null;
        }
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (checkInputSourceMapError(objArr, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int intValue = ((Integer) objArr[i]).intValue();
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (checkInputSourceMapWidthError(iArr2, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (checkInputSourceMapHeightError(iArr3, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int i2 = iArr2[i];
        int i3 = iArr3[i];
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, -1)).intValue();
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkOutputSourceMapIndexError(iArr4, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int i4 = iArr4[0];
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (checkOutputSourceMapError(objArr2, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int intValue3 = ((Integer) objArr2[i4]).intValue();
        if (checkSourceError(intValue, intValue3, iPluginArgumentsAccessor)) {
            return null;
        }
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        if (checkOutputSourceMapWidthError(iArr5, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (checkOutputSourceMapHeightError(iArr6, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int i5 = iArr5[i4];
        int i6 = iArr6[i4];
        if (checkSourceSizeError(i2, i3, i5, i6, iPluginArgumentsAccessor)) {
            return null;
        }
        SourceInfo sourceInfo = new SourceInfo(intValue, intValue3, i5, i6);
        if (!getGainSourceInfo(iPluginArgumentsAccessor, sourceInfo)) {
            return null;
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        return sourceInfo;
    }

    private static boolean checkCommandError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str) && str.equals(Const.CMD_IMAGE_REPLACE)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1200);
        return true;
    }

    private static boolean checkIndSourceError(int i, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != -1 && i != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1201);
        return true;
    }

    private static boolean checkIndSourceSizeError(int i, int i2, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1202);
        return true;
    }

    private static boolean checkInputSourceMapCntError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        if (z) {
            if (iArr != null && Arrays.stream(iArr).sum() == 2) {
                return false;
            }
            setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP_COUNT);
            return true;
        } else if (iArr != null && Arrays.stream(iArr).sum() == 1) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP_COUNT);
            return true;
        }
    }

    private static boolean checkInputSourceMapColorSpaceError(ColorSpace[] colorSpaceArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (colorSpaceArr != null && colorSpaceArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_ROAD_COLOR_SPACE);
        return true;
    }

    private static boolean checkInputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP);
        return true;
    }

    private static boolean checkInputSourceMapFormatError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        if (z) {
            if (iArr != null && iArr.length == 2) {
                return false;
            }
            setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP_FORMAT);
            return true;
        } else if (iArr != null && iArr.length == 1) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP_FORMAT);
            return true;
        }
    }

    private static boolean checkInputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP_HEIGHT);
        return true;
    }

    private static boolean checkInputSourceMapIndexError(int[][] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, Const.CODE_INPUT_MAP_INDEX_NULL);
            return true;
        }
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            i2 += iArr2.length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP_INDEX);
        return true;
    }

    private static boolean checkInputSourceMapPackageError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP_PACKAGE);
            return true;
        } else if (Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE.equals(strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 1204);
            return true;
        }
    }

    private static boolean checkInputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_MAP_WIDTH);
        return true;
    }

    private static boolean checkInputSourceRoadCntError(int i, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_ROAD_COUNT);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if ("independent".equals(str) || "combine".equals(str) || "none".equals(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1205);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && (strArr[0].equals("sdr") || strArr[0].equals("hdr"))) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && (strArr[0].equals("local_hdr") || strArr[0].equals("ultra_hdr") || strArr[0].equals("hdr_none"))) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME);
        return true;
    }

    public static boolean checkIsInputHDRInd(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr, iPluginArgumentsAccessor)) {
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (!checkInputSourceRoadDynamicRangeEditSchemeError(str, iPluginArgumentsAccessor) && strArr[0].equals("hdr") && str.equals("independent")) {
            return true;
        }
        return false;
    }

    public static boolean checkIsInputSDR(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr, iPluginArgumentsAccessor)) {
            return false;
        }
        return strArr[0].equals("sdr");
    }

    private static boolean checkOutputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_OUTPUT_MAP);
        return true;
    }

    private static boolean checkOutputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length >= i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_OUTPUT_MAP_HEIGHT);
        return true;
    }

    private static boolean checkOutputSourceMapIndexError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_OUTPUT_MAP_INDEX);
        return true;
    }

    private static boolean checkOutputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length >= i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_OUTPUT_MAP_WIDTH);
        return true;
    }

    private static boolean checkParamReplaceMapColorSpaceError(ColorSpace[] colorSpaceArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (colorSpaceArr != null && colorSpaceArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_REPLACE_MAP_COLOR_SPACE);
        return true;
    }

    private static boolean checkParamReplaceMapFormatError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && iArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.CODE_INVALID_REPLACE_MAP_FORMAT);
        return true;
    }

    private static boolean checkSourceError(int i, int i2, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != -1 && i != 0 && i2 != -1 && i2 != 0 && i != i2) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1201);
        return true;
    }

    private static boolean checkSourceSizeError(int i, int i2, int i3, int i4, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0 && i3 != 0 && i4 != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 1202);
        return true;
    }

    public static boolean getArgFromPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeEditSchemeError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor) && !checkInputSourceMapColorSpaceError((ColorSpace[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COLOR_SPACE, null), iPluginArgumentsAccessor)) {
            return !checkInputSourceMapFormatError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null), iPluginArgumentsAccessor, checkIsInputHDRInd(iPluginArgumentsAccessor));
        }
        return false;
    }

    public static boolean getArgFromPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor, checkIsInputHDRInd(iPluginArgumentsAccessor))) {
            return false;
        }
        int sum = Arrays.stream(iArr).sum();
        if (checkInputSourceMapWidthError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null), iPluginArgumentsAccessor, sum)) {
            return false;
        }
        return !checkInputSourceMapHeightError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null), iPluginArgumentsAccessor, sum);
    }

    private static boolean getGainSourceInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo) {
        boolean z;
        boolean checkIsInputHDRInd = checkIsInputHDRInd(iPluginArgumentsAccessor);
        boolean checkIsInputSDR = checkIsInputSDR(iPluginArgumentsAccessor);
        if (((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_GAIN, -1)).intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        int[][] iArr = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (z && !checkIsInputSDR) {
            if (checkIsInputHDRInd) {
                int i = iArr[0][1];
                int intValue = ((Integer) objArr[i]).intValue();
                int i2 = iArr2[i];
                int i3 = iArr3[i];
                int i4 = iArr4[1];
                int intValue2 = ((Integer) objArr2[i4]).intValue();
                if (checkSourceError(intValue, intValue2, iPluginArgumentsAccessor)) {
                    return false;
                }
                int i5 = iArr5[i4];
                int i6 = iArr6[i4];
                if (checkSourceSizeError(i2, i3, i5, i6, iPluginArgumentsAccessor)) {
                    return false;
                }
                sourceInfo.setInputGainId(intValue);
                sourceInfo.setOutputGainId(intValue2);
                sourceInfo.setOutputGainWidth(i5);
                sourceInfo.setOutputGainHeight(i6);
            } else {
                int i7 = iArr4[1];
                int intValue3 = ((Integer) objArr2[i7]).intValue();
                if (checkIndSourceError(intValue3, iPluginArgumentsAccessor)) {
                    return false;
                }
                int i8 = iArr5[i7];
                int i9 = iArr6[i7];
                if (checkIndSourceSizeError(i8, i9, iPluginArgumentsAccessor)) {
                    return false;
                }
                sourceInfo.setOutputGainId(intValue3);
                sourceInfo.setOutputGainWidth(i8);
                sourceInfo.setOutputGainHeight(i9);
            }
        }
        return true;
    }

    private static String getMessage(int i) {
        if (i == 0) {
            return "success";
        }
        if (i == 1) {
            return "fail";
        }
        switch (i) {
            case 1200:
                return "invalid command";
            case 1201:
                return "invalid source";
            case 1202:
                return "invalid source size";
            case 1203:
                return "invalid argument";
            case 1204:
                return "invalid source data type";
            case 1205:
                return "invalid input road dynamic range edit scheme";
            case Const.CODE_INVALID_INPUT_ROAD_COUNT:
                return "invalid input road count";
            case Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE:
                return "invalid input road dynamic range";
            case Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME:
                return "invalid input road dynamic range scheme";
            case Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS:
                return "invalid input road dynamic range scheme args";
            case Const.CODE_INVALID_INPUT_ROAD_COLOR_SPACE:
                return Const.MSG_INVALID_INPUT_ROAD_COLOR_SPACE;
            case Const.CODE_INVALID_INPUT_MAP_FORMAT:
                return "invalid input map format";
            case Const.CODE_INVALID_INPUT_MAP_COUNT:
                return "invalid input map count";
            case Const.CODE_INPUT_MAP_INDEX_NULL:
                return "input map index null";
            case Const.CODE_INVALID_INPUT_MAP_INDEX:
                return "invalid input map index";
            case Const.CODE_INVALID_INPUT_MAP_PACKAGE:
                return "invalid input map package";
            case Const.CODE_INVALID_INPUT_MAP:
                return "invalid input map";
            case Const.CODE_INVALID_INPUT_MAP_WIDTH:
                return "invalid input map width";
            case Const.CODE_INVALID_INPUT_MAP_HEIGHT:
                return "invalid input map height";
            case Const.CODE_INVALID_OUTPUT_MAP_INDEX:
                return "invalid output map index";
            case Const.CODE_INVALID_OUTPUT_MAP:
                return "invalid output map";
            case Const.CODE_INVALID_OUTPUT_MAP_WIDTH:
                return "invalid output map width";
            case Const.CODE_INVALID_OUTPUT_MAP_HEIGHT:
                return "invalid output map height";
            case Const.CODE_INVALID_REPLACE_MAP_FORMAT:
                return Const.MSG_INVALID_REPLACE_MAP_FORMAT;
            case Const.CODE_INVALID_REPLACE_MAP_COLOR_SPACE:
                return Const.MSG_INVALID_REPLACE_MAP_COLOR_SPACE;
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    private static String getOutDynRng(boolean z, boolean z2) {
        if (!z && z2) {
            return "hdr";
        }
        return "sdr";
    }

    private static String getOutDynRngSch(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z, boolean z2) {
        if (z) {
            return "hdr_none";
        }
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (checkInputSourceRoadDynamicRangeSchemeError(strArr, iPluginArgumentsAccessor)) {
            return null;
        }
        if (z2) {
            return strArr[0];
        }
        return "hdr_none";
    }

    private static String getOutDynRngSchArgs(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z, boolean z2) {
        if (z) {
            return com.oplus.dmp.sdk.common.Const.EMPTY_JSON_STR;
        }
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (checkInputSourceRoadDynamicRangeSchemeArgsError(strArr, iPluginArgumentsAccessor)) {
            return null;
        }
        if (z2) {
            return strArr[0];
        }
        return com.oplus.dmp.sdk.common.Const.EMPTY_JSON_STR;
    }

    private static ColorSpace[] getOutMapClrSp(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z, boolean z2, boolean z3) {
        ColorSpace[] colorSpaceArr;
        ColorSpace[] colorSpaceArr2 = (ColorSpace[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COLOR_SPACE, null);
        if (checkInputSourceMapColorSpaceError(colorSpaceArr2, iPluginArgumentsAccessor)) {
            return null;
        }
        boolean booleanValue = ((Boolean) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_RESPOND_PARAMETER_COLOR_SPACE, Boolean.FALSE)).booleanValue();
        ColorSpace[] colorSpaceArr3 = (ColorSpace[]) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_MAP_COLOR_SPACE, null);
        if (checkParamReplaceMapColorSpaceError(colorSpaceArr3, iPluginArgumentsAccessor)) {
            return null;
        }
        if (booleanValue) {
            colorSpaceArr2 = colorSpaceArr3;
        }
        if (z2) {
            colorSpaceArr = new ColorSpace[]{colorSpaceArr2[0]};
        } else if (!z || z3) {
            return colorSpaceArr2;
        } else {
            colorSpaceArr = new ColorSpace[]{colorSpaceArr2[0]};
        }
        return colorSpaceArr;
    }

    private static int[] getOutMapFmt(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z, boolean z2, boolean z3) {
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_MAP_FORMAT, null);
        if (checkParamReplaceMapFormatError(iArr2, iPluginArgumentsAccessor) || checkInputSourceMapFormatError(iArr, iPluginArgumentsAccessor, z)) {
            return null;
        }
        if (z2) {
            return new int[]{iArr2[0]};
        }
        if (z && !z3) {
            return new int[]{iArr2[0]};
        }
        return iArr2;
    }

    private static int getOutRoadMapCnt(boolean z, boolean z2) {
        if (!z && z2) {
            return 2;
        }
        return 1;
    }

    private static int[] getOutRoadMapIdx(boolean z, boolean z2) {
        if (z) {
            return new int[]{0};
        }
        if (z2) {
            return new int[]{0, 1};
        }
        return new int[]{0};
    }

    private static String[] getOutRoadMapPkg(boolean z, boolean z2) {
        if (z) {
            return new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
        }
        if (z2) {
            return new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
        }
        return new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
    }

    private static String[] getOutRoadMapSem(boolean z, boolean z2) {
        if (z) {
            return new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY};
        }
        if (z2) {
            return new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN};
        }
        return new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY};
    }

    public static void setArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int[] iArr;
        String[] strArr;
        String[] strArr2;
        boolean checkIsInputHDRInd = checkIsInputHDRInd(iPluginArgumentsAccessor);
        String str = TAG;
        cj0.c(str, "[setArgToPipelineDuringGetInputInfo] current input source road dynamic range is HDR: " + checkIsInputHDRInd);
        if (checkIsInputHDRInd) {
            iArr = new int[]{2};
        } else {
            iArr = new int[]{1};
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, iArr);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, checkIsInputHDRInd ? new int[][]{new int[]{0, 1}} : new int[][]{new int[]{0}});
        if (checkIsInputHDRInd) {
            strArr = new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
        } else {
            strArr = new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, strArr);
        if (checkIsInputHDRInd) {
            strArr2 = new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN};
        } else {
            strArr2 = new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY};
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, strArr2);
        setResultInfo(iPluginArgumentsAccessor, 0);
    }

    public static boolean setArgToPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean checkIsInputHDRInd = checkIsInputHDRInd(iPluginArgumentsAccessor);
        boolean checkIsInputSDR = checkIsInputSDR(iPluginArgumentsAccessor);
        if (((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_GAIN, -1)).intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        String outDynRng = getOutDynRng(checkIsInputSDR, z);
        if (outDynRng == null) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, outDynRng);
        String outDynRngSch = getOutDynRngSch(iPluginArgumentsAccessor, checkIsInputSDR, z);
        if (outDynRngSch == null) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, outDynRngSch);
        String outDynRngSchArgs = getOutDynRngSchArgs(iPluginArgumentsAccessor, checkIsInputSDR, z);
        if (outDynRngSchArgs == null) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, outDynRngSchArgs);
        int[] outMapFmt = getOutMapFmt(iPluginArgumentsAccessor, checkIsInputHDRInd, checkIsInputSDR, z);
        if (outMapFmt == null) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, outMapFmt);
        ColorSpace[] outMapClrSp = getOutMapClrSp(iPluginArgumentsAccessor, checkIsInputHDRInd, checkIsInputSDR, z);
        if (outMapClrSp == null) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COLOR_SPACE, outMapClrSp);
        int outRoadMapCnt = getOutRoadMapCnt(checkIsInputSDR, z);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, Integer.valueOf(outRoadMapCnt));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, getOutRoadMapIdx(checkIsInputSDR, z));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, getOutRoadMapPkg(checkIsInputSDR, z));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, getOutRoadMapSem(checkIsInputSDR, z));
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_MAP_WIDTH, null);
        if (checkOutputSourceMapWidthError(iArr, iPluginArgumentsAccessor, outRoadMapCnt)) {
            return false;
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_MAP_HEIGHT, null);
        if (checkOutputSourceMapHeightError(iArr2, iPluginArgumentsAccessor, outRoadMapCnt)) {
            return false;
        }
        if (!z || checkIsInputSDR) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{iArr[0]});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{iArr2[0]});
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr2);
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    public static void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        String message = getMessage(i);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, message);
        if (i != 0) {
            String str = TAG;
            cj0.f(str, i + EventType.EventAssociationExtra.JOINT + message, null);
        }
    }
}
