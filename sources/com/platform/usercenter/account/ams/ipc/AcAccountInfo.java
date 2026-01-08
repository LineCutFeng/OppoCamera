package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.rd5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Beans.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J1\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u00100\u001a\u000201H\u0016J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000eR\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\t¨\u00063"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/AcAccountInfo;", "", "avatarUrl", "", "userName", "accountName", "ssoid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountName", "()Ljava/lang/String;", "getAvatarUrl", "classifyByAge", "getClassifyByAge", "setClassifyByAge", "(Ljava/lang/String;)V", "country", "getCountry", "setCountry", "maskedEmail", "getMaskedEmail", "setMaskedEmail", "maskedMobile", "getMaskedMobile", "setMaskedMobile", "nameHasModified", "", "getNameHasModified", "()Z", "setNameHasModified", "(Z)V", "registerTime", "getRegisterTime", "setRegisterTime", "sex", "getSex", "setSex", "getSsoid", "status", "getStatus", "setStatus", "getUserName", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcAccountInfo {
    private final String accountName;
    private final String avatarUrl;
    private String classifyByAge;
    private String country;
    private String maskedEmail;
    private String maskedMobile;
    private boolean nameHasModified;
    private String registerTime;
    private String sex;
    private final String ssoid;
    private String status;
    private final String userName;

    public AcAccountInfo(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "avatarUrl");
        Intrinsics.checkNotNullParameter(str2, "userName");
        Intrinsics.checkNotNullParameter(str3, "accountName");
        Intrinsics.checkNotNullParameter(str4, "ssoid");
        this.avatarUrl = str;
        this.userName = str2;
        this.accountName = str3;
        this.ssoid = str4;
    }

    public static /* synthetic */ AcAccountInfo copy$default(AcAccountInfo acAccountInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acAccountInfo.avatarUrl;
        }
        if ((i & 2) != 0) {
            str2 = acAccountInfo.userName;
        }
        if ((i & 4) != 0) {
            str3 = acAccountInfo.accountName;
        }
        if ((i & 8) != 0) {
            str4 = acAccountInfo.ssoid;
        }
        return acAccountInfo.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.avatarUrl;
    }

    public final String component2() {
        return this.userName;
    }

    public final String component3() {
        return this.accountName;
    }

    public final String component4() {
        return this.ssoid;
    }

    public final AcAccountInfo copy(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "avatarUrl");
        Intrinsics.checkNotNullParameter(str2, "userName");
        Intrinsics.checkNotNullParameter(str3, "accountName");
        Intrinsics.checkNotNullParameter(str4, "ssoid");
        return new AcAccountInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AcAccountInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.platform.usercenter.account.ams.ipc.AcAccountInfo");
        AcAccountInfo acAccountInfo = (AcAccountInfo) obj;
        if (Intrinsics.areEqual(this.avatarUrl, acAccountInfo.avatarUrl) && Intrinsics.areEqual(this.userName, acAccountInfo.userName) && Intrinsics.areEqual(this.accountName, acAccountInfo.accountName) && Intrinsics.areEqual(this.ssoid, acAccountInfo.ssoid) && Intrinsics.areEqual(this.sex, acAccountInfo.sex) && Intrinsics.areEqual(this.classifyByAge, acAccountInfo.classifyByAge) && Intrinsics.areEqual(this.status, acAccountInfo.status) && Intrinsics.areEqual(this.maskedMobile, acAccountInfo.maskedMobile) && Intrinsics.areEqual(this.maskedEmail, acAccountInfo.maskedEmail) && Intrinsics.areEqual(this.country, acAccountInfo.country) && this.nameHasModified == acAccountInfo.nameHasModified && Intrinsics.areEqual(this.registerTime, acAccountInfo.registerTime)) {
            return true;
        }
        return false;
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getClassifyByAge() {
        return this.classifyByAge;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getMaskedEmail() {
        return this.maskedEmail;
    }

    public final String getMaskedMobile() {
        return this.maskedMobile;
    }

    public final boolean getNameHasModified() {
        return this.nameHasModified;
    }

    public final String getRegisterTime() {
        return this.registerTime;
    }

    public final String getSex() {
        return this.sex;
    }

    public final String getSsoid() {
        return this.ssoid;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int b = nl.b(this.ssoid, nl.b(this.accountName, nl.b(this.userName, this.avatarUrl.hashCode() * 31, 31), 31), 31);
        String str = this.sex;
        int i7 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i8 = (b + i) * 31;
        String str2 = this.classifyByAge;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        String str3 = this.status;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i10 = (i9 + i3) * 31;
        String str4 = this.maskedMobile;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        String str5 = this.maskedEmail;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int i12 = (i11 + i5) * 31;
        String str6 = this.country;
        if (str6 != null) {
            i6 = str6.hashCode();
        } else {
            i6 = 0;
        }
        int a2 = rd5.a(this.nameHasModified, (i12 + i6) * 31, 31);
        String str7 = this.registerTime;
        if (str7 != null) {
            i7 = str7.hashCode();
        }
        return a2 + i7;
    }

    public final void setClassifyByAge(String str) {
        this.classifyByAge = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setMaskedEmail(String str) {
        this.maskedEmail = str;
    }

    public final void setMaskedMobile(String str) {
        this.maskedMobile = str;
    }

    public final void setNameHasModified(boolean z) {
        this.nameHasModified = z;
    }

    public final void setRegisterTime(String str) {
        this.registerTime = str;
    }

    public final void setSex(String str) {
        this.sex = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AcAccountInfo(avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", userName=");
        sb.append(this.userName);
        sb.append(", accountName=");
        sb.append(this.accountName);
        sb.append(", ssoid=");
        return q15.a(sb, this.ssoid, ')');
    }
}
