package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import com.platform.usercenter.common.bean.AcBaseRequestBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcRefreshTokenRequest.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/RefreshTokenRequest;", "Lcom/platform/usercenter/common/bean/AcBaseRequestBean;", "bizk", "", "ssoid", "envInfo", "accessToken", "refreshToken", "duid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getBizk", "getDuid", "getEnvInfo", "getRefreshToken", "getSsoid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RefreshTokenRequest extends AcBaseRequestBean {
    private final String accessToken;
    private final String bizk;
    private final String duid;
    private final String envInfo;
    private final String refreshToken;
    private final String ssoid;

    public RefreshTokenRequest(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "bizk");
        Intrinsics.checkNotNullParameter(str2, "ssoid");
        Intrinsics.checkNotNullParameter(str3, "envInfo");
        Intrinsics.checkNotNullParameter(str4, "accessToken");
        Intrinsics.checkNotNullParameter(str5, "refreshToken");
        this.bizk = str;
        this.ssoid = str2;
        this.envInfo = str3;
        this.accessToken = str4;
        this.refreshToken = str5;
        this.duid = str6;
        signMethod();
    }

    public static /* synthetic */ RefreshTokenRequest copy$default(RefreshTokenRequest refreshTokenRequest, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = refreshTokenRequest.bizk;
        }
        if ((i & 2) != 0) {
            str2 = refreshTokenRequest.ssoid;
        }
        if ((i & 4) != 0) {
            str3 = refreshTokenRequest.envInfo;
        }
        if ((i & 8) != 0) {
            str4 = refreshTokenRequest.accessToken;
        }
        if ((i & 16) != 0) {
            str5 = refreshTokenRequest.refreshToken;
        }
        if ((i & 32) != 0) {
            str6 = refreshTokenRequest.duid;
        }
        return refreshTokenRequest.copy(str, str2, str3, str4, str5, str6);
    }

    public final String component1() {
        return this.bizk;
    }

    public final String component2() {
        return this.ssoid;
    }

    public final String component3() {
        return this.envInfo;
    }

    public final String component4() {
        return this.accessToken;
    }

    public final String component5() {
        return this.refreshToken;
    }

    public final String component6() {
        return this.duid;
    }

    public final RefreshTokenRequest copy(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "bizk");
        Intrinsics.checkNotNullParameter(str2, "ssoid");
        Intrinsics.checkNotNullParameter(str3, "envInfo");
        Intrinsics.checkNotNullParameter(str4, "accessToken");
        Intrinsics.checkNotNullParameter(str5, "refreshToken");
        return new RefreshTokenRequest(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RefreshTokenRequest)) {
            return false;
        }
        RefreshTokenRequest refreshTokenRequest = (RefreshTokenRequest) obj;
        if (Intrinsics.areEqual(this.bizk, refreshTokenRequest.bizk) && Intrinsics.areEqual(this.ssoid, refreshTokenRequest.ssoid) && Intrinsics.areEqual(this.envInfo, refreshTokenRequest.envInfo) && Intrinsics.areEqual(this.accessToken, refreshTokenRequest.accessToken) && Intrinsics.areEqual(this.refreshToken, refreshTokenRequest.refreshToken) && Intrinsics.areEqual(this.duid, refreshTokenRequest.duid)) {
            return true;
        }
        return false;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getBizk() {
        return this.bizk;
    }

    public final String getDuid() {
        return this.duid;
    }

    public final String getEnvInfo() {
        return this.envInfo;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getSsoid() {
        return this.ssoid;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.refreshToken, nl.b(this.accessToken, nl.b(this.envInfo, nl.b(this.ssoid, this.bizk.hashCode() * 31, 31), 31), 31), 31);
        String str = this.duid;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return b + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RefreshTokenRequest(bizk=");
        sb.append(this.bizk);
        sb.append(", ssoid=");
        sb.append(this.ssoid);
        sb.append(", envInfo=");
        sb.append(this.envInfo);
        sb.append(", accessToken=");
        sb.append(this.accessToken);
        sb.append(", refreshToken=");
        sb.append(this.refreshToken);
        sb.append(", duid=");
        return q15.a(sb, this.duid, ')');
    }
}
