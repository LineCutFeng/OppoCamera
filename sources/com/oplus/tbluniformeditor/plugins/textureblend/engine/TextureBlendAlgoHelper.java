package com.oplus.tbluniformeditor.plugins.textureblend.engine;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.textureblend.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.textureblend.data.SourceInfo;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class TextureBlendAlgoHelper {
    private static final int MAP_FORMAT_ARGB_8888 = 5;
    private static final int ROAD_COUNT = 1;
    private static final String ROAD_DYNAMIC_RANGE_EDIT_SCHEME_COMBINE = "combine";
    private static final String ROAD_DYNAMIC_RANGE_EDIT_SCHEME_INDEPENDENT = "independent";
    private static final String ROAD_DYNAMIC_RANGE_EDIT_SCHEME_NONE = "none";
    private static final String ROAD_DYNAMIC_RANGE_HDR = "hdr";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_ARGS_NONE = "{}";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_LOCAL_HDR = "local_hdr";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_SDR = "hdr_none";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_ULTRA_HDR = "ultra_hdr";
    private static final String ROAD_DYNAMIC_RANGE_SDR = "sdr";
    private static final int ROAD_MAP_COUNT_HDR = 2;
    private static final int ROAD_MAP_COUNT_SDR = 1;
    private static final String TAG = e93.d("TextureBlendAlgoHelper");

    public static SourceInfo checkAndGetSourceFromPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor) || checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor)) {
            return null;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor, checkIsInputHDRInd(iPluginArgumentsAccessor))) {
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
        int intValue = ((Integer) objArr[i]).intValue();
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
        int intValue3 = ((Integer) objArr2[i4]).intValue();
        if (checkSourceError(intValue, intValue3, iPluginArgumentsAccessor)) {
            return null;
        }
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        if (checkOutputSourceMapWidthError(iArr6, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int[] iArr7 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (checkOutputSourceMapHeightError(iArr7, iPluginArgumentsAccessor, intValue2)) {
            return null;
        }
        int i5 = iArr6[i4];
        int i6 = iArr7[i4];
        if (checkSourceSizeError(i2, i3, i5, i6, iPluginArgumentsAccessor)) {
            return null;
        }
        SourceInfo sourceInfo = new SourceInfo(intValue, i2, i3, intValue3, i5, i6);
        checkGainSourceIfNeed(iPluginArgumentsAccessor, sourceInfo);
        setResultInfo(iPluginArgumentsAccessor, 0);
        return sourceInfo;
    }

    private static boolean checkCommandError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str) && str.equals(Const.CMD_TEXTURE_BLEND)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 600);
        return true;
    }

    private static void checkGainSourceIfNeed(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo) {
        boolean z;
        int intValue;
        boolean checkIsInputHDRInd = checkIsInputHDRInd(iPluginArgumentsAccessor);
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_OVERLAY_GAIN, -1)).intValue();
        if (!checkIsInputHDRInd || objArr.length != 2 || (intValue = ((Integer) objArr[1]).intValue()) == -1 || intValue == 0 || intValue2 == -1 || intValue2 == 0) {
            z = false;
        } else {
            z = true;
        }
        if (checkIsInputHDRInd && z) {
            int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
            int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
            int i = ((int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null))[0][1];
            int intValue3 = ((Integer) objArr[i]).intValue();
            int i2 = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null))[i];
            int i3 = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null))[i];
            int i4 = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null))[1];
            int intValue4 = ((Integer) ((Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null))[i4]).intValue();
            if (!checkSourceError(intValue3, intValue4, iPluginArgumentsAccessor)) {
                int i5 = iArr[i4];
                int i6 = iArr2[i4];
                if (!checkSourceSizeError(i2, i3, i5, i6, iPluginArgumentsAccessor)) {
                    sourceInfo.setInputGainId(intValue3);
                    sourceInfo.setOutputGainId(intValue4);
                    sourceInfo.setOutputGainWidth(i5);
                    sourceInfo.setOutputGainHeight(i6);
                }
            }
        }
    }

    private static boolean checkInputSourceMapCntError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 611);
            return true;
        } else if (z) {
            if (Arrays.stream(iArr).sum() == 2) {
                return false;
            }
            setResultInfo(iPluginArgumentsAccessor, 611);
            return true;
        } else if (Arrays.stream(iArr).sum() == 1) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 611);
            return true;
        }
    }

    private static boolean checkInputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 615);
        return true;
    }

    private static boolean checkInputSourceMapFormatError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 610);
            return true;
        } else if (z) {
            if (iArr.length == 2) {
                return false;
            }
            setResultInfo(iPluginArgumentsAccessor, 610);
            return true;
        } else if (iArr.length == 1) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 610);
            return true;
        }
    }

    private static boolean checkInputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 617);
        return true;
    }

    private static boolean checkInputSourceMapIndexError(int[][] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 612);
            return true;
        }
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            i2 += iArr2.length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 613);
        return true;
    }

    private static boolean checkInputSourceMapPackageError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 614);
            return true;
        } else if (Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE.equals(strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 604);
            return true;
        }
    }

    private static boolean checkInputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 616);
        return true;
    }

    private static boolean checkInputSourceRoadCntError(int i, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 606);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if ("independent".equals(str) || "combine".equals(str) || "none".equals(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 605);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && (strArr[0].equals("sdr") || strArr[0].equals("hdr"))) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 607);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 609);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && (strArr[0].equals("local_hdr") || strArr[0].equals("ultra_hdr") || strArr[0].equals("hdr_none"))) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 608);
        return true;
    }

    public static boolean checkIsInputHDRInd(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (!((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null))[0].equals("hdr") || !str.equals("independent")) {
            return false;
        }
        return true;
    }

    private static boolean checkOutputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 619);
        return true;
    }

    private static boolean checkOutputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 621);
        return true;
    }

    private static boolean checkOutputSourceMapIndexError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 618);
        return true;
    }

    private static boolean checkOutputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 620);
        return true;
    }

    private static boolean checkSourceError(int i, int i2, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != -1 && i != 0 && i2 != -1 && i2 != 0 && i != i2) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 601);
        return true;
    }

    private static boolean checkSourceSizeError(int i, int i2, int i3, int i4, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0 && i == i3 && i2 == i4) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 602);
        return true;
    }

    public static boolean getArgFromPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeEditSchemeError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor)) {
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

    private static String getMessage(int i) {
        if (i == 0) {
            return "success";
        }
        if (i == 1) {
            return "fail";
        }
        switch (i) {
            case 600:
                return "invalid command";
            case 601:
                return "invalid source";
            case 602:
                return "invalid source size";
            case 603:
                return "invalid argument";
            case 604:
                return "invalid source data type";
            case 605:
                return "invalid input road dynamic range edit scheme";
            case 606:
                return "invalid input road count";
            case 607:
                return "invalid input road dynamic range";
            case 608:
                return "invalid input road dynamic range scheme";
            case 609:
                return "invalid input road dynamic range scheme args";
            case 610:
                return "invalid input map format";
            case 611:
                return "invalid input map count";
            case 612:
                return "input map index null";
            case 613:
                return "invalid input map index";
            case 614:
                return "invalid input map package";
            case 615:
                return "invalid input map";
            case 616:
                return "invalid input map width";
            case 617:
                return "invalid input map height";
            case 618:
                return "invalid output map index";
            case 619:
                return "invalid output map";
            case 620:
                return "invalid output map width";
            case 621:
                return "invalid output map height";
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    private static String getOutDynRng(boolean z, boolean z2) {
        if (!z || !z2) {
            return "sdr";
        }
        return "hdr";
    }

    private static String getOutDynRngSch(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z, boolean z2) {
        if (!z || !z2) {
            return "hdr_none";
        }
        return ((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null))[0];
    }

    private static String getOutDynRngSchArgs(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z, boolean z2) {
        if (!z || !z2) {
            return "{}";
        }
        return ((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null))[0];
    }

    private static int getOutRoadMapCnt(boolean z, boolean z2) {
        if (!z || !z2) {
            return 1;
        }
        return 2;
    }

    private static int[] getOutRoadMapIdx(boolean z, boolean z2) {
        if (!z || !z2) {
            return new int[]{0};
        }
        return new int[]{0, 1};
    }

    private static String[] getOutRoadMapPkg(boolean z, boolean z2) {
        if (!z || !z2) {
            return new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
        }
        return new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
    }

    private static String[] getOutRoadMapSem(boolean z, boolean z2) {
        if (!z || !z2) {
            return new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY};
        }
        return new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN};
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
        int intValue;
        boolean checkIsInputHDRInd = checkIsInputHDRInd(iPluginArgumentsAccessor);
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_OVERLAY_GAIN, -1)).intValue();
        if (!checkIsInputHDRInd || objArr.length != 2 || (intValue = ((Integer) objArr[1]).intValue()) == -1 || intValue == 0 || intValue2 == -1 || intValue2 == 0) {
            z = false;
        } else {
            z = true;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        String outDynRng = getOutDynRng(checkIsInputHDRInd, z);
        if (outDynRng == null) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, outDynRng);
        String outDynRngSch = getOutDynRngSch(iPluginArgumentsAccessor, checkIsInputHDRInd, z);
        if (outDynRngSch == null) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, outDynRngSch);
        String outDynRngSchArgs = getOutDynRngSchArgs(iPluginArgumentsAccessor, checkIsInputHDRInd, z);
        if (outDynRngSchArgs == null) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, outDynRngSchArgs);
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
        if (hashMap != null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_HDR_INFO, hashMap);
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (checkInputSourceMapFormatError(iArr, iPluginArgumentsAccessor, checkIsInputHDRInd)) {
            return false;
        }
        if (!checkIsInputHDRInd || !z) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, new int[]{iArr[0]});
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, new int[]{iArr[0], 5});
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, Integer.valueOf(getOutRoadMapCnt(checkIsInputHDRInd, z)));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, getOutRoadMapIdx(checkIsInputHDRInd, z));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, getOutRoadMapPkg(checkIsInputHDRInd, z));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, getOutRoadMapSem(checkIsInputHDRInd, z));
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr2, iPluginArgumentsAccessor, checkIsInputHDRInd)) {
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
        if (!checkIsInputHDRInd || !z) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{iArr3[0]});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{iArr4[0]});
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr3);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr4);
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
