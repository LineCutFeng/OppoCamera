package com.heytap.usercenter.accountsdk.agent;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.service.accountsdk.AccountService;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

@Keep
/* loaded from: classes6.dex */
public class AccountAgentBefore300 implements IAccountDelegate {
    private static final String TAG = "AccountAgentBefore300";

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(@NonNull String str) {
        String tokenByProvider = AccountService.getTokenByProvider(BaseApp.mContext, str);
        if (!TextUtils.isEmpty(tokenByProvider)) {
            IpcAccountEntity ipcAccountEntity = new IpcAccountEntity();
            ipcAccountEntity.authToken = tokenByProvider;
            ipcAccountEntity.accountName = AccountService.getNameByProvider(BaseApp.mContext, str);
            return ipcAccountEntity;
        }
        UCLogUtil.i("userCenterIpc", "AccountAgentBefore300ipc data is null");
        return null;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public boolean isLogin(@NonNull String str) {
        return AccountService.isLogin(BaseApp.mContext, str);
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public void clearCache() {
    }
}
