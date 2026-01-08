package com.accountservice;

import android.content.Context;
import com.heytap.usercenter.accountsdk.AccountAgentClient;
import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.clients.IAcAccountClient;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.ApkInfoHelper;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import com.platform.usercenter.tools.os.UCRuntimeEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcBaseAccountClient.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016J\u001c\u0010\u000e\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016J\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0002\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/platform/usercenter/account/ams/clients/AcBaseAccountClient;", "Lcom/platform/usercenter/account/ams/clients/IAcAccountClient;", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", TriggerEvent.NOTIFICATION_TAG, "", "kotlin.jvm.PlatformType", "getH5Token", "", Constants.METHOD_CALLBACK, "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", "getSdkToken", "setEnv", "env", "", "isOpOverSea", "", "(ILjava/lang/Boolean;)V", "switchEnv", "(ILjava/lang/Boolean;)Z", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class k implements IAcAccountClient {

    /* renamed from: a  reason: collision with root package name */
    public Context f431a;
    public final String b = getClass().getSimpleName();

    public k(Context context) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        this.f431a = context;
    }

    public final void a(int i, Boolean bool) {
        try {
            Class<?> cls = Class.forName("com.platform.usercenter.env.AccountEnvSwitch");
            cls.getMethod("setEnv", Integer.TYPE, Boolean.TYPE).invoke(cls.newInstance(), Integer.valueOf(i), bool);
        } catch (Throwable th) {
            String str = this.b;
            Intrinsics.checkNotNullExpressionValue(str, TriggerEvent.NOTIFICATION_TAG);
            AcLogUtil.e(str, "find AccountEnvSwitch error! " + th);
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getH5Token(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        String str = this.b;
        Intrinsics.checkNotNullExpressionValue(str, TriggerEvent.NOTIFICATION_TAG);
        AcLogUtil.i(str, "getH5Token");
        o.c.a(this.f431a).getAccountTokenAsync(acCallback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getSdkToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        String str = this.b;
        Intrinsics.checkNotNullExpressionValue(str, TriggerEvent.NOTIFICATION_TAG);
        AcLogUtil.i(str, "getSdkToken");
        o.c.a(this.f431a).getAccountTokenAsync(acCallback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean switchEnv(int i, Boolean bool) {
        AccountSDKConfig.ENV env;
        boolean z;
        if (bool == null) {
            if (!UCDeviceInfoUtil.isRed(this.f431a) || !UCRuntimeEnvironment.sIsExp || ApkInfoHelper.getVersionCode(this.f431a, UCCommonXor8Provider.getPkgnameOpHtXor8()) < 82800) {
                z = false;
            } else {
                z = true;
            }
            String str = this.b;
            Intrinsics.checkNotNullExpressionValue(str, TriggerEvent.NOTIFICATION_TAG);
            AcLogUtil.i(str, "set isOverseaOp " + z);
            z.a(this.f431a).setDefaultEnv(z);
            a(i, Boolean.valueOf(z));
        } else {
            z.a(this.f431a).setDefaultEnv(bool.booleanValue());
            a(i, bool);
        }
        if (i == 1) {
            env = AccountSDKConfig.ENV.ENV_TEST_1;
        } else if (i == 2) {
            env = AccountSDKConfig.ENV.ENV_TEST_3;
        } else if (i == 3) {
            env = AccountSDKConfig.ENV.ENV_DEV;
        } else if (i != 4) {
            env = AccountSDKConfig.ENV.ENV_RELEASE;
        } else {
            env = AccountSDKConfig.ENV.ENV_PRE;
        }
        AccountSDKConfig config = AccountAgentClient.get().getConfig();
        if (config != null) {
            AccountAgentClient.get().init(config.newBuilder().env(env).setOverseaOp(bool).create());
        }
        String str2 = this.b;
        Intrinsics.checkNotNullExpressionValue(str2, TriggerEvent.NOTIFICATION_TAG);
        AcLogUtil.i(str2, "switchEnv env: " + i + ", realEnv: " + env + ", isOpOverSea: " + bool);
        return false;
    }
}
