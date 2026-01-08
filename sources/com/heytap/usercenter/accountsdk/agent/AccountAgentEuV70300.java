package com.heytap.usercenter.accountsdk.agent;

import android.database.Cursor;
import androidx.annotation.NonNull;
import com.heytap.usercenter.accountsdk.e;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.basic.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class AccountAgentEuV70300 extends AccountAgentV574 {
    private static final String TAG = "AccountAgentEuV70300";
    private final String[] queryTokenFields = new String[2];
    private final String[] queryUserFields;

    public AccountAgentEuV70300() {
        String[] strArr = {"accountName", "authToken"};
        String[] strArr2 = {"showUserName", "isNeed2Bind", "isNameModified", "ssoid", "avatar", "country"};
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            this.queryTokenFields[i] = strArr[i2];
            i++;
        }
        this.queryUserFields = new String[6];
        int i3 = 0;
        for (int i4 = 0; i4 < 6; i4++) {
            this.queryUserFields[i3] = strArr2[i4];
            i3++;
        }
    }

    private void transCursorByToken(Cursor cursor, @NonNull IpcAccountEntity ipcAccountEntity) {
        if (cursor != null && cursor.getCount() >= 1) {
            cursor.moveToFirst();
            ipcAccountEntity.accountName = cursor.getString(cursor.getColumnIndex(this.queryTokenFields[0]));
            ipcAccountEntity.authToken = cursor.getString(cursor.getColumnIndex(this.queryTokenFields[1]));
        }
    }

    private void transCursorByUserInfo(Cursor cursor, @NonNull IpcAccountEntity ipcAccountEntity) {
        boolean z;
        if (cursor != null) {
            boolean z2 = true;
            if (cursor.getCount() >= 1) {
                cursor.moveToFirst();
                ipcAccountEntity.showUserName = cursor.getString(cursor.getColumnIndex(this.queryUserFields[0]));
                if (cursor.getInt(cursor.getColumnIndex(this.queryUserFields[1])) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                ipcAccountEntity.isNeed2Bind = z;
                if (cursor.getInt(cursor.getColumnIndex(this.queryUserFields[2])) != 1) {
                    z2 = false;
                }
                ipcAccountEntity.isNameModified = z2;
                ipcAccountEntity.ssoid = cursor.getString(cursor.getColumnIndex(this.queryUserFields[3]));
                ipcAccountEntity.avatar = cursor.getString(cursor.getColumnIndex(this.queryUserFields[4]));
                ipcAccountEntity.country = cursor.getString(cursor.getColumnIndex(this.queryUserFields[5]));
            }
        }
    }

    @Override // com.heytap.usercenter.accountsdk.agent.AccountAgentV574, com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        return null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x0012 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x003c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:0x013c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x00a8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.heytap.usercenter.accountsdk.agent.AccountAgentEuV70300, com.heytap.usercenter.accountsdk.e] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13, types: [android.database.Cursor] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00eb A[Catch: Exception -> 0x00e7, TRY_LEAVE, TryCatch #10 {Exception -> 0x00e7, blocks: (B:41:0x00e3, B:45:0x00eb), top: B:76:0x00e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x014a A[Catch: Exception -> 0x0146, TRY_LEAVE, TryCatch #11 {Exception -> 0x0146, blocks: (B:61:0x0142, B:65:0x014a), top: B:78:0x0142 }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.heytap.usercenter.accountsdk.e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.heytap.usercenter.accountsdk.model.IpcAccountEntity defaultIpcHandle(@androidx.annotation.NonNull java.lang.String r22) {
        /*
        // Method dump skipped, instructions count: 369
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.usercenter.accountsdk.agent.AccountAgentEuV70300.defaultIpcHandle(java.lang.String):com.heytap.usercenter.accountsdk.model.IpcAccountEntity");
    }

    @Override // com.heytap.usercenter.accountsdk.agent.AccountAgentV574, com.heytap.usercenter.accountsdk.e
    public String name() {
        return TAG;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.AccountAgentV574, com.heytap.usercenter.accountsdk.e
    public String queryAccountCondition() {
        String[] strArr = e.ACCOUNT_PROJECTION;
        return String.format("%s AND %s", String.format("(%s is not null)", strArr[0]), String.format("(%s is not null)", strArr[1]));
    }

    @Override // com.heytap.usercenter.accountsdk.agent.AccountAgentV574, com.heytap.usercenter.accountsdk.e
    public String[] queryProjection() {
        return this.queryTokenFields;
    }
}
