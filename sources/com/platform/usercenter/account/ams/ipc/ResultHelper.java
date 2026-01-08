package com.platform.usercenter.account.ams.ipc;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.yn;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResultHelper.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JD\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0014J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0004H\u0007J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0010J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0007J \u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0004H\u0007J\u0018\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0018H\u0007J \u0010!\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\"\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/ResultHelper;", "", "()V", ResultHelper.KEY_INTENT, "", "KEY_MSG", ResultHelper.KEY_RESULT, ResultHelper.KEY_RESULT_RECEIVER, ResultHelper.KEY_SDK_CONFIG, "sdkConfigInjector", "Lcom/platform/usercenter/account/ams/ipc/IAcSdkConfigInjector;", "analyzeResult", "", "code", "", "result", "Landroid/os/Bundle;", "success", "Lkotlin/Function1;", "error", "Lkotlin/Function2;", "getFailResult", "errorMsg", "getJumpAction", "Landroid/content/Intent;", "data", "getSuccessResult", "sendFailResult", Constants.METHOD_CALLBACK, "Landroid/os/ResultReceiver;", NotificationCompat.CATEGORY_MESSAGE, "sendJumpAction", Constants.MessagerConstants.INTENT_KEY, "sendResult", "sendSuccessResult", "setSdkConfigInjector", "configInjector", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ResultHelper {
    public static final ResultHelper INSTANCE = new ResultHelper();
    public static final String KEY_INTENT = "KEY_INTENT";
    public static final String KEY_MSG = "Message";
    public static final String KEY_RESULT = "KEY_RESULT";
    public static final String KEY_RESULT_RECEIVER = "KEY_RESULT_RECEIVER";
    public static final String KEY_SDK_CONFIG = "KEY_SDK_CONFIG";
    private static IAcSdkConfigInjector sdkConfigInjector;

    private ResultHelper() {
    }

    @JvmStatic
    public static final Bundle getFailResult(String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        Bundle bundle = new Bundle();
        bundle.putString(KEY_MSG, str);
        return bundle;
    }

    @JvmStatic
    public static final Bundle getSuccessResult(String str) {
        return yn.a(KEY_RESULT, str);
    }

    @JvmStatic
    public static final void sendFailResult(ResultReceiver resultReceiver, int i, String str) {
        Intrinsics.checkNotNullParameter(resultReceiver, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        sendResult(resultReceiver, i, getFailResult(str));
    }

    @JvmStatic
    public static final void sendJumpAction(ResultReceiver resultReceiver, Intent intent) {
        Intrinsics.checkNotNullParameter(resultReceiver, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        String uri = intent.toUri(1);
        Bundle bundle = new Bundle();
        bundle.putString(KEY_INTENT, uri);
        sendResult(resultReceiver, InnerResponseConstant.CODE_START_ACTIVITY, bundle);
    }

    @JvmStatic
    public static final void sendResult(ResultReceiver resultReceiver, int i, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(resultReceiver, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(bundle, "result");
        IAcSdkConfigInjector iAcSdkConfigInjector = sdkConfigInjector;
        if (iAcSdkConfigInjector != null) {
            String sdkConfigJson = iAcSdkConfigInjector.getSdkConfigJson();
            if (sdkConfigJson == null || sdkConfigJson.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                bundle.putString(KEY_SDK_CONFIG, sdkConfigJson);
            }
        }
        resultReceiver.send(i, bundle);
    }

    @JvmStatic
    public static final void sendSuccessResult(ResultReceiver resultReceiver, Bundle bundle) {
        Intrinsics.checkNotNullParameter(resultReceiver, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(bundle, "result");
        sendResult(resultReceiver, ResponseEnum.SUCCESS.getCode(), bundle);
    }

    @JvmStatic
    public static final void setSdkConfigInjector(IAcSdkConfigInjector iAcSdkConfigInjector) {
        Intrinsics.checkNotNullParameter(iAcSdkConfigInjector, "configInjector");
        sdkConfigInjector = iAcSdkConfigInjector;
    }

    public final void analyzeResult(int i, Bundle bundle, Function1<? super Bundle, Unit> function1, Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(bundle, "result");
        Intrinsics.checkNotNullParameter(function1, "success");
        Intrinsics.checkNotNullParameter(function2, "error");
        if (i == ResponseEnum.SUCCESS.getCode()) {
            function1.invoke(bundle);
            return;
        }
        String string = bundle.getString(KEY_MSG);
        if (string == null) {
            string = "none msg";
        }
        function2.invoke(Integer.valueOf(i), string);
    }

    public final Intent getJumpAction(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "data");
        String string = bundle.getString(KEY_INTENT);
        if (string == null) {
            return null;
        }
        try {
            return Intent.parseUri(string, 1);
        } catch (Exception unused) {
            return null;
        }
    }
}
