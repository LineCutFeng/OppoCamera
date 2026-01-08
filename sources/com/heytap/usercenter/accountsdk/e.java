package com.heytap.usercenter.accountsdk;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.usercenter.accountsdk.agent.IAccountDelegate;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.heytap.usercenter.accountsdk.utils.UCAccountXor8Provider;
import com.platform.usercenter.tools.os.Version;

/* compiled from: UCAccountProviderHelper.java */
/* loaded from: classes6.dex */
public abstract class e implements IAccountDelegate {
    public static final String[] ACCOUNT_PROJECTION = {"accountName", "authToken"};
    protected Uri ACCOUNT_URI;

    public ContentProviderClient acquireContentProviderClient(Context context) {
        this.ACCOUNT_URI = Uri.parse(UCAccountXor8Provider.getProviderUrlUsercenterOpOpenXor8() + "/DBAccountEntity");
        if (Version.hasJellyBean()) {
            return context.getContentResolver().acquireUnstableContentProviderClient(this.ACCOUNT_URI);
        }
        return context.getContentResolver().acquireContentProviderClient(this.ACCOUNT_URI);
    }

    public abstract IpcAccountEntity constructByCursor(Cursor cursor);

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0061, code lost:
        if (com.platform.usercenter.tools.os.Version.hasN() != false) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00bf, code lost:
        if (com.platform.usercenter.tools.os.Version.hasN() != false) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00c1, code lost:
        r9.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c5, code lost:
        r9.release();
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.heytap.usercenter.accountsdk.model.IpcAccountEntity defaultIpcHandle(@androidx.annotation.NonNull java.lang.String r12) {
        /*
        // Method dump skipped, instructions count: 292
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.usercenter.accountsdk.e.defaultIpcHandle(java.lang.String):com.heytap.usercenter.accountsdk.model.IpcAccountEntity");
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(@NonNull String str) {
        IpcAccountEntity defaultIpcHandle = defaultIpcHandle(str);
        if (defaultIpcHandle == null || TextUtils.isEmpty(defaultIpcHandle.authToken)) {
            return null;
        }
        return defaultIpcHandle;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public boolean isLogin(@NonNull String str) {
        IpcAccountEntity ipcEntity = ipcEntity(str);
        if (ipcEntity == null || TextUtils.isEmpty(ipcEntity.accountName) || TextUtils.isEmpty(ipcEntity.authToken)) {
            return false;
        }
        return true;
    }

    public abstract String name();

    public abstract String queryAccountCondition();

    public abstract String[] queryProjection();

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public void clearCache() {
    }
}
