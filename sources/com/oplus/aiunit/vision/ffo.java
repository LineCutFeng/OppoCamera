package com.oplus.aiunit.vision;

import android.webkit.JavascriptInterface;
import com.customer.feedback.sdk.FeedbackThirdWebManager;
import com.customer.feedback.sdk.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ffo {
    @JavascriptInterface
    public final String invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "method");
        LogUtil.d("ThirdWebJsInterface", "invoke ->method:" + str);
        String invoke = FeedbackThirdWebManager.getInstance().invoke(str);
        Intrinsics.checkNotNullExpressionValue(invoke, "getInstance().invoke(method)");
        return invoke;
    }

    @JavascriptInterface
    public final String invokeWithParams(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "method");
        Intrinsics.checkNotNullParameter(str2, "params");
        LogUtil.d("ThirdWebJsInterface", "invokeWithParams ->method:" + str + ";params:" + str2);
        String invokeWithParams = FeedbackThirdWebManager.getInstance().invokeWithParams(str, str2);
        Intrinsics.checkNotNullExpressionValue(invokeWithParams, "getInstance().invokeWithParams(method, params)");
        return invokeWithParams;
    }
}
