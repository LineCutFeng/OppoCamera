package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcceptInviteBean.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/oplus/sharealbum/bean/AcceptInviteRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "albumId", "", "inviter", "(Ljava/lang/String;Ljava/lang/String;)V", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "(Ljava/lang/String;)V", "getInviter", "setInviter", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AcceptInviteRequest extends SharedAlbumRequest {
    @SerializedName("atlasId")
    private String albumId;
    private String inviter;

    public AcceptInviteRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, "inviter");
        this.albumId = str;
        this.inviter = str2;
    }

    public static /* synthetic */ AcceptInviteRequest copy$default(AcceptInviteRequest acceptInviteRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acceptInviteRequest.albumId;
        }
        if ((i & 2) != 0) {
            str2 = acceptInviteRequest.inviter;
        }
        return acceptInviteRequest.copy(str, str2);
    }

    public final String component1() {
        return this.albumId;
    }

    public final String component2() {
        return this.inviter;
    }

    public final AcceptInviteRequest copy(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, "inviter");
        return new AcceptInviteRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AcceptInviteRequest)) {
            return false;
        }
        AcceptInviteRequest acceptInviteRequest = (AcceptInviteRequest) obj;
        if (Intrinsics.areEqual(this.albumId, acceptInviteRequest.albumId) && Intrinsics.areEqual(this.inviter, acceptInviteRequest.inviter)) {
            return true;
        }
        return false;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getInviter() {
        return this.inviter;
    }

    public int hashCode() {
        return this.inviter.hashCode() + (this.albumId.hashCode() * 31);
    }

    public final void setAlbumId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.albumId = str;
    }

    public final void setInviter(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.inviter = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AcceptInviteRequest(albumId=");
        sb.append(this.albumId);
        sb.append(", inviter=");
        return q15.a(sb, this.inviter, ')');
    }
}
