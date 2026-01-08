package com.platform.usercenter.sdk.teenageauth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Messenger;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.accountservice.c;
import com.accountservice.c0;
import com.accountservice.m0;
import com.oplus.aiunit.vision.im3;
import com.oplus.backup.sdk.common.utils.Constants;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.AcCheckUpgradeRequest;
import com.platform.usercenter.account.ams.apis.beans.AcCheckUpgradeResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.data.AcAppInfo;
import com.platform.usercenter.common.net.newnet.AcIdSdkNetManager;
import com.platform.usercenter.common.net.newnet.data.AcIdSdkNetResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.sdk.AcCheckUpgradeUtil;
import com.platform.usercenter.sdk.teenageauth.AcIDTeenageVerifyAgent;
import com.platform.usercenter.sdk.verifysystembasic.data.AcInnerVerifyResultData;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes4.dex */
public class AcIDTeenageVerifyAgent implements AcITeenageVerifyAgent {
    private static final String TAG;

    private static AcApiResponse getCallBackResponse(ResponseEnum responseEnum) {
        return new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null);
    }

    public static /* synthetic */ void lambda$startTeenageVerifyForResult$0(Method method, Context context, String str, String str2, AcCallback acCallback, Context context2, AcIdSdkNetResponse acIdSdkNetResponse) {
        if (method == null) {
            AcLogUtil.w(TAG, "startTeenageVerifyForResult, method is null, not get intent ui.");
            startAccountOrCallbackNotSupport(context, str, str2, acCallback, context2);
        } else if (acIdSdkNetResponse != null && acIdSdkNetResponse.getCode() == -417006) {
            acCallback.call(getCallBackResponse(ResponseEnum.DEVICE_NETWORK_NO_AVAILABLE));
            AcLogUtil.e(TAG, "startTeenageVerifyForResult no network");
        } else if (acIdSdkNetResponse == null || !acIdSdkNetResponse.isSuccess() || acIdSdkNetResponse.getData() == null) {
            AcLogUtil.w(TAG, "startTeenageVerifyForResult, response error.");
            startAccountOrCallbackNotSupport(context, str, str2, acCallback, context2);
        } else {
            boolean isNeedUpgrade = ((AcCheckUpgradeResponse) acIdSdkNetResponse.getData()).isNeedUpgrade();
            boolean isContainValidData = ((AcCheckUpgradeResponse) acIdSdkNetResponse.getData()).isContainValidData();
            AcLogUtil.d(TAG, "startTeenageVerifyForResult, isNeedUpgrade = " + isNeedUpgrade + ", isContainValidData = " + isContainValidData);
            if (!isNeedUpgrade || !isContainValidData) {
                startAccountOrCallbackNotSupport(context, str, str2, acCallback, context2);
                return;
            }
            AcCheckUpgradeUtil.intentToUpgradeGuideActivity(method, context, (AcCheckUpgradeResponse) acIdSdkNetResponse.getData());
            acCallback.call(getCallBackResponse(ResponseEnum.TEENATE_VERIFY_NEED_UPGRADE_GUIDE));
        }
    }

    public static /* synthetic */ void lambda$startTeenageVerifyForResult$1(Context context, Context context2, String str, String str2, AcCallback acCallback) {
        Method findIntentUpgradeGuideMethod = AcCheckUpgradeUtil.findIntentUpgradeGuideMethod();
        AcIdSdkNetManager instance = AcIdSdkNetManager.getInstance(context);
        AcThreadPoolUtils.runOnMainThread(new Runnable(findIntentUpgradeGuideMethod, context2, str, str2, acCallback, context, instance.retrofitCallSync(((c) instance.getAcNetRequestService(c.class)).a("", "", new AcCheckUpgradeRequest("child")))) { // from class: com.oplus.aiunit.vision.or

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Method f8173a;
            public final /* synthetic */ Context b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ AcCallback e;
            public final /* synthetic */ Context f;
            public final /* synthetic */ AcIdSdkNetResponse g;

            {
                this.f8173a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AcIDTeenageVerifyAgent.lambda$startTeenageVerifyForResult$0(this.f8173a, this.b, this.c, this.d, this.e, this.f, this.g);
            }
        });
    }

    private static void startAccountOrCallbackNotSupport(Context context, String str, String str2, @NonNull AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback, Context context2) {
        List<ResolveInfo> list;
        boolean z;
        String a2 = c0.a(context2);
        Intent intent = new Intent(AcConstants.getTeenageActionStr());
        intent.setPackage(a2);
        m0 m0Var = m0.f434a;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        PackageManager packageManager = context2.getApplicationContext().getPackageManager();
        Integer num = null;
        if (packageManager != null) {
            list = packageManager.queryIntentActivities(intent, 65536);
        } else {
            list = null;
        }
        if (list != null) {
            num = Integer.valueOf(list.size());
        }
        Intrinsics.checkNotNull(num);
        if (num.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !m0.a(context2, a2)) {
            acCallback.call(getCallBackResponse(ResponseEnum.TEENATE_APP_VERSION_NOT_SUPPORT));
            AcLogUtil.e(TAG, "not supprot teenage verify");
            return;
        }
        AcLogUtil.i(TAG, "startTeenageVerifyForResult apk");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(context, "activity");
        Intrinsics.checkNotNullParameter(str2, "scene");
        Intrinsics.checkNotNullParameter(str, "app");
        Intrinsics.checkNotNullParameter(acCallback, "teenageCallback");
        m0.b = acCallback;
        intent.putExtra(AcConstants.KEY_MESSENGER, new Messenger(m0.c));
        intent.putExtra(AcConstants.KEY_SCENE_PARAM, str2);
        intent.putExtra(AcConstants.KEY_PACKAGE_PARAM, str);
        intent.putExtra(AcConstants.getExtraNameAppInfoXor8(), AcAppInfo.toJson(AcAppInfo.getAppInfo(context)));
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            context.startActivity(intent);
        } catch (Exception e) {
            AcLogUtil.e("ApkInfoUtil", "startAccountApkForTeenage", e);
            AcInnerVerifyResultData acInnerVerifyResultData = new AcInnerVerifyResultData(AcConstants.TEENAGE_VERIFY_RESULT_CODE_FAILED, e.getMessage(), null, 4, null);
            Intrinsics.checkNotNullParameter(acCallback, "callBack");
            acCallback.call(new AcApiResponse<>(ResponseEnum.TEENATE_VERIFY_RESULT_CODE_FAILED.getCode(), acInnerVerifyResultData.getMsg(), new AcTeenagerVerifyResult("")));
        }
    }

    @Override // com.platform.usercenter.sdk.teenageauth.AcITeenageVerifyAgent
    public int getVersionCode() {
        return 10301;
    }

    @Override // com.platform.usercenter.sdk.teenageauth.AcITeenageVerifyAgent
    public String getVersionName() {
        return "1.3.1";
    }

    @Override // com.platform.usercenter.sdk.teenageauth.AcITeenageVerifyAgent
    public void startTeenageVerifyForResult(Context context, String str, String str2, @NonNull AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback) {
        AcLogUtil.i(TAG, "startOperateVerify");
        AcThreadPoolUtils.runOnWorkerThread(new im3(context.getApplicationContext(), context, str, str2, acCallback));
    }
}
