package com.heytap.usercenter.accountsdk.agent;

import android.database.Cursor;
import androidx.annotation.NonNull;
import com.heytap.usercenter.accountsdk.e;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.basic.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class AccountAgentV70300 extends e {
    private static final String TAG = "AccountAgentV70300";
    private final String[] queryTokenFields = new String[2];
    private final String[] queryUserFields;

    public AccountAgentV70300() {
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

    private void transCursorByToken(@NonNull Cursor cursor, @NonNull IpcAccountEntity ipcAccountEntity) {
        if (cursor.getCount() >= 1) {
            cursor.moveToFirst();
            ipcAccountEntity.accountName = cursor.getString(cursor.getColumnIndex(this.queryTokenFields[0]));
            ipcAccountEntity.authToken = cursor.getString(cursor.getColumnIndex(this.queryTokenFields[1]));
        }
    }

    private void transCursorByUserInfo(@NonNull Cursor cursor, @NonNull IpcAccountEntity ipcAccountEntity) {
        boolean z;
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

    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        return null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:75:0x0012 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x003c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x00fb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x00a4 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x009c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x009f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.heytap.usercenter.accountsdk.agent.AccountAgentV70300, com.heytap.usercenter.accountsdk.e] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v13, types: [android.database.Cursor] */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0098, code lost:
        if (r12 == 0) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00fb, code lost:
        if (r12 == 0) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00fd, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0100, code lost:
        if (r6 == null) goto L_0x010b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0108, code lost:
        if (android.text.TextUtils.isEmpty(r6.authToken) == false) goto L_0x010b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010b, code lost:
        r4 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x010c, code lost:
        r0 = new java.lang.StringBuilder();
        r0.append(name());
        r0.append(" constructByCursor = ");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x011d, code lost:
        if (r4 != null) goto L_0x0121;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x011f, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0121, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0122, code lost:
        r0.append(r1);
        com.platform.usercenter.tools.log.UCLogUtil.i("userCenterIpc", r0.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x012c, code lost:
        return r4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.heytap.usercenter.accountsdk.e, com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.heytap.usercenter.accountsdk.model.IpcAccountEntity ipcEntity(@androidx.annotation.NonNull java.lang.String r21) {
        /*
        // Method dump skipped, instructions count: 348
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.usercenter.accountsdk.agent.AccountAgentV70300.ipcEntity(java.lang.String):com.heytap.usercenter.accountsdk.model.IpcAccountEntity");
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String name() {
        return TAG;
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String queryAccountCondition() {
        String[] strArr = e.ACCOUNT_PROJECTION;
        return String.format("%s AND %s", String.format("(%s is not null)", strArr[0]), String.format("(%s is not null)", strArr[1]));
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String[] queryProjection() {
        return this.queryTokenFields;
    }
}
