package com.heytap.usercenter.accountsdk.agent;

import android.database.Cursor;
import androidx.annotation.NonNull;
import com.heytap.usercenter.accountsdk.e;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.basic.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class AccountAgentV70300Adapter extends e {
    private static final String TAG = "AccountAgentV70300Adapter";
    private final IAccountDelegate mAgent = new AccountAgentV70300();
    private final IAccountDelegate mAgentEu = new AccountAgentEuV70300();

    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        throw new UnsupportedOperationException("do not operator");
    }

    @Override // com.heytap.usercenter.accountsdk.e, com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(@NonNull String str) {
        IpcAccountEntity ipcEntity = this.mAgent.ipcEntity(str);
        if (ipcEntity != null) {
            return ipcEntity;
        }
        return this.mAgentEu.ipcEntity(str);
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String name() {
        return TAG;
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String queryAccountCondition() {
        throw new UnsupportedOperationException("do not operator");
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String[] queryProjection() {
        throw new UnsupportedOperationException("do not operator");
    }
}
