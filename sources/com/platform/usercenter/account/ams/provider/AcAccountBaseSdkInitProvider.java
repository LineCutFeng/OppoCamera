package com.platform.usercenter.account.ams.provider;

import android.content.Context;
import android.content.IntentFilter;
import com.accountservice.e0;
import com.heytap.usercenter.accountsdk.utils.UCAccountSDKInitProvider;
import com.oplus.aiunit.vision.w8b;
import com.platform.usercenter.account.ams.broadcast.AcIDAccountOperateReceiver;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.thread.BackgroundExecutor;

/* loaded from: classes4.dex */
public class AcAccountBaseSdkInitProvider extends UCAccountSDKInitProvider {
    public void a() {
        Context context = getContext();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(AcConstants.getProviderUsercenterAccountLogoutXor8());
        intentFilter.addAction(AcConstants.ACTION_USERCENTER_ACCOUNT_LOGOUT);
        AcIDAccountOperateReceiver acIDAccountOperateReceiver = new AcIDAccountOperateReceiver();
        AcLogUtil.i("AcAccountBaseSdkInitProvider", "registerLogoutReceiver, SDK >= TIRAMISU");
        context.registerReceiver(acIDAccountOperateReceiver, intentFilter, "com.usercenter.permission.COMPONENT_SAFE", null, 2);
    }

    @Override // com.heytap.usercenter.accountsdk.utils.UCAccountSDKInitProvider, android.content.ContentProvider
    public boolean onCreate() {
        AcLogUtil.i("AcAccountBaseSdkInitProvider", "onCreate");
        AcAppHelper.init(getContext());
        BackgroundExecutor.getWorkExecutor().execute(new w8b(this, 7));
        AcChainManager.INSTANCE.setTraceStorage(new e0(getContext()));
        return super.onCreate();
    }
}
