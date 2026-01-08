package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: NewMsgResponse.kt */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/oplus/sharealbum/bean/NewMsgResponse;", "", "hasNew", "", "inviteMsgCount", "", "(ZI)V", "getHasNew", "()Z", "setHasNew", "(Z)V", "getInviteMsgCount", "()I", "setInviteMsgCount", "(I)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class NewMsgResponse {
    private boolean hasNew;
    private int inviteMsgCount;

    public NewMsgResponse() {
        this(false, 0, 3, null);
    }

    public static /* synthetic */ NewMsgResponse copy$default(NewMsgResponse newMsgResponse, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = newMsgResponse.hasNew;
        }
        if ((i2 & 2) != 0) {
            i = newMsgResponse.inviteMsgCount;
        }
        return newMsgResponse.copy(z, i);
    }

    public final boolean component1() {
        return this.hasNew;
    }

    public final int component2() {
        return this.inviteMsgCount;
    }

    public final NewMsgResponse copy(boolean z, int i) {
        return new NewMsgResponse(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewMsgResponse)) {
            return false;
        }
        NewMsgResponse newMsgResponse = (NewMsgResponse) obj;
        if (this.hasNew == newMsgResponse.hasNew && this.inviteMsgCount == newMsgResponse.inviteMsgCount) {
            return true;
        }
        return false;
    }

    public final boolean getHasNew() {
        return this.hasNew;
    }

    public final int getInviteMsgCount() {
        return this.inviteMsgCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.inviteMsgCount) + (Boolean.hashCode(this.hasNew) * 31);
    }

    public final void setHasNew(boolean z) {
        this.hasNew = z;
    }

    public final void setInviteMsgCount(int i) {
        this.inviteMsgCount = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NewMsgResponse(hasNew=");
        sb.append(this.hasNew);
        sb.append(", inviteMsgCount=");
        return kj1.a(sb, this.inviteMsgCount, ')');
    }

    public NewMsgResponse(boolean z, int i) {
        this.hasNew = z;
        this.inviteMsgCount = i;
    }

    public /* synthetic */ NewMsgResponse(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0 : i);
    }
}
