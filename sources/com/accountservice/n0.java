package com.accountservice;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.backup.sdk.common.utils.Constants;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.platform.usercenter.sdk.verifysystembasic.data.AcOperateType;
import com.platform.usercenter.sdk.verifysystembasic.data.AcResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.AcVerifyResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyParam;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcApkInfoUtil.kt */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ(\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/platform/usercenter/sdk/verifysystembasic/utils/AcApkInfoUtil;", "", "()V", "mCallBack", "Lcom/platform/usercenter/sdk/verifysystembasic/callback/VerifySysCallBack;", "mHandler", "com/platform/usercenter/sdk/verifysystembasic/utils/AcApkInfoUtil$mHandler$1", "Lcom/platform/usercenter/sdk/verifysystembasic/utils/AcApkInfoUtil$mHandler$1;", "mParam", "Lcom/platform/usercenter/sdk/verifysystembasic/data/VerifyParam;", "checkHasMetaInfo", "", "context", "Landroid/content/Context;", "pkgName", "", "getDataNullResult", "Lcom/platform/usercenter/sdk/verifysystembasic/data/AcVerifyResultData;", "isIntentAvailable", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "mappingToParamConfig", "Lcom/platform/usercenter/sdk/verifysystembasic/data/VerifyBusinessParamConfig;", "param", "parseResultData", "data", "Lcom/platform/usercenter/sdk/verifysystembasic/data/AcResultData;", "startAccountApk", "", "activity", "callBack", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class n0 {
    public static VerifySysCallBack b;
    public static VerifyParam c;

    /* renamed from: a  reason: collision with root package name */
    public static final n0 f439a = new n0();
    public static final a d = new a(Looper.getMainLooper());

    /* compiled from: AcApkInfoUtil.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/platform/usercenter/sdk/verifysystembasic/utils/AcApkInfoUtil$mHandler$1", "Landroid/os/Handler;", "handleMessage", "", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            Integer num;
            String str2;
            int i;
            String str3;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            VerifySysCallBack verifySysCallBack = n0.b;
            if (verifySysCallBack == null) {
                AcLogUtil.e("ApkInfoUtil", "mCallBack is null");
                return;
            }
            if (!message.getData().isEmpty()) {
                AcLogUtil.i("ApkInfoUtil", "msg data: " + message.getData());
            }
            Bundle data = message.getData();
            String str4 = null;
            if (data != null) {
                str = data.getString(AcConstants.KEY_REQUEST_INTENT_EXTRA_VERIFY_RESULT);
            } else {
                str = null;
            }
            AcResultData acResultData = (AcResultData) AcJsonUtils.stringToClass(str, AcResultData.class);
            if (acResultData == null) {
                AcLogUtil.e("ApkInfoUtil", "data is null");
                AcVerifyResultData acVerifyResultData = new AcVerifyResultData();
                VerifyParam verifyParam = n0.c;
                if (verifyParam != null) {
                    str2 = verifyParam.getOperateType();
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, AcOperateType.COMPLETE_TYPE)) {
                    i = ResponseEnum.COMPLETE_RESULT_CODE_FAILED.getCode();
                } else {
                    i = ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode();
                }
                acVerifyResultData.setCode(i);
                acVerifyResultData.setMsg("data is null");
                VerifyParam verifyParam2 = n0.c;
                if (verifyParam2 != null) {
                    str3 = verifyParam2.getBusinessId();
                } else {
                    str3 = null;
                }
                acVerifyResultData.setBusinessId(str3);
                VerifyParam verifyParam3 = n0.c;
                if (verifyParam3 != null) {
                    str4 = verifyParam3.getRequestCode();
                }
                acVerifyResultData.setRequestCode(str4);
                verifySysCallBack.callBack(acVerifyResultData);
                return;
            }
            Intrinsics.checkNotNullParameter(acResultData, "data");
            ResponseEnum responseEnum = ResponseEnum.VERIFY_RESULT_CODE_FAILED;
            int code = responseEnum.getCode();
            int code2 = responseEnum.getCode();
            String remark = responseEnum.getRemark();
            String code3 = acResultData.getCode();
            if (Intrinsics.areEqual(code3, AcConstants.VERIFY_RESULT_CODE_CANCEL)) {
                ResponseEnum responseEnum2 = ResponseEnum.VERIFY_RESULT_CODE_CANCEL;
                code = responseEnum2.getCode();
                code2 = responseEnum2.getCode();
                remark = responseEnum2.getRemark();
            } else if (Intrinsics.areEqual(code3, AcConstants.VERIFY_RESULT_CODE_FAILED)) {
                code = responseEnum.getCode();
                code2 = responseEnum.getCode();
                remark = responseEnum.getRemark();
            } else if (Intrinsics.areEqual(code3, AcConstants.COMPLETE_RESULT_CODE_CANCEL)) {
                ResponseEnum responseEnum3 = ResponseEnum.COMPLETE_RESULT_CODE_CANCEL;
                code = responseEnum3.getCode();
                code2 = responseEnum3.getCode();
                remark = responseEnum3.getRemark();
            } else if (Intrinsics.areEqual(code3, AcConstants.COMPLETE_RESULT_CODE_FAILED)) {
                ResponseEnum responseEnum4 = ResponseEnum.COMPLETE_RESULT_CODE_FAILED;
                code = responseEnum4.getCode();
                code2 = responseEnum4.getCode();
                remark = responseEnum4.getRemark();
            } else if (Intrinsics.areEqual(code3, AcConstants.COMPLETE_RESULT_CODE_EXIST)) {
                ResponseEnum responseEnum5 = ResponseEnum.COMPLETE_RESULT_CODE_EXIST;
                code = responseEnum5.getCode();
                code2 = responseEnum5.getCode();
                remark = responseEnum5.getRemark();
            }
            try {
                String originalCode = acResultData.getOriginalCode();
                if (originalCode != null) {
                    num = Integer.valueOf(Integer.parseInt(originalCode));
                } else {
                    num = null;
                }
                Intrinsics.checkNotNull(num);
                code2 = num.intValue();
            } catch (Exception e) {
                AcLogUtil.e("ApkInfoUtil", "originalCode parseInt error", e);
            }
            if (Intrinsics.areEqual(AcConstants.VERIFY_RESULT_CODE_SUCCESS, acResultData.getCode()) || Intrinsics.areEqual(AcConstants.COMPLETE_RESULT_CODE_SUCCESS, acResultData.getCode())) {
                ResponseEnum responseEnum6 = ResponseEnum.SUCCESS;
                code = responseEnum6.getCode();
                code2 = responseEnum6.getCode();
                remark = responseEnum6.getRemark();
            }
            if (code2 > 0) {
                remark = String.valueOf(acResultData.getMsg());
                code = code2;
            }
            AcVerifyResultData acVerifyResultData2 = new AcVerifyResultData();
            acVerifyResultData2.setCode(code);
            acVerifyResultData2.setMsg(remark);
            acVerifyResultData2.setBusinessId(acResultData.getBusinessId());
            acVerifyResultData2.setRequestCode(acResultData.getRequestCode());
            acVerifyResultData2.setTicket(acResultData.getTicket());
            verifySysCallBack.callBack(acVerifyResultData2);
            removeCallbacksAndMessages(null);
        }
    }

    @JvmStatic
    public static final boolean a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        boolean z = context.getPackageManager().getApplicationInfo(str, 128).metaData.getBoolean("verify_sdk_enable", false);
        AcLogUtil.i("ApkInfoUtil", "verifySdkEnable=" + z);
        return z;
    }
}
