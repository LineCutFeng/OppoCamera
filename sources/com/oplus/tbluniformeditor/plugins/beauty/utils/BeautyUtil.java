package com.oplus.tbluniformeditor.plugins.beauty.utils;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.beauty.data.ArcSourceInfo;
import com.oplus.tbluniformeditor.plugins.beauty.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class BeautyUtil {
    private static final int MAP_FORMAT_SDR = 5;
    private static final int MAX_BITMAP_LENGTH = 960;
    private static final int ROAD_COUNT = 1;
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_ARGS_SDR = "{}";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_SDR = "hdr_none";
    private static final String ROAD_DYNAMIC_RANGE_SDR = "sdr";
    private static final int ROAD_MAP_COUNT_SDR = 1;
    private static final String TAG = e93.d("BeautyUtil");

    private BeautyUtil() {
    }

    public static ArcSourceInfo checkAndGetSourceFromPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Bitmap bitmap;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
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
        if (checkInputSourceMapPackageError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null), iPluginArgumentsAccessor, str, sum, i)) {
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
        ArcSourceInfo arcSourceInfo = new ArcSourceInfo();
        if (str.equals("cmd_face_detection")) {
            Object obj = objArr[i];
            if (obj instanceof Bitmap) {
                bitmap = BitmapUtil.f((Bitmap) obj, 960, false);
            } else {
                bitmap = null;
            }
            if (bitmap == null) {
                setResultInfo(iPluginArgumentsAccessor, 802);
                return null;
            }
            arcSourceInfo.setThumbBitmap(bitmap);
            arcSourceInfo.setInThumbWidth(bitmap.getWidth());
            arcSourceInfo.setInThumbHeight(bitmap.getHeight());
            arcSourceInfo.setInputBitmap((Bitmap) objArr[i]);
            arcSourceInfo.setOutputBitmap((Bitmap) objArr2[i4]);
        } else {
            arcSourceInfo.setInTexId(((Integer) objArr[i]).intValue());
            arcSourceInfo.setOutTexId(((Integer) objArr2[i4]).intValue());
            arcSourceInfo.setInSrcWidth(iArr6[i]);
            arcSourceInfo.setInSrcHeight(iArr7[i4]);
        }
        return arcSourceInfo;
    }

    public static boolean checkCommandError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str) && Const.BEAUTY_CMD_LIST.contains(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceMapCntError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && Arrays.stream(iArr).sum() == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceMapFormatError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && iArr.length != 0 && iArr[0] == 5) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceMapIndexError(int[][] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 802);
            return true;
        }
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            i2 += iArr2.length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceMapPackageError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 802);
            return true;
        } else if (str.equals("cmd_face_detection")) {
            if ("bitmap".equals(strArr[i2])) {
                return false;
            }
            setResultInfo(iPluginArgumentsAccessor, 802);
            return true;
        } else if (Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE.equals(strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 802);
            return true;
        }
    }

    private static boolean checkInputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceRoadCntError(int i, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if ("none".equals(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && strArr[0].equals("sdr")) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && strArr[0].equals("{}")) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && strArr[0].equals("hdr_none")) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkOutputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkOutputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkOutputSourceMapIndexError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkOutputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
        return true;
    }

    private static boolean checkSourceSizeError(int i, int i2, int i3, int i4, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0 && i == i3 && i2 == i4) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 802);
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
        switch (i) {
            case 801:
                return "unknown error";
            case 802:
                return "input invalid parameters";
            case 803:
                return "unsupported processing";
            case 804:
                return "no enough memory";
            case 805:
                return "bad state";
            case 806:
                return "not found necessary file";
            case 807:
                return "spotlight engine is time expired";
            case 808:
                return Const.MSG_BEAUTY_FAIL_NO_FACE;
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    public static void setArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (!checkCommandError(str, iPluginArgumentsAccessor)) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
            if (str.equals("cmd_face_detection")) {
                strArr = new String[]{"bitmap"};
            } else {
                strArr = new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
            }
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, strArr);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
            setResultInfo(iPluginArgumentsAccessor, 0);
        }
    }

    public static boolean setArgToPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr2, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr2[0]);
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (checkInputSourceRoadDynamicRangeSchemeError(strArr3, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr3[0]);
        String[] strArr4 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (checkInputSourceRoadDynamicRangeSchemeArgsError(strArr4, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, strArr4[0]);
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (checkInputSourceMapFormatError(iArr, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        if (str.equals("cmd_face_detection")) {
            strArr = new String[]{"bitmap"};
        } else {
            strArr = new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, strArr);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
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
