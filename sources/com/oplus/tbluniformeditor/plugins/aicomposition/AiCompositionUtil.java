package com.oplus.tbluniformeditor.plugins.aicomposition;

import com.oplus.aiunit.vision.cj0;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionUtil.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0004H\u0003J-\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u0017J-\u0010\u0018\u001a\u00020\n2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u0010J-\u0010\u001a\u001a\u00020\n2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u0010J,\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0003J\u0018\u0010 \u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\bH\u0003J\u0010\u0010#\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010$\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000eH\u0003J\u0010\u0010%\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010&\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0003R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionUtil;", "", "()V", "HDR_SOURCE_MAP_COUNT", "", "ROAD_COUNT", "SDR_SOURCE_MAP_COUNT", "TAG", "", "checkInputSourceDynamicRange", "", "dynamicRange", "", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "inputSourceRoadCnt", "([Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapFormat", "inputSourceMapFormat", "", "mapCnt", "checkInputSourceMapIndex", "inputSourceMapIndex", "([[ILcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapPackage", "inputSourceMapPackage", "checkInputSourceMapSemantic", "inputSourceMapSemantic", "checkSourceMapSize", "sourceMapWidths", "sourceMapHeights", "sourceMapCnt", "setErrorResult", "", "errorMsg", "setInputSourceMap", "setOutputSourceDynamic", "setOutputSourceMap", "setOutputSourceMapSize", "libaicompositionplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiCompositionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionUtil.kt\ncom/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionUtil\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,317:1\n37#2,2:318\n37#2,2:320\n*S KotlinDebug\n*F\n+ 1 AiCompositionUtil.kt\ncom/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionUtil\n*L\n109#1:318,2\n111#1:320,2\n*E\n"})
/* loaded from: classes12.dex */
public final class AiCompositionUtil {
    private static final int HDR_SOURCE_MAP_COUNT = 2;
    public static final AiCompositionUtil INSTANCE = new AiCompositionUtil();
    private static final int ROAD_COUNT = 1;
    private static final int SDR_SOURCE_MAP_COUNT = 1;
    private static final String TAG = "AiCompositionUtil";

    private AiCompositionUtil() {
    }

    @JvmStatic
    private static final boolean checkInputSourceDynamicRange(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        boolean z;
        if (strArr == null || strArr.length != i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 303);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "input dynamic range invalid");
        return false;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapFormat(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        boolean z;
        if (iArr == null || iArr.length != i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        setErrorResult(iPluginArgumentsAccessor, Constant.AI_COMPOSITION_ERROR_MAP_FORMAT_INVALID);
        return false;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapIndex(int[][] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setErrorResult(iPluginArgumentsAccessor, Constant.AI_COMPOSITION_ERROR_MSG_MAP_INDEX_INVALID);
            return false;
        }
        Iterator it = ArrayIteratorKt.iterator(iArr);
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((int[]) it.next()).length;
        }
        if (i2 == i) {
            return true;
        }
        setErrorResult(iPluginArgumentsAccessor, Constant.AI_COMPOSITION_ERROR_MSG_MAP_INDEX_INVALID);
        return false;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapPackage(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        boolean z;
        if (strArr == null || strArr.length != i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        setErrorResult(iPluginArgumentsAccessor, Constant.AI_COMPOSITION_ERROR_MSG_MAP_PACKAGE_INVALID);
        return false;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapSemantic(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        boolean z;
        if (strArr == null || strArr.length != i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        setErrorResult(iPluginArgumentsAccessor, Constant.AI_COMPOSITION_ERROR_MSG_MAP_SEMANTIC_INVALID);
        return false;
    }

    @JvmStatic
    private static final boolean checkSourceMapSize(int[] iArr, int[] iArr2, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        boolean z;
        boolean z2;
        if (iArr == null || iArr.length != i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            setErrorResult(iPluginArgumentsAccessor, Constant.AI_COMPOSITION_ERROR_MSG_MAP_WIDTH_INVALID);
            return false;
        }
        if (iArr2 == null || iArr2.length != i) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        setErrorResult(iPluginArgumentsAccessor, Constant.AI_COMPOSITION_ERROR_MSG_MAP_HEIGHT_INVALID);
        return false;
    }

    @JvmStatic
    private static final void setErrorResult(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 303);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, str);
        cj0.f(TAG, "Error, code=303, msg=" + str, null);
    }

    @JvmStatic
    public static final boolean setInputSourceMap(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 0);
        if (num != null && num.intValue() == 1) {
            String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
            Intrinsics.checkNotNullExpressionValue(num, "inputSourceRoadCnt");
            if (!checkInputSourceDynamicRange(strArr, iPluginArgumentsAccessor, num.intValue())) {
                return false;
            }
            int length = strArr.length;
            int[] iArr = new int[length];
            int[][] iArr2 = new int[length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR, strArr[i])) {
                    iArr[i] = 2;
                    iArr2[i] = new int[]{0, 1};
                    CollectionsKt.addAll(arrayList, new String[]{"bitmap", "bitmap"});
                    CollectionsKt.addAll(arrayList2, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN});
                } else {
                    iArr[i] = 1;
                    iArr2[i] = new int[]{0};
                    arrayList.add("bitmap");
                    arrayList2.add(Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY);
                }
            }
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, iArr);
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, iArr2);
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, arrayList.toArray(new String[0]));
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, arrayList2.toArray(new String[0]));
            return true;
        }
        setErrorResult(iPluginArgumentsAccessor, "road count invalid");
        return false;
    }

    @JvmStatic
    private static final void setOutputSourceDynamic(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        boolean z3;
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr != null) {
            if (strArr.length == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr[0]);
            }
        }
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr2 != null) {
            if (strArr2.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr2[0]);
            }
        }
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (strArr3 != null) {
            if (strArr3.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, strArr3[0]);
            }
        }
    }

    @JvmStatic
    public static final boolean setOutputSourceMap(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        setOutputSourceDynamic(iPluginArgumentsAccessor);
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        int sum = Arrays.stream(iArr).sum();
        int i = iArr[0];
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, Integer.valueOf(i));
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (!checkInputSourceMapFormat(iArr2, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        int[] iArr3 = new int[i];
        System.arraycopy(iArr2, 0, iArr3, 0, i);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr3);
        int[][] iArr4 = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (!checkInputSourceMapIndex(iArr4, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        int[] iArr5 = iArr4[0];
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, iArr5);
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null);
        if (!checkInputSourceMapPackage(strArr, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        if (!Intrinsics.areEqual("bitmap", strArr[iArr5[0]])) {
            setErrorResult(iPluginArgumentsAccessor, "unsupported type");
            return false;
        }
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, strArr2);
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, null);
        if (!checkInputSourceMapSemantic(strArr3, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        String[] strArr4 = new String[i];
        System.arraycopy(strArr3, 0, strArr4, 0, i);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, strArr4);
        return setOutputSourceMapSize(iPluginArgumentsAccessor);
    }

    @JvmStatic
    private static final boolean setOutputSourceMapSize(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int sum = Arrays.stream((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null)).sum();
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (!checkSourceMapSize(iArr, iArr2, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr2);
        return true;
    }
}
