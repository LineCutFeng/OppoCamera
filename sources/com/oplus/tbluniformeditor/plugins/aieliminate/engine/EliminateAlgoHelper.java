package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.CompletionInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.PasserbyInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationLayer;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationMetadata;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes12.dex */
public class EliminateAlgoHelper {
    private static final int MAP_FORMAT = 5;
    private static final int ROAD_COUNT = 1;
    private static final String ROAD_DYNAMIC_RANGE = "sdr";
    private static final String ROAD_DYNAMIC_RANGE_EDIT_SCHEME = "none";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME = "hdr_none";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_ARGS = "{}";
    private static final int ROAD_MAP_COUNT = 1;
    private static final String TAG = e93.d("EliminateAlgoHelper");

    public static SourceInfo checkAndGetSourceFromPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor, false) || checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor)) {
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
        Bitmap bitmap = (Bitmap) objArr[i];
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
        Bitmap bitmap2 = (Bitmap) objArr2[i4];
        if (checkSourceError(bitmap, bitmap2, iPluginArgumentsAccessor)) {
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
        return new SourceInfo(bitmap, bitmap2);
    }

    public static boolean checkCancelArgError(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor, true)) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        return false;
    }

    private static boolean checkCommandError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, boolean z) {
        if (z) {
            if (!iyl.a(str) && (str.equals(Constant.CMD_PHOTO_COMPLETE) || str.equals(Constant.CMD_PHOTO_SEGMENT))) {
                return false;
            }
            setResultInfo(iPluginArgumentsAccessor, 300);
            return true;
        } else if (!iyl.a(str) && (str.equals(Constant.CMD_PHOTO_SEGMENT) || str.equals(Constant.CMD_PASSERBY_DETECT) || str.equals(Constant.CMD_PHOTO_COMPLETE))) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 300);
            return true;
        }
    }

    private static boolean checkInputSourceMapCntError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && Arrays.stream(iArr).sum() == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 311);
        return true;
    }

    private static boolean checkInputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 314);
        return true;
    }

    private static boolean checkInputSourceMapFormatError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && iArr.length != 0 && iArr[0] == 5) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 310);
        return true;
    }

    private static boolean checkInputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 316);
        return true;
    }

    private static boolean checkInputSourceMapIndexError(int[][] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 312);
            return true;
        }
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            i2 += iArr2.length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 312);
        return true;
    }

    private static boolean checkInputSourceMapPackageError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 313);
            return true;
        } else if ("bitmap".equals(strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 304);
            return true;
        }
    }

    private static boolean checkInputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 315);
        return true;
    }

    private static boolean checkInputSourceRoadCntError(int i, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 306);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if ("none".equals(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 305);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && strArr[0].equals("sdr")) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 307);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && strArr[0].equals("{}")) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 309);
        return true;
    }

    private static boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (strArr != null && strArr.length != 0 && strArr[0].equals("hdr_none")) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 308);
        return true;
    }

    private static boolean checkOutputSourceMapError(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 318);
        return true;
    }

    private static boolean checkOutputSourceMapHeightError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 320);
        return true;
    }

    private static boolean checkOutputSourceMapIndexError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 317);
        return true;
    }

    private static boolean checkOutputSourceMapWidthError(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 319);
        return true;
    }

    private static boolean checkSourceError(Bitmap bitmap, Bitmap bitmap2, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (bitmap != null && bitmap2 != null) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 301);
        return true;
    }

    private static boolean checkSourceSizeError(int i, int i2, int i3, int i4, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0 && i == i3 && i2 == i4) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 302);
        return true;
    }

    public static boolean getArgFromPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor, false) && !checkInputSourceRoadDynamicRangeEditSchemeError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadCntError(((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1)).intValue(), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor)) {
            return !checkInputSourceMapFormatError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null), iPluginArgumentsAccessor);
        }
        return false;
    }

    public static boolean getArgFromPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor, false)) {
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

    private static String getMessage(int i) {
        if (i == -1) {
            return "";
        }
        if (i == 0) {
            return "success";
        }
        if (i == 1) {
            return "fail";
        }
        switch (i) {
            case 300:
                return "invalid command";
            case 301:
                return "invalid source";
            case 302:
                return "invalid source size";
            default:
                switch (i) {
                    case 304:
                        return "invalid source data type";
                    case 305:
                        return "invalid input road dynamic range edit scheme";
                    case 306:
                        return "invalid input road count";
                    case 307:
                        return "invalid input road dynamic range";
                    case 308:
                        return "invalid input road dynamic range scheme";
                    case 309:
                        return "invalid input road dynamic range scheme args";
                    case 310:
                        return "invalid input map format";
                    case 311:
                        return "invalid input map count";
                    case 312:
                        return "invalid input map index";
                    case 313:
                        return "invalid input map package";
                    case 314:
                        return "invalid input map";
                    case 315:
                        return "invalid input map width";
                    case 316:
                        return "invalid input map height";
                    case 317:
                        return "invalid output map index";
                    case 318:
                        return "invalid output map";
                    case 319:
                        return "invalid output map width";
                    case 320:
                        return "invalid output map height";
                    default:
                        return onb.a("Excepted error (code: ", i, ")");
                }
        }
    }

    private static int getPasserbyCnt(@NonNull PasserbyInfo passerbyInfo) {
        int i = 0;
        if (!(passerbyInfo.getSegmentResult() == null || passerbyInfo.getSegmentResult().getMaskMetadata() == null || passerbyInfo.getSegmentResult().getMaskMetadata().getLayers() == null)) {
            for (SegmentationLayer segmentationLayer : passerbyInfo.getSegmentResult().getMaskMetadata().getLayers()) {
                if (segmentationLayer.isPasserby()) {
                    i++;
                }
            }
        }
        return i;
    }

    public static PasserbyInfo getPasserbyInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constant.STORE_KEY_PASSERBY_DETECT_SEGMENT_INFO, null);
        if (hashMap == null) {
            cj0.m(TAG, "[getPasserbyInfo] passerby detect segment info is null", null);
            return null;
        }
        SegmentResult segmentResult = getSegmentResult(hashMap);
        if (segmentResult == null) {
            cj0.f(TAG, "[getPasserbyInfo] segmentResult is null", null);
            return null;
        }
        HashMap hashMap2 = (HashMap) iPluginArgumentsAccessor.getArg(Constant.STORE_KEY_PASSERBY_DETECT_LAYER_INFO, null);
        if (hashMap2 == null) {
            cj0.m(TAG, "[getPasserbyInfo] passerby detect layer info is null", null);
            return null;
        }
        List list = (List) hashMap2.get(Constant.LAYER_INFO_MAP_KEY_ID_LIST);
        if (list == null || list.isEmpty()) {
            cj0.f(TAG, "[getPasserbyInfo] idList is invalid", null);
            return null;
        }
        List list2 = (List) hashMap2.get(Constant.LAYER_INFO_MAP_KEY_CONTENT_BITMAP_LIST);
        if (list2 == null || list2.isEmpty() || list.size() != list2.size()) {
            cj0.f(TAG, "[getPasserbyInfo] contentBitmapList is invalid", null);
            return null;
        }
        List list3 = (List) hashMap2.get(Constant.LAYER_INFO_MAP_KEY_MASK_BITMAP_LIST);
        if (list3 == null || list3.isEmpty() || list.size() != list3.size()) {
            cj0.f(TAG, "[getPasserbyInfo] maskBitmapList is invalid", null);
            return null;
        }
        List list4 = (List) hashMap2.get(Constant.LAYER_INFO_MAP_KEY_POINTS_LIST);
        if (list4 == null || list4.isEmpty() || list.size() != list4.size()) {
            cj0.f(TAG, "[getPasserbyInfo] pointsList is invalid", null);
            return null;
        }
        List list5 = (List) hashMap2.get(Constant.LAYER_INFO_MAP_KEY_MASK_RECT_LIST);
        if (list5 == null || list5.isEmpty() || list.size() != list5.size()) {
            cj0.f(TAG, "[getPasserbyInfo] maskRectList is invalid", null);
            return null;
        }
        List list6 = (List) hashMap2.get(Constant.LAYER_INFO_MAP_KEY_IS_PASSERBY_LIST);
        if (list6 == null || list6.isEmpty() || list.size() != list6.size()) {
            cj0.f(TAG, "[getPasserbyInfo] isPasserbyList is invalid", null);
            return null;
        }
        List list7 = (List) hashMap2.get(Constant.LAYER_INFO_MAP_KEY_IS_ELIMINATED_LIST);
        if (list7 == null || list7.isEmpty() || list.size() != list7.size()) {
            cj0.f(TAG, "[getPasserbyInfo] isEliminatedList is invalid", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            LayerInfo layerInfo = new LayerInfo();
            layerInfo.setId(((Integer) list.get(i)).intValue());
            layerInfo.setContentBitmap((Bitmap) list2.get(i));
            layerInfo.setMaskBitmap((Bitmap) list3.get(i));
            layerInfo.setPoints((List) list4.get(i));
            layerInfo.setMaskRect((RectF) list5.get(i));
            layerInfo.setPasserby(((Boolean) list6.get(i)).booleanValue());
            layerInfo.setEliminated(((Boolean) list7.get(i)).booleanValue());
            arrayList.add(layerInfo);
        }
        return new PasserbyInfo(segmentResult, arrayList);
    }

    private static int getPersonCnt(@NonNull SegmentationInfo segmentationInfo) {
        int i = 0;
        if (!(segmentationInfo.getSegmentResult() == null || segmentationInfo.getSegmentResult().getMaskMetadata() == null || segmentationInfo.getSegmentResult().getMaskMetadata().getLayers() == null)) {
            for (SegmentationLayer segmentationLayer : segmentationInfo.getSegmentResult().getMaskMetadata().getLayers()) {
                if (segmentationLayer.isPerson()) {
                    i++;
                }
            }
        }
        return i;
    }

    private static SegmentInfo getSegmentInfo(SegmentationInfo segmentationInfo) {
        SegmentResult segmentResult = segmentationInfo.getSegmentResult();
        if (segmentResult == null) {
            return new SegmentInfo(null, segmentationInfo.isContentSensitive(), segmentationInfo.isContentDoubtful(), segmentationInfo.getCode(), segmentationInfo.getSpecificCode(), segmentationInfo.getMessage());
        }
        return new SegmentInfo(segmentResult.getMaskMetadata(), segmentationInfo.isContentSensitive(), segmentationInfo.isContentDoubtful(), segmentationInfo.getCode(), segmentationInfo.getSpecificCode(), segmentationInfo.getMessage());
    }

    private static SegmentResult getSegmentResult(HashMap<String, Object> hashMap) {
        Bitmap bitmap = (Bitmap) hashMap.get(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK);
        byte[] bArr = (byte[]) hashMap.get(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK_ARRAY);
        SegmentationMetadata segmentationMetadata = (SegmentationMetadata) hashMap.get(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK_METADATA);
        if (bitmap == null && bArr == null && segmentationMetadata == null) {
            return null;
        }
        return new SegmentResult(bitmap, bArr, segmentationMetadata);
    }

    public static SegmentationInfo getSegmentationInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constant.STORE_KEY_PHOTO_SEGMENT_INFO, null);
        if (hashMap == null) {
            cj0.f(TAG, "[getSegmentationInfo] segment info map is null", null);
            return null;
        }
        Bitmap bitmap = (Bitmap) hashMap.get(Constant.SEGMENT_INFO_MAP_KEY_MASK);
        byte[] bArr = (byte[]) hashMap.get(Constant.SEGMENT_INFO_MAP_KEY_MASK_ARRAY);
        Object obj = hashMap.get(Constant.SEGMENT_INFO_MAP_KEY_IS_SIZE_SUPPORT);
        if (obj == null) {
            cj0.f(TAG, "[getSegmentationInfo] is size support is null", null);
            return null;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        SegmentInfo segmentInfo = (SegmentInfo) hashMap.get(Constant.SEGMENT_INFO_MAP_KEY_SEGMENT_INFO);
        if (segmentInfo == null) {
            cj0.f(TAG, "[getSegmentationInfo] segment info is null", null);
            return null;
        } else if (bitmap == null && bArr == null && segmentInfo.getMaskMetadata() == null) {
            return new SegmentationInfo(null, segmentInfo.isContentSensitive(), segmentInfo.isContentDoubtful(), booleanValue, segmentInfo.getSegmentCode(), segmentInfo.getSegmentSpecificCode(), segmentInfo.getSegmentMsg());
        } else {
            return new SegmentationInfo(new SegmentResult(bitmap, bArr, segmentInfo.getMaskMetadata()), segmentInfo.isContentSensitive(), segmentInfo.isContentDoubtful(), booleanValue, segmentInfo.getSegmentCode(), segmentInfo.getSegmentSpecificCode(), segmentInfo.getSegmentMsg());
        }
    }

    public static void setArgToPipelineDuringGetInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        setResultInfo(iPluginArgumentsAccessor, 0);
    }

    public static boolean setArgToPipelineDuringGetOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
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
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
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

    public static void setCompleteInfoMapToPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull CompletionInfo completionInfo) {
        HashMap hashMap = new HashMap();
        hashMap.put(Constant.RESPONSE_RESULT_MAP_KEY_CODE, Integer.valueOf(completionInfo.getCode()));
        hashMap.put(Constant.RESPONSE_RESULT_MAP_KEY_SPECIFIC_CODE, Integer.valueOf(completionInfo.getSpecificCode()));
        hashMap.put(Constant.RESPONSE_RESULT_MAP_KEY_MESSAGE, completionInfo.getMessage());
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_COMPLETE_RESPONSE_RESULT, hashMap);
    }

    public static void setPasserbyInfoMapToPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull PasserbyInfo passerbyInfo) {
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_PASSERBY_COUNT, Integer.valueOf(getPasserbyCnt(passerbyInfo)));
        if (passerbyInfo.isPasserbyExist()) {
            HashMap hashMap = new HashMap();
            SegmentResult segmentResult = passerbyInfo.getSegmentResult();
            if (segmentResult != null) {
                hashMap.put(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK, segmentResult.getMask());
                hashMap.put(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK_ARRAY, segmentResult.getMaskArray());
                hashMap.put(Constant.DETECT_SEGMENT_INFO_MAP_KEY_MASK_METADATA, segmentResult.getMaskMetadata());
            }
            iPluginArgumentsAccessor.setStoreAbleArg(Constant.STORE_KEY_PASSERBY_DETECT_SEGMENT_INFO, hashMap);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (LayerInfo layerInfo : passerbyInfo.getLayerInfoList()) {
                arrayList.add(Integer.valueOf(layerInfo.getId()));
                arrayList2.add(layerInfo.getContentBitmap());
                arrayList3.add(layerInfo.getMaskBitmap());
                arrayList4.add(layerInfo.getPoints());
                arrayList5.add(layerInfo.getMaskRect());
                arrayList6.add(Boolean.valueOf(layerInfo.isPasserby()));
                arrayList7.add(Boolean.valueOf(layerInfo.isEliminated()));
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put(Constant.LAYER_INFO_MAP_KEY_ID_LIST, arrayList);
            hashMap2.put(Constant.LAYER_INFO_MAP_KEY_CONTENT_BITMAP_LIST, arrayList2);
            hashMap2.put(Constant.LAYER_INFO_MAP_KEY_MASK_BITMAP_LIST, arrayList3);
            hashMap2.put(Constant.LAYER_INFO_MAP_KEY_POINTS_LIST, arrayList4);
            hashMap2.put(Constant.LAYER_INFO_MAP_KEY_MASK_RECT_LIST, arrayList5);
            hashMap2.put(Constant.LAYER_INFO_MAP_KEY_IS_PASSERBY_LIST, arrayList6);
            hashMap2.put(Constant.LAYER_INFO_MAP_KEY_IS_ELIMINATED_LIST, arrayList7);
            iPluginArgumentsAccessor.setStoreAbleArg(Constant.STORE_KEY_PASSERBY_DETECT_LAYER_INFO, hashMap2);
        }
    }

    public static void setPasserbyLayerMapToPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull PasserbyInfo passerbyInfo) {
        if (passerbyInfo.isPasserbyExist()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (LayerInfo layerInfo : passerbyInfo.getLayerInfoList()) {
                arrayList.add(Integer.valueOf(layerInfo.getId()));
                arrayList2.add(layerInfo.getContentBitmap());
                arrayList3.add(layerInfo.getMaskBitmap());
                arrayList4.add(layerInfo.getPoints());
                arrayList5.add(layerInfo.getMaskRect());
                arrayList6.add(Boolean.valueOf(layerInfo.isPasserby()));
                arrayList7.add(Boolean.valueOf(layerInfo.isEliminated()));
            }
            HashMap hashMap = new HashMap();
            hashMap.put(Constant.LAYER_INFO_MAP_KEY_ID_LIST, arrayList);
            hashMap.put(Constant.LAYER_INFO_MAP_KEY_CONTENT_BITMAP_LIST, arrayList2);
            hashMap.put(Constant.LAYER_INFO_MAP_KEY_MASK_BITMAP_LIST, arrayList3);
            hashMap.put(Constant.LAYER_INFO_MAP_KEY_POINTS_LIST, arrayList4);
            hashMap.put(Constant.LAYER_INFO_MAP_KEY_MASK_RECT_LIST, arrayList5);
            hashMap.put(Constant.LAYER_INFO_MAP_KEY_IS_PASSERBY_LIST, arrayList6);
            hashMap.put(Constant.LAYER_INFO_MAP_KEY_IS_ELIMINATED_LIST, arrayList7);
            iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_PASSERBY_LAYER, hashMap);
        }
    }

    public static void setPreCompleteLayerMapToPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull List<LayerInfo> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        for (LayerInfo layerInfo : list) {
            arrayList.add(Integer.valueOf(layerInfo.getId()));
            arrayList2.add(layerInfo.getContentBitmap());
            arrayList3.add(layerInfo.getMaskBitmap());
            arrayList4.add(layerInfo.getPoints());
            arrayList5.add(layerInfo.getMaskRect());
            arrayList6.add(Boolean.valueOf(layerInfo.isPasserby()));
            arrayList7.add(Boolean.valueOf(layerInfo.isEliminated()));
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_ID_LIST, arrayList);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_CONTENT_BITMAP_LIST, arrayList2);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_MASK_BITMAP_LIST, arrayList3);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_POINTS_LIST, arrayList4);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_MASK_RECT_LIST, arrayList5);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_IS_PASSERBY_LIST, arrayList6);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_IS_ELIMINATED_LIST, arrayList7);
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_PRE_COMPLETE_LAYER, hashMap);
    }

    public static void setRecognizedLayerMapToPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull List<LayerInfo> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        for (LayerInfo layerInfo : list) {
            arrayList.add(Integer.valueOf(layerInfo.getId()));
            arrayList2.add(layerInfo.getContentBitmap());
            arrayList3.add(layerInfo.getMaskBitmap());
            arrayList4.add(layerInfo.getPoints());
            arrayList5.add(layerInfo.getMaskRect());
            arrayList6.add(Boolean.valueOf(layerInfo.isPasserby()));
            arrayList7.add(Boolean.valueOf(layerInfo.isEliminated()));
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_ID_LIST, arrayList);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_CONTENT_BITMAP_LIST, arrayList2);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_MASK_BITMAP_LIST, arrayList3);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_POINTS_LIST, arrayList4);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_MASK_RECT_LIST, arrayList5);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_IS_PASSERBY_LIST, arrayList6);
        hashMap.put(Constant.LAYER_INFO_MAP_KEY_IS_ELIMINATED_LIST, arrayList7);
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_RECOGNIZED_LAYER, hashMap);
    }

    private static void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        String message = getMessage(i);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, message);
        if (i != 0) {
            String str = TAG;
            cj0.f(str, i + EventType.EventAssociationExtra.JOINT + message, null);
        }
    }

    public static void setSegmentInfoMapToPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SegmentationInfo segmentationInfo) {
        if (segmentationInfo.isSuccess()) {
            HashMap hashMap = new HashMap();
            SegmentResult segmentResult = segmentationInfo.getSegmentResult();
            if (segmentResult != null) {
                hashMap.put(Constant.SEGMENT_INFO_MAP_KEY_MASK, segmentResult.getMask());
                hashMap.put(Constant.SEGMENT_INFO_MAP_KEY_MASK_ARRAY, segmentResult.getMaskArray());
            }
            hashMap.put(Constant.SEGMENT_INFO_MAP_KEY_IS_SIZE_SUPPORT, Boolean.valueOf(segmentationInfo.isImageSizeSupport()));
            hashMap.put(Constant.SEGMENT_INFO_MAP_KEY_SEGMENT_INFO, getSegmentInfo(segmentationInfo));
            iPluginArgumentsAccessor.setStoreAbleArg(Constant.STORE_KEY_PHOTO_SEGMENT_INFO, hashMap);
        }
    }

    public static void setSegmentTrackInfoToPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SegmentationInfo segmentationInfo) {
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_SEGMENT_PERSON_COUNT, Integer.valueOf(getPersonCnt(segmentationInfo)));
        HashMap hashMap = new HashMap();
        hashMap.put(Constant.RESPONSE_RESULT_MAP_KEY_CODE, Integer.valueOf(segmentationInfo.getCode()));
        hashMap.put(Constant.RESPONSE_RESULT_MAP_KEY_SPECIFIC_CODE, Integer.valueOf(segmentationInfo.getSpecificCode()));
        hashMap.put(Constant.RESPONSE_RESULT_MAP_KEY_MESSAGE, segmentationInfo.getMessage());
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMME_KEY_SEGMENT_RESPONSE_RESULT, hashMap);
    }
}
