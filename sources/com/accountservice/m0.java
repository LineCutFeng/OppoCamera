package com.accountservice;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.backup.sdk.common.utils.Constants;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.sdk.teenageauth.AcTeenagerVerifyResult;
import com.platform.usercenter.sdk.verifysystembasic.data.AcResultData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcApkInfoUtil.kt */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0015\u001a\u00020\u0016J<\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0007R\u001c\u0010\u0003\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/platform/usercenter/sdk/teenageauth/utils/AcApkInfoUtil;", "", "()V", "mTeenageCallback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/sdk/teenageauth/AcTeenagerVerifyResult;", "teenageHandler", "com/platform/usercenter/sdk/teenageauth/utils/AcApkInfoUtil$teenageHandler$1", "Lcom/platform/usercenter/sdk/teenageauth/utils/AcApkInfoUtil$teenageHandler$1;", "checkHasTeenageMetaInfo", "", "context", "Landroid/content/Context;", "pkgName", "", "getTeenageDataNullResult", "isIntentAvailable", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "parseTeenageResultData", "data", "Lcom/platform/usercenter/sdk/verifysystembasic/data/AcResultData;", "startAccountApkForTeenage", "", "activity", "scene", "app", "teenageCallback", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class m0 {
    public static AcCallback<AcApiResponse<AcTeenagerVerifyResult>> b;

    /* renamed from: a  reason: collision with root package name */
    public static final m0 f434a = new m0();
    public static final a c = new a(Looper.getMainLooper());

    /* compiled from: AcApkInfoUtil.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/platform/usercenter/sdk/teenageauth/utils/AcApkInfoUtil$teenageHandler$1", "Landroid/os/Handler;", "handleMessage", "", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            Integer num;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback = m0.b;
            if (acCallback == null) {
                AcLogUtil.e("ApkInfoUtil", "mCallBack is null");
                return;
            }
            Bundle data = message.getData();
            if (data != null) {
                str = data.getString("KEY_REQUEST_INTENT_EXTRA_RESULT");
            } else {
                str = null;
            }
            AcResultData acResultData = (AcResultData) AcJsonUtils.stringToClass(str, AcResultData.class);
            if (acResultData == null) {
                AcLogUtil.e("ApkInfoUtil", "data is null");
                ResponseEnum responseEnum = ResponseEnum.TEENATE_VERIFY_RESULT_NULL;
                acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            Intrinsics.checkNotNullParameter(acResultData, "data");
            ResponseEnum responseEnum2 = ResponseEnum.TEENATE_VERIFY_RESULT_CODE_FAILED;
            int code = responseEnum2.getCode();
            int code2 = responseEnum2.getCode();
            String remark = responseEnum2.getRemark();
            if (Intrinsics.areEqual(acResultData.getCode(), AcConstants.TEENAGE_VERIFY_RESULT_CODE_CANCEL)) {
                ResponseEnum responseEnum3 = ResponseEnum.TEENATE_RESULT_CODE_CANCEL;
                code = responseEnum3.getCode();
                code2 = responseEnum3.getCode();
                remark = responseEnum3.getRemark();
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
            if (Intrinsics.areEqual(AcConstants.TEENAGE_VERIFY_RESULT_CODE_SUCCESS, acResultData.getCode())) {
                ResponseEnum responseEnum4 = ResponseEnum.SUCCESS;
                code = responseEnum4.getCode();
                code2 = responseEnum4.getCode();
                remark = responseEnum4.getRemark();
            }
            if (code2 > 0) {
                remark = String.valueOf(acResultData.getMsg());
                code = code2;
            }
            acCallback.call(new AcApiResponse<>(code, remark, new AcTeenagerVerifyResult(acResultData.getTicket())));
            removeCallbacksAndMessages(null);
        }
    }

    @JvmStatic
    public static final boolean a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        boolean z = context.getPackageManager().getApplicationInfo(str, 128).metaData.getBoolean("teenage_verify_sdk_enable", false);
        AcLogUtil.i("ApkInfoUtil", "teenage_verify_sdk_enable=" + z);
        return z;
    }
}
