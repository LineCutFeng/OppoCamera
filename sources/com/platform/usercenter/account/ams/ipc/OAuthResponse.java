package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Beans.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/OAuthResponse;", "", "authCode", "", "state", "(Ljava/lang/String;Ljava/lang/String;)V", "getAuthCode", "()Ljava/lang/String;", "getState", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OAuthResponse {
    private final String authCode;
    private final String state;

    public OAuthResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "authCode");
        Intrinsics.checkNotNullParameter(str2, "state");
        this.authCode = str;
        this.state = str2;
    }

    public static /* synthetic */ OAuthResponse copy$default(OAuthResponse oAuthResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oAuthResponse.authCode;
        }
        if ((i & 2) != 0) {
            str2 = oAuthResponse.state;
        }
        return oAuthResponse.copy(str, str2);
    }

    public final String component1() {
        return this.authCode;
    }

    public final String component2() {
        return this.state;
    }

    public final OAuthResponse copy(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "authCode");
        Intrinsics.checkNotNullParameter(str2, "state");
        return new OAuthResponse(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OAuthResponse)) {
            return false;
        }
        OAuthResponse oAuthResponse = (OAuthResponse) obj;
        if (Intrinsics.areEqual(this.authCode, oAuthResponse.authCode) && Intrinsics.areEqual(this.state, oAuthResponse.state)) {
            return true;
        }
        return false;
    }

    public final String getAuthCode() {
        return this.authCode;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        return this.state.hashCode() + (this.authCode.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OAuthResponse(authCode=");
        sb.append(this.authCode);
        sb.append(", state=");
        return q15.a(sb, this.state, ')');
    }
}
