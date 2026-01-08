package com.heytap.usercenter.accountsdk.agent;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.nearme.aidl.UserEntity;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

@Keep
/* loaded from: classes6.dex */
public class AccountAgentV300 implements IAccountDelegate {
    private static final String TAG = "AccountAgentV300";

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(@NonNull String str) {
        UserEntity userEntity = AccountPrefUtils.getUserEntity(BaseApp.mContext, null);
        if (userEntity != null) {
            IpcAccountEntity ipcAccountEntity = new IpcAccountEntity();
            ipcAccountEntity.authToken = userEntity.getAuthToken();
            ipcAccountEntity.accountName = userEntity.getUsername();
            return ipcAccountEntity;
        }
        UCLogUtil.i("userCenterIpc", "AccountAgentV300ipc data is null");
        return null;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public boolean isLogin(@NonNull String str) {
        IpcAccountEntity ipcEntity = ipcEntity(str);
        if (ipcEntity == null || TextUtils.isEmpty(ipcEntity.authToken) || TextUtils.isEmpty(ipcEntity.accountName)) {
            return false;
        }
        return true;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public void clearCache() {
    }
}
