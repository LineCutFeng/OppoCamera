package com.oplus.tbluniformeditor.plugins.imagequalityenhance;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.jb5;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PluginArgumentsAccessorExt.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\u001a$\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002\u001a\u0012\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001\u001a\u001c\u0010\r\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u001a,\u0010\u0010\u001a\u0004\u0018\u0001H\u0011\"\u0006\b\u0000\u0010\u0011\u0018\u0001*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0006H\b¢\u0006\u0002\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u0006*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0002\u0010\u0015\u001a!\u0010\u0016\u001a\u0004\u0018\u00010\u0006*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0002\u0010\u0017\u001a\n\u0010\u0018\u001a\u00020\n*\u00020\u000b\u001a\n\u0010\u0019\u001a\u00020\n*\u00020\u000b\u001a$\u0010\u001a\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003XT¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"TAG", "", "TARGET_SIZE", "", "resize", "Lkotlin/Pair;", "", "width", "height", "containsKey", "", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "key", "getAndCompare", "expect", "", "getArrayArg", ExifInterface.GPS_DIRECTION_TRUE, "index", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Ljava/lang/String;I)Ljava/lang/Object;", "getIntArg", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Ljava/lang/String;)Ljava/lang/Integer;", "getIntArrayArg", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Ljava/lang/String;I)Ljava/lang/Integer;", "requireSingleBitmapInput", "requireSingleBitmapOutput", "setTemporaryArrayArg", "value", "libimagequalityenhanceplugin_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "PluginArgumentsAccessorExt")
@SourceDebugExtension({"SMAP\nPluginArgumentsAccessorExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginArgumentsAccessorExt.kt\ncom/oplus/tbluniformeditor/plugins/imagequalityenhance/PluginArgumentsAccessorExt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1#2:165\n*E\n"})
/* loaded from: classes2.dex */
public final class PluginArgumentsAccessorExt {
    private static final String TAG = "PluginArgumentsAccessorExt";
    private static final float TARGET_SIZE = 4096.0f;

    public static final boolean containsKey(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        if (iPluginArgumentsAccessor.getArg(str, null) != null) {
            return true;
        }
        return false;
    }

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
            jb5.a("[getArrayArg] error, key is ", str, "PluginArgumentsAccessorExt", r5);
        }
        if (Result.m105isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    public static final Integer getIntArg(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Integer num = null;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl((Integer) iPluginArgumentsAccessor.getArg(str, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            jb5.a("[getIntArg] error, key is:", str, "PluginArgumentsAccessorExt", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num = obj;
        }
        return num;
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
            jb5.a("[getArrayArg] error, key is ", str, "PluginArgumentsAccessorExt", r5);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        return num2;
    }

    public static final boolean requireSingleBitmapInput(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        if (!getAndCompare(iPluginArgumentsAccessor, Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 1)) {
            cj0.f("PluginArgumentsAccessorExt", "[requireSingleBitmapInput] road count is invalid, value is:" + iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, null), null);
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
            cj0.f("PluginArgumentsAccessorExt", "[requireSingleBitmapOutput] can't do it because there are no valid input size", null);
            return false;
        }
        Object arg = iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        Intrinsics.checkNotNullExpressionValue(arg, "getArg<IntArray>(Constan…_SOURCE_MAP_FORMAT, null)");
        int[] iArr = (int[]) arg;
        if (iArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        Pair<Integer, Integer> resize = resize(intArrayArg.intValue(), intArrayArg2.intValue());
        cj0.c("PluginArgumentsAccessorExt", "[requireSingleBitmapOutput] inputSource:" + intArrayArg + " x " + intArrayArg2 + ", after resize :" + resize);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{resize.getFirst().intValue()});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{resize.getSecond().intValue()});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        return true;
    }

    private static final Pair<Integer, Integer> resize(int i, int i2) {
        float f;
        float f2 = TARGET_SIZE;
        if (i >= i2) {
            f = (float) Math.rint((double) ((((float) i2) * TARGET_SIZE) / ((float) i)));
        } else {
            f2 = (float) Math.rint((double) ((((float) i) * TARGET_SIZE) / ((float) i2)));
            f = 4096.0f;
        }
        return new Pair<>(Integer.valueOf((int) f2), Integer.valueOf((int) f));
    }

    public static final boolean setTemporaryArrayArg(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, Object obj, int i) {
        Object obj2;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            Result.Companion companion = Result.Companion;
            Object[] objArr = null;
            Object arg = iPluginArgumentsAccessor.getArg(str, null);
            if (arg instanceof Object[]) {
                objArr = (Object[]) arg;
            }
            if (objArr != null) {
                objArr[i] = obj;
            }
            obj2 = Result.m99constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
        if (r4 != null) {
            jb5.a("[setTemporaryArrayArg] error, key is ", str, "PluginArgumentsAccessorExt", r4);
        }
        if (Result.m102exceptionOrNullimpl(obj2) != null) {
            obj2 = Boolean.FALSE;
        }
        return ((Boolean) obj2).booleanValue();
    }
}
