package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* compiled from: ArgsChecker.kt */
@SourceDebugExtension({"SMAP\nArgsChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArgsChecker.kt\ncom/oplus/gallery/plugins/slowmotion/utils/ArgsCheckerKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,174:1\n48#2,4:175\n*S KotlinDebug\n*F\n+ 1 ArgsChecker.kt\ncom/oplus/gallery/plugins/slowmotion/utils/ArgsCheckerKt\n*L\n170#1:175,4\n*E\n"})
/* loaded from: classes10.dex */
public final class e61 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f3557a = 0;

    /* compiled from: CoroutineExceptionHandler.kt */
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 ArgsChecker.kt\ncom/oplus/gallery/plugins/slowmotion/utils/ArgsCheckerKt\n*L\n1#1,110:1\n172#2,2:111\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.Key key) {
            super(key);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public final void handleException(CoroutineContext coroutineContext, Throwable th) {
            Log.e("ArgsChecker", "ScopeDomain: ", th);
        }
    }

    static {
        new a(CoroutineExceptionHandler.Key);
    }

    public static final String a(int i) {
        if (i == 0) {
            return "slowmotion_plugin success";
        }
        if (i == 1) {
            return "slowmotion_plugin fail";
        }
        if (i == 2) {
            return "slowmotion_plugin cmd error";
        }
        switch (i) {
            case 100:
                return "slowmotion_plugin input file error";
            case 101:
                return "slowmotion_plugin input file provider authority error";
            case 102:
                return "slowmotion_plugin output file dir error";
            case 103:
                return "slowmotion_plugin time out";
            case 104:
                return "slowmotion_plugin user cancel";
            case 105:
                return "slowmotion_plugin needClear error";
            default:
                return "slowmotion_plugin unknown error";
        }
    }

    public static final int b(String str, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object obj;
        Integer num;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(str, null);
            if (iArr != null) {
                num = Integer.valueOf(iArr[0]);
            } else {
                num = null;
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            cj0.f("ArgsChecker", "[getArrayArg] error, key is ".concat(str), r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        Integer num3 = num2;
        if (num3 != null) {
            return num3.intValue();
        }
        return 1;
    }

    public static final void c(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, a(i));
    }
}
