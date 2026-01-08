package com.heytap.usercenter.accountsdk.model;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.io.Serializable;

@Keep
/* loaded from: classes6.dex */
public class BasicUserInfo implements Serializable {
    private static final String TAG = "BasicUserInfo";
    public String accountName;
    public String avatarUrl;
    public String boundEmail;
    public String boundPhone;
    public String classifyByAge;
    public String country;
    public String countryCallingCode;
    public String gender;
    public String jsonString;
    public String registerTime;
    public String ssoid;
    public String status;
    public String userName;
    public boolean userNameNeedModify;
    public long validTime;

    public static BasicUserInfo fromJson(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return (BasicUserInfo) new Gson().fromJson(str, (Class<Object>) BasicUserInfo.class);
            } catch (Exception e) {
                UCLogUtil.e(e);
            }
        }
        return null;
    }

    public String toJson() {
        try {
            return new Gson().toJson(this);
        } catch (Exception e) {
            UCLogUtil.e(TAG, e);
            return null;
        }
    }

    @Override // java.lang.Object
    public String toString() {
        return toJson();
    }
}
