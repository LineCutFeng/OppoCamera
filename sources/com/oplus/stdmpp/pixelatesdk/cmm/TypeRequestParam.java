package com.oplus.stdmpp.pixelatesdk.cmm;

import com.oplus.aiunit.vision.onb;
import com.oplus.stdmpp.pixelatesdk.BuildConfig;
import com.oplus.stdmpp.pixelatesdk.ParseException;

/* loaded from: classes11.dex */
public class TypeRequestParam extends BaseRequestParam {
    private static final String TAG = "TypeRequestParam";
    String activityName;
    boolean limit;
    String packageName;
    private int skillVersion;

    public static String build(int i, boolean z, String str, String str2, int i2) {
        if (i == 1) {
            TypeRequestParam typeRequestParam = new TypeRequestParam();
            typeRequestParam.setAction("type");
            typeRequestParam.setVersion(i);
            typeRequestParam.setSdkVersion(BuildConfig.PIX_VERSION_CODE);
            typeRequestParam.setLimit(z);
            typeRequestParam.setPackageName(str);
            typeRequestParam.setActivityName(str2);
            return typeRequestParam.toJson();
        } else if (i < 2 || i > 2) {
            throw new ParseException(10040, onb.a("The asked version is ", i, ", type is type"));
        } else {
            TypeRequestParam typeRequestParam2 = new TypeRequestParam();
            typeRequestParam2.setAction("type");
            typeRequestParam2.setVersion(i);
            typeRequestParam2.setSdkVersion(BuildConfig.PIX_VERSION_CODE);
            typeRequestParam2.setLimit(z);
            typeRequestParam2.setPackageName(str);
            typeRequestParam2.setActivityName(str2);
            typeRequestParam2.setSkillVersion(i2);
            return typeRequestParam2.toJson();
        }
    }

    public String getActivityName() {
        return this.activityName;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getSkillVersion() {
        return this.skillVersion;
    }

    public boolean isLimit() {
        return this.limit;
    }

    public void setActivityName(String str) {
        this.activityName = str;
    }

    public void setLimit(boolean z) {
        this.limit = z;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setSkillVersion(int i) {
        this.skillVersion = i;
    }
}
