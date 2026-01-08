package com.heytap.usercenter.accountsdk.agent;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.BaseApp;

/* compiled from: AccountDelegateHelper.java */
/* loaded from: classes6.dex */
public class a implements IAccountDelegate {

    /* renamed from: a  reason: collision with root package name */
    private static a f1576a;
    private volatile long b = -1;
    private volatile IpcAccountEntity c;
    private int d;

    public static synchronized IAccountDelegate a() {
        a aVar;
        synchronized (a.class) {
            if (f1576a == null) {
                f1576a = new a();
            }
            aVar = f1576a;
        }
        return aVar;
    }

    private IAccountDelegate b() {
        if (this.d == 0) {
            this.d = AccountHelper.getUserCenterVersionCode(BaseApp.mContext);
        }
        if (AccountHelper.isNewAccountPackage(BaseApp.mContext) || AccountHelper.isOPSAccountPackage(BaseApp.mContext)) {
            return new AccountAgentAdapter();
        }
        int i = this.d;
        Log.i("userCenterIpc", "uc version is " + i);
        if (i >= 81400) {
            return new AccountAgentV81400Adapter();
        }
        if (i >= 80100) {
            return new AccountAgentV80100();
        }
        if (i >= 70300) {
            return new AccountAgentV70300Adapter();
        }
        if (i >= 574) {
            return new AccountAgentV574();
        }
        if (i >= 420) {
            return new AccountAgentV420();
        }
        if (i >= 331) {
            return new AccountAgentV331();
        }
        if (i >= 320) {
            return new AccountAgentV320();
        }
        if (i >= 300) {
            return new AccountAgentV300();
        }
        return new AccountAgentBefore300();
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public void clearCache() {
        this.d = 0;
        this.b = -1;
        this.c = null;
        Log.i("userCenterIpc", "clean cache success");
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(@NonNull String str) {
        return a(str);
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public boolean isLogin(@NonNull String str) {
        if (this.d == 0) {
            this.d = AccountHelper.getUserCenterVersionCode(BaseApp.mContext);
        }
        if (this.d < 300) {
            return new AccountAgentBefore300().isLogin(str);
        }
        IpcAccountEntity a2 = a(str);
        if (a2 == null || TextUtils.isEmpty(a2.accountName) || TextUtils.isEmpty(a2.authToken)) {
            return false;
        }
        return true;
    }

    private IpcAccountEntity a(@NonNull String str) {
        if ((this.d < 300) || this.c == null || this.b == -1 || System.currentTimeMillis() - this.b > 180000) {
            Log.i("userCenterIpc", "get ipc remote data");
            clearCache();
            IpcAccountEntity ipcEntity = b().ipcEntity(str);
            if (ipcEntity != null) {
                this.b = System.currentTimeMillis() + 180000;
                this.c = ipcEntity;
            }
            return ipcEntity;
        }
        Log.i("userCenterIpc", "ipc data cache");
        return this.c;
    }
}
