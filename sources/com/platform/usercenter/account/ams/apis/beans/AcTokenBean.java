package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcTokenBean.kt */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ^\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000f¨\u0006%"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcTokenBean;", "", "idToken", "", "accessToken", "refreshToken", "accessTokenExp", "", "refreshTokenExp", "accessTokenRfAdv", "refreshTokenRfAdv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getAccessTokenExp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAccessTokenRfAdv", "getIdToken", "getRefreshToken", "getRefreshTokenExp", "getRefreshTokenRfAdv", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/platform/usercenter/account/ams/apis/beans/AcTokenBean;", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcTokenBean {
    private final String accessToken;
    private final Long accessTokenExp;
    private final Long accessTokenRfAdv;
    private final String idToken;
    private final String refreshToken;
    private final Long refreshTokenExp;
    private final Long refreshTokenRfAdv;

    public AcTokenBean(String str, String str2, String str3, Long l, Long l2, Long l3, Long l4) {
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "refreshToken");
        this.idToken = str;
        this.accessToken = str2;
        this.refreshToken = str3;
        this.accessTokenExp = l;
        this.refreshTokenExp = l2;
        this.accessTokenRfAdv = l3;
        this.refreshTokenRfAdv = l4;
    }

    public static /* synthetic */ AcTokenBean copy$default(AcTokenBean acTokenBean, String str, String str2, String str3, Long l, Long l2, Long l3, Long l4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acTokenBean.idToken;
        }
        if ((i & 2) != 0) {
            str2 = acTokenBean.accessToken;
        }
        if ((i & 4) != 0) {
            str3 = acTokenBean.refreshToken;
        }
        if ((i & 8) != 0) {
            l = acTokenBean.accessTokenExp;
        }
        if ((i & 16) != 0) {
            l2 = acTokenBean.refreshTokenExp;
        }
        if ((i & 32) != 0) {
            l3 = acTokenBean.accessTokenRfAdv;
        }
        if ((i & 64) != 0) {
            l4 = acTokenBean.refreshTokenRfAdv;
        }
        return acTokenBean.copy(str, str2, str3, l, l2, l3, l4);
    }

    public final String component1() {
        return this.idToken;
    }

    public final String component2() {
        return this.accessToken;
    }

    public final String component3() {
        return this.refreshToken;
    }

    public final Long component4() {
        return this.accessTokenExp;
    }

    public final Long component5() {
        return this.refreshTokenExp;
    }

    public final Long component6() {
        return this.accessTokenRfAdv;
    }

    public final Long component7() {
        return this.refreshTokenRfAdv;
    }

    public final AcTokenBean copy(String str, String str2, String str3, Long l, Long l2, Long l3, Long l4) {
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "refreshToken");
        return new AcTokenBean(str, str2, str3, l, l2, l3, l4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AcTokenBean)) {
            return false;
        }
        AcTokenBean acTokenBean = (AcTokenBean) obj;
        if (Intrinsics.areEqual(this.idToken, acTokenBean.idToken) && Intrinsics.areEqual(this.accessToken, acTokenBean.accessToken) && Intrinsics.areEqual(this.refreshToken, acTokenBean.refreshToken) && Intrinsics.areEqual(this.accessTokenExp, acTokenBean.accessTokenExp) && Intrinsics.areEqual(this.refreshTokenExp, acTokenBean.refreshTokenExp) && Intrinsics.areEqual(this.accessTokenRfAdv, acTokenBean.accessTokenRfAdv) && Intrinsics.areEqual(this.refreshTokenRfAdv, acTokenBean.refreshTokenRfAdv)) {
            return true;
        }
        return false;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Long getAccessTokenExp() {
        return this.accessTokenExp;
    }

    public final Long getAccessTokenRfAdv() {
        return this.accessTokenRfAdv;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final Long getRefreshTokenExp() {
        return this.refreshTokenExp;
    }

    public final Long getRefreshTokenRfAdv() {
        return this.refreshTokenRfAdv;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.idToken;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int b = nl.b(this.refreshToken, nl.b(this.accessToken, i * 31, 31), 31);
        Long l = this.accessTokenExp;
        if (l == null) {
            i2 = 0;
        } else {
            i2 = l.hashCode();
        }
        int i6 = (b + i2) * 31;
        Long l2 = this.refreshTokenExp;
        if (l2 == null) {
            i3 = 0;
        } else {
            i3 = l2.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Long l3 = this.accessTokenRfAdv;
        if (l3 == null) {
            i4 = 0;
        } else {
            i4 = l3.hashCode();
        }
        int i8 = (i7 + i4) * 31;
        Long l4 = this.refreshTokenRfAdv;
        if (l4 != null) {
            i5 = l4.hashCode();
        }
        return i8 + i5;
    }

    public String toString() {
        return "AcTokenBean(idToken=" + this.idToken + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", accessTokenExp=" + this.accessTokenExp + ", refreshTokenExp=" + this.refreshTokenExp + ", accessTokenRfAdv=" + this.accessTokenRfAdv + ", refreshTokenRfAdv=" + this.refreshTokenRfAdv + ')';
    }
}
