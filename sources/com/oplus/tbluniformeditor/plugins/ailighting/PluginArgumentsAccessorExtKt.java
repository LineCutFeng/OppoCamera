package com.oplus.tbluniformeditor.plugins.ailighting;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.jb5;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PluginArgumentsAccessorExt.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a,\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0006\b\u0000\u0010\t\u0018\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\b¢\u0006\u0002\u0010\f\u001a!\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u000e\u001a\f\u0010\u000f\u001a\u00020\u0003*\u0004\u0018\u00010\u0004\u001a\n\u0010\u0010\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0011\u001a\u00020\u0003*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"TAG", "", "getAndCompare", "", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "key", "expect", "", "getArrayArg", ExifInterface.GPS_DIRECTION_TRUE, "index", "", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Ljava/lang/String;I)Ljava/lang/Object;", "getIntArrayArg", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Ljava/lang/String;I)Ljava/lang/Integer;", "isCommandValid", "requireSingleBitmapInput", "requireSingleBitmapOutput", "libailightingplugin_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PluginArgumentsAccessorExtKt {
    public static final String TAG = "PluginArgumentsAccessorExt";

    public static final boolean getAndCompare(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, Object obj) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return Intrinsics.areEqual(iPluginArgumentsAccessor.getArg(str, null), obj);
    }

    public static final /* synthetic */ <T> T getArrayArg(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, int i) {
        T t;
        Object obj;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            Result.Companion companion = Result.Companion;
            Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(str, null);
            if (objArr != null) {
                obj = objArr[i];
            } else {
                obj = null;
            }
            Intrinsics.reifiedOperationMarker(2, ExifInterface.GPS_DIRECTION_TRUE);
            t = (T) Result.m99constructorimpl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t = (T) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(t);
        if (r5 != null) {
            jb5.a("[getArrayArg] error, key is ", str, TAG, r5);
        }
        if (Result.m105isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    public static final Integer getIntArrayArg(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, int i) {
        Object obj;
        Integer num;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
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
            jb5.a("[getArrayArg] error, key is ", str, TAG, r5);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        return num2;
    }

    public static final boolean isCommandValid(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[isCommandValid] argumentsAccessor is null", null);
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        cj0.c(TAG, "[isCommandValid] command=" + str);
        return Intrinsics.areEqual(str, Constant.AI_LIGHTING_CMD_START);
    }

    public static final boolean requireSingleBitmapInput(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        if (!getAndCompare(iPluginArgumentsAccessor, Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 1)) {
            cj0.f(TAG, "[requireSingleBitmapInput] road count is invalid, value is:" + iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, null), null);
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        return true;
    }

    public static final boolean requireSingleBitmapOutput(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Integer intArrayArg = getIntArrayArg(iPluginArgumentsAccessor, Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, 0);
        Integer intArrayArg2 = getIntArrayArg(iPluginArgumentsAccessor, Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, 0);
        if (intArrayArg == null || intArrayArg2 == null || intArrayArg.intValue() <= 0 || intArrayArg2.intValue() <= 0) {
            cj0.f(TAG, "[requireSingleBitmapOutput] can't do it because there are no valid input size", null);
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr != null) {
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, new int[]{iArr[0]});
            }
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{intArrayArg.intValue()});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{intArrayArg2.intValue()});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        return true;
    }
}
