package com.oplus.stdmpp.pixelatesdk.cmm;

import com.oplus.aiunit.vision.dl2;
import com.oplus.stdmpp.pixelatesdk.BuildConfig;
import com.oplus.stdmpp.pixelatesdk.ParseException;

/* loaded from: classes11.dex */
public class RegionRequestParam extends BaseRequestParam {
    private int skillVersion;
    private String type;

    public static String build(int i, String str, int i2) {
        if (i == 1) {
            if (str != null) {
                RegionRequestParam regionRequestParam = new RegionRequestParam();
                regionRequestParam.setAction("region");
                regionRequestParam.setVersion(i);
                regionRequestParam.setSdkVersion(BuildConfig.PIX_VERSION_CODE);
                regionRequestParam.setType(str);
                return regionRequestParam.toJson();
            }
            throw new ParseException(10041);
        } else if (i < 2 || i > 2) {
            throw new ParseException(10040, dl2.a("The asked version is ", i, ", type is ", str));
        } else if (str != null) {
            RegionRequestParam regionRequestParam2 = new RegionRequestParam();
            regionRequestParam2.setAction("region");
            regionRequestParam2.setVersion(i);
            regionRequestParam2.setSdkVersion(BuildConfig.PIX_VERSION_CODE);
            regionRequestParam2.setType(str);
            regionRequestParam2.setSkillVersion(i2);
            return regionRequestParam2.toJson();
        } else {
            throw new ParseException(10041);
        }
    }

    public int getSkillVersion() {
        return this.skillVersion;
    }

    public String getType() {
        return this.type;
    }

    public void setSkillVersion(int i) {
        this.skillVersion = i;
    }

    public void setType(String str) {
        this.type = str;
    }
}
