package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcceptInviteBean.kt */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/oplus/sharealbum/bean/AcceptInviteResponse;", "", RequestParamConstant.PARAM_KEY_FLAG, "", "(Ljava/lang/Boolean;)V", "getFlag", "()Ljava/lang/Boolean;", "setFlag", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/oplus/sharealbum/bean/AcceptInviteResponse;", "equals", "other", "hashCode", "", "toString", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AcceptInviteResponse {
    private Boolean flag;

    public AcceptInviteResponse(Boolean bool) {
        this.flag = bool;
    }

    public static /* synthetic */ AcceptInviteResponse copy$default(AcceptInviteResponse acceptInviteResponse, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = acceptInviteResponse.flag;
        }
        return acceptInviteResponse.copy(bool);
    }

    public final Boolean component1() {
        return this.flag;
    }

    public final AcceptInviteResponse copy(Boolean bool) {
        return new AcceptInviteResponse(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AcceptInviteResponse) && Intrinsics.areEqual(this.flag, ((AcceptInviteResponse) obj).flag)) {
            return true;
        }
        return false;
    }

    public final Boolean getFlag() {
        return this.flag;
    }

    public int hashCode() {
        Boolean bool = this.flag;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final void setFlag(Boolean bool) {
        this.flag = bool;
    }

    public String toString() {
        return "AcceptInviteResponse(flag=" + this.flag + ')';
    }
}
