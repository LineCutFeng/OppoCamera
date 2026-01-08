package com.oplus.tbluniformeditor.plugins.aigraffiti.utils;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.plugins.aigraffiti.AIGraffitiSourceInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIGraffitiUtils.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tH\u0003J-\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004H\u0003J-\u0010\u0015\u001a\u00020\u000b2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u0017J5\u0010\u0018\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0004H\u0003J\"\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004H\u0003J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0003J-\u0010%\u001a\u00020\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u0012J\"\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004H\u0003J\"\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0004H\u0003J\"\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004H\u0003J$\u0010.\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\b\u001a\u00020\tH\u0003J0\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0003J\u0010\u00107\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u00108\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u00109\u001a\u00020:2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aigraffiti/utils/AIGraffitiUtils;", "", "()V", "ROAD_COUNT", "", "ROAD_MAP_COUNT", "checkAndGetSourceFromPipeline", "Lcom/oplus/tbluniformeditor/plugins/aigraffiti/AIGraffitiSourceInfo;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "checkInputSourceMapCntError", "", "inputSourceMapCnt", "", "checkInputSourceMapError", "inputSourceMap", "", "mapCnt", "([Ljava/lang/Object;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapHeightError", "inputSourceMapHeight", "checkInputSourceMapIndexError", "inputSourceMapIndex", "([[ILcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapPackageError", "inputSourceMapPackage", "", "inputPrimaryIndex", "([Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;II)Z", "checkInputSourceMapSize", "inputSourceMapWidths", "inputSourceMapHeights", "sourceMapCnt", "checkInputSourceMapWidthError", "inputSourceMapWidth", "checkInputSourceRoadCntError", "inputSourceRoadCnt", "checkOutputSourceMapError", "outputSourceMap", "outputSourceMapCnt", "checkOutputSourceMapHeightError", "outputSourceMapHeight", "checkOutputSourceMapIndexError", "outputSourceMapIndex", "checkOutputSourceMapWidthError", "outputSourceMapWidth", "checkSourceError", "inputSource", "Landroid/graphics/Bitmap;", "outputSource", "checkSourceSizeError", "inputWidth", "inputHeight", "outputWidth", "outputHeight", "setInputArguments", "setOutputArguments", "setResultInfo", "", "code", "libaigraffitiplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AIGraffitiUtils {
    public static final AIGraffitiUtils INSTANCE = new AIGraffitiUtils();
    private static final int ROAD_COUNT = 1;
    private static final int ROAD_MAP_COUNT = 1;

    private AIGraffitiUtils() {
    }

    @JvmStatic
    public static final AIGraffitiSourceInfo checkAndGetSourceFromPipeline(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1);
        Intrinsics.checkNotNullExpressionValue(num, "inSrcRoadCnt");
        if (checkInputSourceRoadCntError(num.intValue(), iPluginArgumentsAccessor)) {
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
        Intrinsics.checkNotNull(iArr2);
        int i = iArr2[0][0];
        if (checkInputSourceMapPackageError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null), iPluginArgumentsAccessor, sum, i)) {
            return null;
        }
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (checkInputSourceMapError(objArr, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        Intrinsics.checkNotNull(objArr);
        Object obj = objArr[i];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Bitmap");
        Bitmap bitmap = (Bitmap) obj;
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
        Integer num2 = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, -1);
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        Intrinsics.checkNotNullExpressionValue(num2, "outMapCnt");
        if (checkOutputSourceMapIndexError(iArr5, iPluginArgumentsAccessor, num2.intValue())) {
            return null;
        }
        int i4 = iArr5[0];
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (checkOutputSourceMapError(objArr2, iPluginArgumentsAccessor, num2.intValue())) {
            return null;
        }
        Intrinsics.checkNotNull(objArr2);
        Object obj2 = objArr2[i4];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Bitmap");
        Bitmap bitmap2 = (Bitmap) obj2;
        if (checkSourceError(bitmap, bitmap2, iPluginArgumentsAccessor)) {
            return null;
        }
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        if (checkOutputSourceMapWidthError(iArr6, iPluginArgumentsAccessor, num2.intValue())) {
            return null;
        }
        int[] iArr7 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (checkOutputSourceMapHeightError(iArr7, iPluginArgumentsAccessor, num2.intValue()) || checkSourceSizeError(i2, i3, iArr6[i4], iArr7[i4], iPluginArgumentsAccessor)) {
            return null;
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        AIGraffitiSourceInfo aIGraffitiSourceInfo = new AIGraffitiSourceInfo();
        aIGraffitiSourceInfo.setSrcBitmap(bitmap);
        aIGraffitiSourceInfo.setDstBitmap(bitmap2);
        return aIGraffitiSourceInfo;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapCntError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && Arrays.stream(iArr).sum() == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 311);
        return true;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapError(Object[] objArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 314);
        return true;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapHeightError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 316);
        return true;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapIndexError(int[][] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 312);
            return true;
        }
        Iterator it = ArrayIteratorKt.iterator(iArr);
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((int[]) it.next()).length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 312);
        return true;
    }

    @JvmStatic
    private static final boolean checkInputSourceMapPackageError(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 313);
            return true;
        } else if (Intrinsics.areEqual("bitmap", strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 304);
            return true;
        }
    }

    @JvmStatic
    private static final boolean checkInputSourceMapSize(int[] iArr, int[] iArr2, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null || iArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 1104);
            return false;
        } else if (iArr2 != null && iArr2.length == i) {
            return true;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 1105);
            return false;
        }
    }

    @JvmStatic
    private static final boolean checkInputSourceMapWidthError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 315);
        return true;
    }

    @JvmStatic
    private static final boolean checkInputSourceRoadCntError(int i, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 306);
        return true;
    }

    @JvmStatic
    private static final boolean checkOutputSourceMapError(Object[] objArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 318);
        return true;
    }

    @JvmStatic
    private static final boolean checkOutputSourceMapHeightError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 320);
        return true;
    }

    @JvmStatic
    private static final boolean checkOutputSourceMapIndexError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 317);
        return true;
    }

    @JvmStatic
    private static final boolean checkOutputSourceMapWidthError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 319);
        return true;
    }

    @JvmStatic
    private static final boolean checkSourceError(Bitmap bitmap, Bitmap bitmap2, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (bitmap != null && bitmap2 != null) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 301);
        return true;
    }

    @JvmStatic
    private static final boolean checkSourceSizeError(int i, int i2, int i3, int i4, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0 && i == i3 && i2 == i4) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 302);
        return true;
    }

    @JvmStatic
    public static final boolean setInputArguments(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 0);
        if (num != null && num.intValue() == 1) {
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 1103);
        return false;
    }

    @JvmStatic
    public static final boolean setOutputArguments(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr != null && strArr.length > 0) {
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr[0]);
        }
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr2 != null && strArr2.length > 0) {
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr2[0]);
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
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr != null && iArr.length > 0) {
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (!checkInputSourceMapSize(iArr2, iArr3, iPluginArgumentsAccessor, 1)) {
            return false;
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr2);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr3);
        return true;
    }

    @JvmStatic
    public static final void setResultInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "");
    }
}
