package com.heytap.usercenter.accountsdk.agent;

import android.database.Cursor;
import com.heytap.usercenter.accountsdk.e;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

@Keep
/* loaded from: classes6.dex */
public class AccountAgentVAccount extends e {
    private static final String TAG = "AccountAgentVAccount";
    private final String[] queryFields;

    public AccountAgentVAccount() {
        String[] strArr = {"showUserName", "isNeed2Bind", "isNameModified", "ssoid", "avatar", "country", "deviceId"};
        String[] strArr2 = e.ACCOUNT_PROJECTION;
        this.queryFields = new String[strArr2.length + 7];
        int i = 0;
        for (String str : strArr2) {
            this.queryFields[i] = str;
            i++;
        }
        for (int i2 = 0; i2 < 7; i2++) {
            this.queryFields[i] = strArr[i2];
            i++;
        }
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        boolean z;
        if (cursor == null) {
            return null;
        }
        boolean z2 = true;
        if (cursor.getCount() < 1) {
            return null;
        }
        cursor.moveToFirst();
        IpcAccountEntity ipcAccountEntity = new IpcAccountEntity();
        ipcAccountEntity.accountName = cursor.getString(cursor.getColumnIndex(this.queryFields[0]));
        ipcAccountEntity.authToken = cursor.getString(cursor.getColumnIndex(this.queryFields[1]));
        try {
            ipcAccountEntity.showUserName = cursor.getString(cursor.getColumnIndex(this.queryFields[2]));
            if (cursor.getInt(cursor.getColumnIndex(this.queryFields[3])) == 1) {
                z = true;
            } else {
                z = false;
            }
            ipcAccountEntity.isNeed2Bind = z;
            if (cursor.getInt(cursor.getColumnIndex(this.queryFields[4])) != 1) {
                z2 = false;
            }
            ipcAccountEntity.isNameModified = z2;
            ipcAccountEntity.ssoid = cursor.getString(cursor.getColumnIndex(this.queryFields[5]));
            ipcAccountEntity.avatar = cursor.getString(cursor.getColumnIndex(this.queryFields[6]));
            ipcAccountEntity.country = cursor.getString(cursor.getColumnIndex(this.queryFields[7]));
            ipcAccountEntity.deviceId = cursor.getString(cursor.getColumnIndex(this.queryFields[8]));
        } catch (Exception e) {
            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
        }
        return ipcAccountEntity;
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
        return this.queryFields;
    }
}
