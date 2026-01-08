package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelInviteeBean.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/oplus/sharealbum/bean/CancelInviteeResponse;", "", "fails", "", "", "(Ljava/util/Set;)V", "getFails", "()Ljava/util/Set;", "setFails", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CancelInviteeResponse {
    private Set<String> fails;

    public CancelInviteeResponse(Set<String> set) {
        this.fails = set;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.CancelInviteeResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CancelInviteeResponse copy$default(CancelInviteeResponse cancelInviteeResponse, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            set = cancelInviteeResponse.fails;
        }
        return cancelInviteeResponse.copy(set);
    }

    public final Set<String> component1() {
        return this.fails;
    }

    public final CancelInviteeResponse copy(Set<String> set) {
        return new CancelInviteeResponse(set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CancelInviteeResponse) && Intrinsics.areEqual(this.fails, ((CancelInviteeResponse) obj).fails)) {
            return true;
        }
        return false;
    }

    public final Set<String> getFails() {
        return this.fails;
    }

    public int hashCode() {
        Set<String> set = this.fails;
        if (set == null) {
            return 0;
        }
        return set.hashCode();
    }

    public final void setFails(Set<String> set) {
        this.fails = set;
    }

    public String toString() {
        return "CancelInviteeResponse(fails=" + this.fails + ')';
    }
}
