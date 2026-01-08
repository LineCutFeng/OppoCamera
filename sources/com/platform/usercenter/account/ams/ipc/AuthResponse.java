package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Beans.kt */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000eJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0012Jz\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0010R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b'\u0010\u0012R\u0015\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b(\u0010\u0012¨\u0006;"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "", "idToken", "", "accessToken", "refreshToken", "pkgSign", "deviceId", "host", "accessTokenExp", "", "refreshTokenExp", "accessTokenRfAdv", "refreshTokenRfAdv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getAccessTokenExp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAccessTokenRfAdv", RequestData.TYPE_BRAND, "getBrand", "setBrand", "(Ljava/lang/String;)V", "country", "getCountry", "setCountry", "getDeviceId", "getHost", "id", "getId", "setId", "getIdToken", "idc", "getIdc", "setIdc", "getPkgSign", "getRefreshToken", "getRefreshTokenExp", "getRefreshTokenRfAdv", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "equals", "", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AuthResponse {
    private final String accessToken;
    private final Long accessTokenExp;
    private final Long accessTokenRfAdv;
    private String brand;
    private String country;
    private final String deviceId;
    private final String host;
    private String id;
    private final String idToken;
    private String idc;
    private final String pkgSign;
    private final String refreshToken;
    private final Long refreshTokenExp;
    private final Long refreshTokenRfAdv;

    public AuthResponse(String str, String str2, String str3, String str4, String str5, String str6, Long l, Long l2, Long l3, Long l4) {
        Intrinsics.checkNotNullParameter(str, "idToken");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "refreshToken");
        Intrinsics.checkNotNullParameter(str4, "pkgSign");
        Intrinsics.checkNotNullParameter(str5, "deviceId");
        Intrinsics.checkNotNullParameter(str6, "host");
        this.idToken = str;
        this.accessToken = str2;
        this.refreshToken = str3;
        this.pkgSign = str4;
        this.deviceId = str5;
        this.host = str6;
        this.accessTokenExp = l;
        this.refreshTokenExp = l2;
        this.accessTokenRfAdv = l3;
        this.refreshTokenRfAdv = l4;
    }

    public final String component1() {
        return this.idToken;
    }

    public final Long component10() {
        return this.refreshTokenRfAdv;
    }

    public final String component2() {
        return this.accessToken;
    }

    public final String component3() {
        return this.refreshToken;
    }

    public final String component4() {
        return this.pkgSign;
    }

    public final String component5() {
        return this.deviceId;
    }

    public final String component6() {
        return this.host;
    }

    public final Long component7() {
        return this.accessTokenExp;
    }

    public final Long component8() {
        return this.refreshTokenExp;
    }

    public final Long component9() {
        return this.accessTokenRfAdv;
    }

    public final AuthResponse copy(String str, String str2, String str3, String str4, String str5, String str6, Long l, Long l2, Long l3, Long l4) {
        Intrinsics.checkNotNullParameter(str, "idToken");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "refreshToken");
        Intrinsics.checkNotNullParameter(str4, "pkgSign");
        Intrinsics.checkNotNullParameter(str5, "deviceId");
        Intrinsics.checkNotNullParameter(str6, "host");
        return new AuthResponse(str, str2, str3, str4, str5, str6, l, l2, l3, l4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthResponse)) {
            return false;
        }
        AuthResponse authResponse = (AuthResponse) obj;
        if (Intrinsics.areEqual(this.idToken, authResponse.idToken) && Intrinsics.areEqual(this.accessToken, authResponse.accessToken) && Intrinsics.areEqual(this.refreshToken, authResponse.refreshToken) && Intrinsics.areEqual(this.pkgSign, authResponse.pkgSign) && Intrinsics.areEqual(this.deviceId, authResponse.deviceId) && Intrinsics.areEqual(this.host, authResponse.host) && Intrinsics.areEqual(this.accessTokenExp, authResponse.accessTokenExp) && Intrinsics.areEqual(this.refreshTokenExp, authResponse.refreshTokenExp) && Intrinsics.areEqual(this.accessTokenRfAdv, authResponse.accessTokenRfAdv) && Intrinsics.areEqual(this.refreshTokenRfAdv, authResponse.refreshTokenRfAdv)) {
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

    public final String getBrand() {
        return this.brand;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getIdc() {
        return this.idc;
    }

    public final String getPkgSign() {
        return this.pkgSign;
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
        int b = nl.b(this.host, nl.b(this.deviceId, nl.b(this.pkgSign, nl.b(this.refreshToken, nl.b(this.accessToken, this.idToken.hashCode() * 31, 31), 31), 31), 31), 31);
        Long l = this.accessTokenExp;
        int i4 = 0;
        if (l == null) {
            i = 0;
        } else {
            i = l.hashCode();
        }
        int i5 = (b + i) * 31;
        Long l2 = this.refreshTokenExp;
        if (l2 == null) {
            i2 = 0;
        } else {
            i2 = l2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Long l3 = this.accessTokenRfAdv;
        if (l3 == null) {
            i3 = 0;
        } else {
            i3 = l3.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Long l4 = this.refreshTokenRfAdv;
        if (l4 != null) {
            i4 = l4.hashCode();
        }
        return i7 + i4;
    }

    public final void setBrand(String str) {
        this.brand = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setIdc(String str) {
        this.idc = str;
    }

    public String toString() {
        return "AuthResponse(idToken=" + this.idToken + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", pkgSign=" + this.pkgSign + ", deviceId=" + this.deviceId + ", host=" + this.host + ", accessTokenExp=" + this.accessTokenExp + ", refreshTokenExp=" + this.refreshTokenExp + ", accessTokenRfAdv=" + this.accessTokenRfAdv + ", refreshTokenRfAdv=" + this.refreshTokenRfAdv + ')';
    }

    public /* synthetic */ AuthResponse(String str, String str2, String str3, String str4, String str5, String str6, Long l, Long l2, Long l3, Long l4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? null : l, (i & 128) != 0 ? null : l2, (i & 256) != 0 ? null : l3, (i & 512) != 0 ? null : l4);
    }
}
