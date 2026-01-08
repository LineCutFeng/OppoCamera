package com.platform.usercenter.sdk.verifysystembasic;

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
import com.accountservice.n0;
import com.oplus.backup.sdk.common.utils.Constants;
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
import com.platform.usercenter.sdk.verifysystembasic.AcIDVerifyAgent;
import com.platform.usercenter.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.platform.usercenter.sdk.verifysystembasic.data.AcInnerVerifyResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.AcOperateType;
import com.platform.usercenter.sdk.verifysystembasic.data.AcVerifyResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyBusinessParamConfig;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyParam;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@Keep
/* loaded from: classes4.dex */
public class AcIDVerifyAgent implements AcIVerifyAgent {
    private static final String TAG = "AcVerifyAgent";

    private static AcVerifyResultData getResultCode(ResponseEnum responseEnum, String str) {
        AcVerifyResultData acVerifyResultData = new AcVerifyResultData();
        acVerifyResultData.setCode(responseEnum.getCode());
        acVerifyResultData.setMsg(responseEnum.getRemark());
        acVerifyResultData.setBusinessId(str);
        return acVerifyResultData;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$startVerifyForResult$0(Method method, Activity activity, VerifyParam verifyParam, VerifySysCallBack verifySysCallBack, Context context, AcIdSdkNetResponse acIdSdkNetResponse) {
        if (method == null) {
            AcLogUtil.w(TAG, "startVerifyForResult, method is null, not get intent ui.");
            startAccountOrCallbackNotSupport(activity, verifyParam, verifySysCallBack, context);
        } else if (acIdSdkNetResponse != null && acIdSdkNetResponse.getCode() == -417006) {
            verifySysCallBack.callBack(getResultCode(ResponseEnum.DEVICE_NETWORK_NO_AVAILABLE, verifyParam.getBusinessId()));
            AcLogUtil.e(TAG, "startVerifyForResult no network");
        } else if (acIdSdkNetResponse == null || !acIdSdkNetResponse.isSuccess() || acIdSdkNetResponse.getData() == null) {
            AcLogUtil.w(TAG, "startVerifyForResult, response error.");
            startAccountOrCallbackNotSupport(activity, verifyParam, verifySysCallBack, context);
        } else {
            boolean isNeedUpgrade = ((AcCheckUpgradeResponse) acIdSdkNetResponse.getData()).isNeedUpgrade();
            boolean isContainValidData = ((AcCheckUpgradeResponse) acIdSdkNetResponse.getData()).isContainValidData();
            AcLogUtil.d(TAG, "startVerifyForResult, isNeedUpgrade = " + isNeedUpgrade + ", isContainValidData = " + isContainValidData);
            if (!isNeedUpgrade || !isContainValidData) {
                startAccountOrCallbackNotSupport(activity, verifyParam, verifySysCallBack, context);
                return;
            }
            AcCheckUpgradeUtil.intentToUpgradeGuideActivity(method, activity, (AcCheckUpgradeResponse) acIdSdkNetResponse.getData());
            verifySysCallBack.callBack(getResultCode(ResponseEnum.VERIFY_NEED_UPGRADE_GUIDE, verifyParam.getBusinessId()));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$startVerifyForResult$1(Context context, VerifyParam verifyParam, Activity activity, VerifySysCallBack verifySysCallBack) {
        Method findIntentUpgradeGuideMethod = AcCheckUpgradeUtil.findIntentUpgradeGuideMethod();
        AcIdSdkNetManager instance = AcIdSdkNetManager.getInstance(context);
        AcThreadPoolUtils.runOnMainThread(new Runnable(findIntentUpgradeGuideMethod, activity, verifyParam, verifySysCallBack, context, instance.retrofitCallSync(((c) instance.getAcNetRequestService(c.class)).a(verifyParam.getAppId(), verifyParam.getMk(), new AcCheckUpgradeRequest(AcCheckUpgradeUtil.TYPE_NORMAL)))) { // from class: com.oplus.aiunit.vision.qr

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Method f9129a;
            public final /* synthetic */ Activity b;
            public final /* synthetic */ VerifyParam c;
            public final /* synthetic */ VerifySysCallBack d;
            public final /* synthetic */ Context e;
            public final /* synthetic */ AcIdSdkNetResponse f;

            {
                this.f9129a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AcIDVerifyAgent.b(this.f9129a, this.b, this.c, this.d, this.e, this.f);
            }
        });
    }

    private static void startAccountOrCallbackNotSupport(@NonNull Activity activity, @NonNull VerifyParam verifyParam, @NonNull VerifySysCallBack verifySysCallBack, Context context) {
        List<ResolveInfo> list;
        boolean z;
        AcVerifyResultData acVerifyResultData;
        String a2 = c0.a(context);
        Intent intent = new Intent(AcConstants.getVerifyActionStr());
        intent.setPackage(a2);
        n0 n0Var = n0.f439a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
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
        if (!z || !n0.a(context, a2)) {
            verifySysCallBack.callBack(getResultCode(ResponseEnum.VERIFY_APP_VERSION_NOT_SUPPORT, verifyParam.getBusinessId()));
            AcLogUtil.e(TAG, "not supprot verify");
            return;
        }
        AcLogUtil.i(TAG, "startAccountApk");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(verifySysCallBack, "callBack");
        Intrinsics.checkNotNullParameter(verifyParam, "param");
        n0.b = verifySysCallBack;
        n0.c = verifyParam;
        intent.putExtra(AcConstants.getExtraNameAppInfoXor8(), AcAppInfo.toJson(AcAppInfo.getAppInfo(activity)));
        String str = AcConstants.KEY_VERIFY_PARAM;
        Intrinsics.checkNotNullParameter(verifyParam, "param");
        VerifyBusinessParamConfig create = new VerifyBusinessParamConfig.Builder().addUserToken(verifyParam.getUserToken()).bizk(verifyParam.getMk()).bizs(verifyParam.getMs()).businessId(verifyParam.getBusinessId()).appId(verifyParam.getAppId()).processToken(verifyParam.getProcessToken()).ssoId(verifyParam.getSsoId()).requestCode(verifyParam.getRequestCode()).operateType(verifyParam.getOperateType()).create();
        Intrinsics.checkNotNullExpressionValue(create, "Builder()\n            .a…pe)\n            .create()");
        intent.putExtra(str, create);
        intent.putExtra(AcConstants.KEY_MESSENGER, new Messenger(n0.d));
        if (!(activity instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            AcLogUtil.e("ApkInfoUtil", "startAccountApk", e);
            AcInnerVerifyResultData acInnerVerifyResultData = new AcInnerVerifyResultData(AcConstants.VERIFY_RESULT_CODE_FAILED, e.getMessage(), null, 4, null);
            String businessId = verifyParam.getBusinessId();
            String requestCode = verifyParam.getRequestCode();
            String operateType = verifyParam.getOperateType();
            Intrinsics.checkNotNullParameter(verifySysCallBack, "callBack");
            if (StringsKt__StringsJVMKt.equals(AcOperateType.VERIFY_TYPE, operateType, true)) {
                acVerifyResultData = new AcVerifyResultData(ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode(), acInnerVerifyResultData.getMsg(), null, businessId, requestCode);
            } else {
                acVerifyResultData = new AcVerifyResultData(ResponseEnum.COMPLETE_RESULT_CODE_FAILED.getCode(), acInnerVerifyResultData.getMsg(), null, businessId, requestCode);
            }
            verifySysCallBack.callBack(acVerifyResultData);
        }
    }

    @Override // com.platform.usercenter.sdk.verifysystembasic.AcIVerifyAgent
    public int getVersionCode() {
        return 10301;
    }

    @Override // com.platform.usercenter.sdk.verifysystembasic.AcIVerifyAgent
    public String getVersionName() {
        return "1.3.1";
    }

    @Override // com.platform.usercenter.sdk.verifysystembasic.AcIVerifyAgent
    public void startVerifyForResult(@NonNull Activity activity, @NonNull VerifyParam verifyParam, @NonNull VerifySysCallBack verifySysCallBack) {
        AcLogUtil.i(TAG, "startOperateVerify");
        AcThreadPoolUtils.runOnWorkerThread(new Runnable(activity.getApplicationContext(), verifyParam, activity, verifySysCallBack) { // from class: com.oplus.aiunit.vision.pr

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f8621a;
            public final /* synthetic */ VerifyParam b;
            public final /* synthetic */ Activity c;
            public final /* synthetic */ VerifySysCallBack d;

            {
                this.f8621a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AcIDVerifyAgent.a(this.f8621a, this.b, this.c, this.d);
            }
        });
    }
}
