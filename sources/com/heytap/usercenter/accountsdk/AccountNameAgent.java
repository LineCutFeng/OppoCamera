package com.heytap.usercenter.accountsdk;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.heytap.usercenter.accountsdk.helper.Constants;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.os.Version;

@Keep
@Deprecated
/* loaded from: classes6.dex */
public class AccountNameAgent {
    private static final String[] ACCOUNTNAME_PROJECTION = {"isNeed2Bind", "isNameModified", "showUserName", "accountName", "avatar"};
    private static final String[] ACCOUNTNAME_PROJECTION2 = {"isNeed2Bind", "isNameModified", "showUserName", "accountName"};
    private static final String TAG = "AccountNameAgent";

    public static ContentProviderClient acquireContentProviderClient(Context context, Uri uri) {
        if (Version.hasJellyBean()) {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }
        return context.getContentResolver().acquireContentProviderClient(uri);
    }

    private static AccountResult constructByCursor(Cursor cursor) {
        AccountResult accountResult = new AccountResult();
        if (cursor == null || cursor.getCount() < 1) {
            accountResult.setCanJump2Bind(false);
            accountResult.setOldUserName(null);
            accountResult.setResultCode(Constants.REQ_NO_SUPPORT_ACCOUNTNAME);
            accountResult.setResultMsg("usercenter low version");
        } else {
            cursor.moveToFirst();
            String[] strArr = ACCOUNTNAME_PROJECTION;
            accountResult.setNeedBind(values(cursor.getInt(cursor.getColumnIndex(strArr[0]))));
            accountResult.setNameModified(values(cursor.getInt(cursor.getColumnIndex(strArr[1]))));
            accountResult.setAccountName(cursor.getString(cursor.getColumnIndex(strArr[2])));
            accountResult.setOldUserName(cursor.getString(cursor.getColumnIndex(strArr[3])));
            if (cursor.getColumnIndex(strArr[4]) >= 0) {
                accountResult.setAvatar(cursor.getString(cursor.getColumnIndex(strArr[4])));
            }
            accountResult.setCanJump2Bind(true);
            accountResult.setResultCode(30001001);
            accountResult.setResultMsg("success");
        }
        return accountResult;
    }

    private static String getCondition() {
        String[] strArr = ACCOUNTNAME_PROJECTION;
        return String.format("%s AND %s", String.format("(%s is not null)", strArr[3]), String.format("(%s is not null)", strArr[2]));
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.heytap.usercenter.accountsdk.AccountResult queryAccountResult(android.content.Context r11) {
        /*
            android.net.Uri r2 = com.heytap.usercenter.accountsdk.c.b
            android.content.ContentProviderClient r9 = acquireContentProviderClient(r11, r2)
            java.lang.String r8 = "queryAccountResult Failed to acquireContentProviderClient and try query directly for "
            r10 = 0
            if (r9 == 0) goto L_0x001a
            java.lang.String[] r3 = com.heytap.usercenter.accountsdk.AccountNameAgent.ACCOUNTNAME_PROJECTION     // Catch: Exception -> 0x0050, all -> 0x004e
            java.lang.String r4 = getCondition()     // Catch: Exception -> 0x0050, all -> 0x004e
            r5 = 0
            r6 = 0
            r1 = r9
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: Exception -> 0x0050, all -> 0x004e
        L_0x0018:
            r1 = r0
            goto L_0x003a
        L_0x001a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x0050, all -> 0x004e
            r0.<init>(r8)     // Catch: Exception -> 0x0050, all -> 0x004e
            java.lang.String[] r3 = com.heytap.usercenter.accountsdk.AccountNameAgent.ACCOUNTNAME_PROJECTION     // Catch: Exception -> 0x0050, all -> 0x004e
            r0.append(r3)     // Catch: Exception -> 0x0050, all -> 0x004e
            java.lang.String r0 = r0.toString()     // Catch: Exception -> 0x0050, all -> 0x004e
            com.platform.usercenter.tools.log.UCLogUtil.e(r0)     // Catch: Exception -> 0x0050, all -> 0x004e
            android.content.ContentResolver r1 = r11.getContentResolver()     // Catch: Exception -> 0x0050, all -> 0x004e
            java.lang.String r4 = getCondition()     // Catch: Exception -> 0x0050, all -> 0x004e
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: Exception -> 0x0050, all -> 0x004e
            goto L_0x0018
        L_0x003a:
            com.heytap.usercenter.accountsdk.AccountResult r0 = constructByCursor(r1)     // Catch: Exception -> 0x004c, all -> 0x0049
            if (r1 == 0) goto L_0x0043
            r1.close()     // Catch: Exception -> 0x0043
        L_0x0043:
            if (r9 == 0) goto L_0x0048
            r9.close()
        L_0x0048:
            return r0
        L_0x0049:
            r0 = move-exception
            goto L_0x00b6
        L_0x004c:
            r0 = move-exception
            goto L_0x0052
        L_0x004e:
            r0 = move-exception
            goto L_0x0070
        L_0x0050:
            r0 = move-exception
            r1 = r10
        L_0x0052:
            java.lang.String r2 = "AccountNameAgent"
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0049
            com.platform.usercenter.tools.log.UCLogUtil.e(r2, r0)     // Catch: all -> 0x0049
            if (r9 == 0) goto L_0x0072
            android.net.Uri r4 = com.heytap.usercenter.accountsdk.c.b     // Catch: Exception -> 0x00a3, all -> 0x006e
            java.lang.String[] r5 = com.heytap.usercenter.accountsdk.AccountNameAgent.ACCOUNTNAME_PROJECTION2     // Catch: Exception -> 0x00a3, all -> 0x006e
            java.lang.String r6 = getCondition()     // Catch: Exception -> 0x00a3, all -> 0x006e
            r7 = 0
            r8 = 0
            r3 = r9
            android.database.Cursor r0 = r3.query(r4, r5, r6, r7, r8)     // Catch: Exception -> 0x00a3, all -> 0x006e
        L_0x006c:
            r1 = r0
            goto L_0x0094
        L_0x006e:
            r0 = move-exception
            r10 = r1
        L_0x0070:
            r1 = r10
            goto L_0x00b6
        L_0x0072:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x00a3, all -> 0x0049
            r0.<init>(r8)     // Catch: Exception -> 0x00a3, all -> 0x0049
            java.lang.String[] r4 = com.heytap.usercenter.accountsdk.AccountNameAgent.ACCOUNTNAME_PROJECTION2     // Catch: Exception -> 0x00a3, all -> 0x0049
            r0.append(r4)     // Catch: Exception -> 0x00a3, all -> 0x0049
            java.lang.String r0 = r0.toString()     // Catch: Exception -> 0x00a3, all -> 0x0049
            com.platform.usercenter.tools.log.UCLogUtil.e(r0)     // Catch: Exception -> 0x00a3, all -> 0x0049
            android.content.ContentResolver r2 = r11.getContentResolver()     // Catch: Exception -> 0x00a3, all -> 0x0049
            android.net.Uri r3 = com.heytap.usercenter.accountsdk.c.b     // Catch: Exception -> 0x00a3, all -> 0x0049
            java.lang.String r5 = getCondition()     // Catch: Exception -> 0x00a3, all -> 0x0049
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = r2.query(r3, r4, r5, r6, r7)     // Catch: Exception -> 0x00a3, all -> 0x0049
            goto L_0x006c
        L_0x0094:
            com.heytap.usercenter.accountsdk.AccountResult r0 = constructByCursor(r1)     // Catch: Exception -> 0x00a3, all -> 0x0049
            if (r1 == 0) goto L_0x009d
            r1.close()     // Catch: Exception -> 0x009d
        L_0x009d:
            if (r9 == 0) goto L_0x00a2
            r9.close()
        L_0x00a2:
            return r0
        L_0x00a3:
            r0 = move-exception
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0049
            com.platform.usercenter.tools.log.UCLogUtil.e(r0)     // Catch: all -> 0x0049
            if (r1 == 0) goto L_0x00b0
            r1.close()     // Catch: Exception -> 0x00b0
        L_0x00b0:
            if (r9 == 0) goto L_0x00b5
            r9.close()
        L_0x00b5:
            return r10
        L_0x00b6:
            if (r1 == 0) goto L_0x00bb
            r1.close()     // Catch: Exception -> 0x00bb
        L_0x00bb:
            if (r9 == 0) goto L_0x00c0
            r9.close()
        L_0x00c0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.usercenter.accountsdk.AccountNameAgent.queryAccountResult(android.content.Context):com.heytap.usercenter.accountsdk.AccountResult");
    }

    public static AccountResult queryFromDB(Context context) {
        return queryAccountResult(context);
    }

    private static boolean values(int i) {
        if (i == 1) {
            return true;
        }
        return false;
    }
}
