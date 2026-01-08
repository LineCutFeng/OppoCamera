package com.oplus.tbluniformeditor.plugins.aihd.utils;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.jb5;
import com.oplus.tbluniformeditor.plugins.aihd.function.AihdSourceInfo;
import com.oplus.tbluniformeditor.plugins.aihd.function.Constant;
import com.oplus.tbluniformeditor.plugins.ailighting.PluginArgumentsAccessorExtKt;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIhdUtils.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u001a\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0003J-\u0010\u0016\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0004H\u0003J-\u0010\u001d\u001a\u00020\u00132\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u001fJ5\u0010 \u001a\u00020\u00132\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010#J,\u0010$\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010\u00152\b\u0010&\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0004H\u0003J\"\u0010(\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0004H\u0003J\u0018\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0003J-\u0010,\u001a\u00020\u00132\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\u001aJ\"\u0010/\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0004H\u0003J\"\u00101\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0004H\u0003J\"\u00103\u001a\u00020\u00132\b\u00104\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0004H\u0003J$\u00105\u001a\u00020\u00132\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u0010\u001a\u00020\u0011H\u0003J0\u00109\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0003J'\u0010>\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010AJ\u0010\u0010B\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J,\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040D2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0003J\u0010\u0010G\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010H\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010I\u001a\u00020J2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010K\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rXT¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/utils/AIhdUtils;", "", "()V", "AIHD_V1_SCALE_RATIO", "", "AIHD_V2_SCALE_RATIO", "", "AIHD_V2_SIZE_THRESHOLD", "AI_FACE_HD_SCALE_RATIO", "AI_FACE_HD_SIZE_THRESHOLD", "ROAD_COUNT", "ROAD_MAP_COUNT", "TAG", "", "checkAndGetSourceFromPipeline", "Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdSourceInfo;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "checkInputSourceMapCntError", "", "inputSourceMapCnt", "", "checkInputSourceMapError", "inputSourceMap", "", "mapCnt", "([Ljava/lang/Object;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapHeightError", "inputSourceMapHeight", "checkInputSourceMapIndexError", "inputSourceMapIndex", "([[ILcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapPackageError", "inputSourceMapPackage", "inputPrimaryIndex", "([Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;II)Z", "checkInputSourceMapSize", "inputSourceMapWidths", "inputSourceMapHeights", "sourceMapCnt", "checkInputSourceMapWidthError", "inputSourceMapWidth", "checkInputSourceRoadCntError", "inputSourceRoadCnt", "checkOutputSourceMapError", "outputSourceMap", "outputSourceMapCnt", "checkOutputSourceMapHeightError", "outputSourceMapHeight", "checkOutputSourceMapIndexError", "outputSourceMapIndex", "checkOutputSourceMapWidthError", "outputSourceMapWidth", "checkSourceError", "inputSource", "Landroid/graphics/Bitmap;", "outputSource", "checkSourceSizeError", "inputWidth", "inputHeight", "outputWidth", "outputHeight", "getIntArrayArg", "key", "index", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Ljava/lang/String;I)Ljava/lang/Integer;", "requireSingleBitmapOutput", "resize", "Lkotlin/Pair;", "inputW", "inputH", "setInputArguments", "setOutputArguments", "setResultInfo", "", "code", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AIhdUtils {
    private static final int AIHD_V1_SCALE_RATIO = 4;
    private static final float AIHD_V2_SCALE_RATIO = 4.0f;
    private static final float AIHD_V2_SIZE_THRESHOLD = 2048.0f;
    private static final int AI_FACE_HD_SCALE_RATIO = 2;
    private static final float AI_FACE_HD_SIZE_THRESHOLD = 4096.0f;
    public static final AIhdUtils INSTANCE = new AIhdUtils();
    private static final int ROAD_COUNT = 1;
    private static final int ROAD_MAP_COUNT = 1;
    private static final String TAG = "AIhdUtils";

    private AIhdUtils() {
    }

    @JvmStatic
    public static final AihdSourceInfo checkAndGetSourceFromPipeline(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1);
        Intrinsics.checkNotNullExpressionValue(num, "inSrcRoadCnt");
        if (checkInputSourceRoadCntError(num.intValue(), iPluginArgumentsAccessor)) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkInputSourceRoadCntError");
            return null;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor)) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkInputSourceMapCntError");
            return null;
        }
        int sum = Arrays.stream(iArr).sum();
        int[][] iArr2 = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkInputSourceMapIndexError(iArr2, iPluginArgumentsAccessor, sum)) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkInputSourceMapIndexError");
            return null;
        }
        Intrinsics.checkNotNull(iArr2);
        int i = iArr2[0][0];
        if (checkInputSourceMapPackageError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null), iPluginArgumentsAccessor, sum, i)) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkInputSourceMapPackageError");
            return null;
        }
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (checkInputSourceMapError(objArr, iPluginArgumentsAccessor, sum)) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkInputSourceMapError");
            return null;
        }
        Intrinsics.checkNotNull(objArr);
        Object obj = objArr[i];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Bitmap");
        Bitmap bitmap = (Bitmap) obj;
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (checkInputSourceMapWidthError(iArr3, iPluginArgumentsAccessor, sum)) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkInputSourceMapWidthError");
            return null;
        }
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (checkInputSourceMapHeightError(iArr4, iPluginArgumentsAccessor, sum)) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkInputSourceMapHeightError");
            return null;
        }
        int i2 = iArr3[i];
        int i3 = iArr4[i];
        Integer num2 = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, -1);
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        Intrinsics.checkNotNullExpressionValue(num2, "outMapCnt");
        if (checkOutputSourceMapIndexError(iArr5, iPluginArgumentsAccessor, num2.intValue())) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkOutputSourceMapIndexError");
            return null;
        }
        int i4 = iArr5[0];
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (checkOutputSourceMapError(objArr2, iPluginArgumentsAccessor, num2.intValue())) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkOutputSourceMapError");
            return null;
        }
        Intrinsics.checkNotNull(objArr2);
        Object obj2 = objArr2[i4];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Bitmap");
        Bitmap bitmap2 = (Bitmap) obj2;
        if (checkSourceError(bitmap, bitmap2, iPluginArgumentsAccessor)) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkSourceError");
            return null;
        } else if (checkOutputSourceMapWidthError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null), iPluginArgumentsAccessor, num2.intValue())) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkOutputSourceMapWidthError");
            return null;
        } else if (checkOutputSourceMapHeightError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null), iPluginArgumentsAccessor, num2.intValue())) {
            cj0.c(TAG, "[checkAndGetSourceFromPipeline] checkOutputSourceMapHeightError");
            return null;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 0);
            AihdSourceInfo aihdSourceInfo = new AihdSourceInfo();
            aihdSourceInfo.setSrcBitmap(bitmap);
            aihdSourceInfo.setDstBitmap(bitmap2);
            return aihdSourceInfo;
        }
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
    private static final Integer getIntArrayArg(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, int i) {
        Object obj;
        Integer num;
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(str, null);
            if (iArr != null) {
                num = Integer.valueOf(iArr[i]);
            } else {
                num = null;
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            jb5.a("[getArrayArg] error, key is ", str, PluginArgumentsAccessorExtKt.TAG, r5);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        return num2;
    }

    @JvmStatic
    public static final boolean requireSingleBitmapOutput(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        boolean z = false;
        Integer intArrayArg = getIntArrayArg(iPluginArgumentsAccessor, Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, 0);
        Integer intArrayArg2 = getIntArrayArg(iPluginArgumentsAccessor, Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, 0);
        if (intArrayArg == null || intArrayArg2 == null || intArrayArg.intValue() <= 0 || intArrayArg2.intValue() <= 0) {
            cj0.f(TAG, "[requireSingleBitmapOutput] can't do it because there are no valid input size", null);
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr != null) {
            if (iArr.length == 0) {
                z = true;
            }
            if (!z) {
                iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
            }
        }
        Pair<Integer, Integer> resize = resize(iPluginArgumentsAccessor, intArrayArg.intValue(), intArrayArg2.intValue());
        cj0.c(TAG, "[requireSingleBitmapOutput] inputSource:" + intArrayArg + " x " + intArrayArg2 + ", after resize :" + resize);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{resize.getFirst().intValue()});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{resize.getSecond().intValue()});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        return true;
    }

    @JvmStatic
    private static final Pair<Integer, Integer> resize(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        Pair<Integer, Integer> pair;
        Bitmap bitmap = (Bitmap) iPluginArgumentsAccessor.getArg("img", null);
        if (bitmap == null) {
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Object arg = iPluginArgumentsAccessor.getArg(Constant.UP_SCALE, Float.valueOf(1.0f));
        Intrinsics.checkNotNullExpressionValue(arg, "accessor.getArg(Constant.UP_SCALE, 1f)");
        float floatValue = ((Number) arg).floatValue();
        Object arg2 = iPluginArgumentsAccessor.getArg(Constant.AIHD_FUNCTION_TYPE, 0);
        Intrinsics.checkNotNullExpressionValue(arg2, "accessor.getArg(Constant.AIHD_FUNCTION_TYPE, 0)");
        int intValue = ((Number) arg2).intValue();
        if (intValue != 1) {
            if (intValue != 2) {
                float f = (float) 4;
                pair = new Pair<>(Integer.valueOf((int) (((float) width) * floatValue * f)), Integer.valueOf((int) (((float) height) * floatValue * f)));
            } else {
                float f2 = (float) 2;
                pair = new Pair<>(Integer.valueOf((int) (((float) width) * floatValue * f2)), Integer.valueOf((int) (((float) height) * floatValue * f2)));
            }
        } else if (((float) Math.max(i, i2)) > AIHD_V2_SIZE_THRESHOLD) {
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            float max = (float) Math.max(width, height);
            float min = Math.min(4.0f * max, (float) AIHD_V2_SIZE_THRESHOLD) / max;
            pair = new Pair<>(Integer.valueOf((int) (((float) width) * min)), Integer.valueOf((int) (((float) height) * min)));
        }
        StringBuilder a2 = bl2.a("[setOutputArguments] before: [", i, ", ", i2, "] after: [");
        a2.append(pair.getFirst().intValue());
        a2.append(", ");
        a2.append(pair.getSecond().intValue());
        a2.append(']');
        cj0.c(TAG, a2.toString());
        return pair;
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
        Pair<Integer, Integer> resize = resize(iPluginArgumentsAccessor, iArr2[0], iArr3[0]);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{resize.getFirst().intValue()});
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{resize.getSecond().intValue()});
        return true;
    }

    @JvmStatic
    public static final void setResultInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "");
    }
}
