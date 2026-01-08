package com.platform.usercenter.account.ams;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Keep;
import com.accountservice.b0;
import com.accountservice.l;
import com.accountservice.o;
import com.accountservice.z;
import com.heytap.usercenter.accountsdk.AccountAgent;
import com.heytap.usercenter.accountsdk.AccountAgentClient;
import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.oplus.aiunit.vision.nbe;
import com.platform.usercenter.account.ams.AcIDAccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.broadcast.AcIDAccountOperateReceiver;
import com.platform.usercenter.account.ams.clients.IAcAccountClient;
import com.platform.usercenter.common.constants.AccountLoginStatus;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.common.util.Submitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Keep
/* loaded from: classes4.dex */
public class AcIDAccountManager extends AcIAccountManager {
    private static final String TAG;
    private Context appContext;
    private AcAccountConfig idConfig;

    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a */
        public static AcIDAccountManager f16309a = new AcIDAccountManager();
    }

    public static AcIDAccountManager getInstance() {
        return a.f16309a;
    }

    private void initInMain(Context context, long j) {
        AcThreadPoolUtils.runInBlock(j, new Function1(context) { // from class: com.oplus.aiunit.vision.nr

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f7728a;

            {
                this.f7728a = r1;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AcIDAccountManager.lambda$initInMain$1(this.f7728a, (Submitter) obj);
            }
        });
    }

    public static /* synthetic */ void lambda$initInMain$0(Context context, Submitter submitter) {
        if (AccountAgentClient.get().getConfig() == null) {
            AccountAgentClient.get().init(new AccountSDKConfig.Builder().context(context).create());
        }
        AcLogUtil.i(TAG, "init in main thread finish");
        submitter.submit(null);
    }

    public static /* synthetic */ Unit lambda$initInMain$1(Context context, Submitter submitter) {
        AcLogUtil.i(TAG, "ready to init in main thread");
        AcThreadPoolUtils.runOnMainThread(new nbe(2, context, submitter));
        return null;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public AccountLoginStatus getAccountLoginStatus() {
        int a2 = b0.a(this.appContext);
        AcLogUtil.i(TAG, "getAccountLoginStatus " + a2);
        if (a2 == 1) {
            return AccountLoginStatus.LOGIN;
        }
        if (a2 == 2) {
            return AccountLoginStatus.LOGOUT;
        }
        if (AccountAgent.isLogin(this.appContext, "")) {
            return AccountLoginStatus.LOGIN;
        }
        return AccountLoginStatus.LOGOUT;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public Intent getAccountSettingIntent(Context context) {
        return AccountHelper.getUserCenterIntent(context);
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public IAcAccountClient getClient(String str) {
        Context context = this.appContext;
        if (context != null) {
            return new l(str, context);
        }
        throw new IllegalStateException("Please init context first!");
    }

    public AcAccountConfig getConfig() {
        return this.idConfig;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    @Deprecated
    public String getOldToken(Context context) {
        AcLogUtil.i(TAG, "getOldToken");
        return AccountAgent.getToken(context, "");
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public int getVersionCode() {
        return 10301;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public String getVersionName() {
        return "1.3.1";
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public void init(Context context, AcAccountConfig acAccountConfig) {
        if (this.appContext == null) {
            Context applicationContext = context.getApplicationContext();
            this.appContext = applicationContext;
            initInMain(applicationContext, acAccountConfig.timeout);
        }
        this.idConfig = acAccountConfig;
        AcAppHelper.init(this.appContext);
        z.b = true;
        AcLogUtil.i(TAG, "init by appId: ${config.appId}");
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public boolean isOpen() {
        return false;
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    @Deprecated
    public void refreshOldToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        AcLogUtil.i(TAG, "refreshOldToken");
        o.c.a(this.appContext).refreshToken(acCallback);
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public void registerLogoutCallback(ILogoutCallback iLogoutCallback) {
        AcLogUtil.i(TAG, "registerLogoutCallback");
        AcIDAccountOperateReceiver.f16310a.add(iLogoutCallback);
    }

    @Override // com.platform.usercenter.account.ams.AcIAccountManager
    public void unregisterLogoutCallback(ILogoutCallback iLogoutCallback) {
        AcLogUtil.i(TAG, "unregisterLogoutCallback");
        AcIDAccountOperateReceiver.f16310a.remove(iLogoutCallback);
    }
}
