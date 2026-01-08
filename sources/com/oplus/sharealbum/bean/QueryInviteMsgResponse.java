package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryInviteMsgListBean.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/oplus/sharealbum/bean/QueryInviteMsgResponse;", "", "albumId", "", "inviteMsgs", "", "Lcom/oplus/sharealbum/bean/InviteMsg;", "(Ljava/lang/String;Ljava/util/List;)V", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "(Ljava/lang/String;)V", "getInviteMsgs", "()Ljava/util/List;", "setInviteMsgs", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QueryInviteMsgResponse {
    @SerializedName("atlasId")
    private String albumId;
    private List<InviteMsg> inviteMsgs;

    public QueryInviteMsgResponse() {
        this(null, null, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.QueryInviteMsgResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryInviteMsgResponse copy$default(QueryInviteMsgResponse queryInviteMsgResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = queryInviteMsgResponse.albumId;
        }
        if ((i & 2) != 0) {
            list = queryInviteMsgResponse.inviteMsgs;
        }
        return queryInviteMsgResponse.copy(str, list);
    }

    public final String component1() {
        return this.albumId;
    }

    public final List<InviteMsg> component2() {
        return this.inviteMsgs;
    }

    public final QueryInviteMsgResponse copy(String str, List<InviteMsg> list) {
        return new QueryInviteMsgResponse(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryInviteMsgResponse)) {
            return false;
        }
        QueryInviteMsgResponse queryInviteMsgResponse = (QueryInviteMsgResponse) obj;
        if (Intrinsics.areEqual(this.albumId, queryInviteMsgResponse.albumId) && Intrinsics.areEqual(this.inviteMsgs, queryInviteMsgResponse.inviteMsgs)) {
            return true;
        }
        return false;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final List<InviteMsg> getInviteMsgs() {
        return this.inviteMsgs;
    }

    public int hashCode() {
        int i;
        String str = this.albumId;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        List<InviteMsg> list = this.inviteMsgs;
        if (list != null) {
            i2 = list.hashCode();
        }
        return i3 + i2;
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setInviteMsgs(List<InviteMsg> list) {
        this.inviteMsgs = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QueryInviteMsgResponse(albumId=");
        sb.append(this.albumId);
        sb.append(", inviteMsgs=");
        return irl.a(sb, this.inviteMsgs, ')');
    }

    public QueryInviteMsgResponse(String str, List<InviteMsg> list) {
        this.albumId = str;
        this.inviteMsgs = list;
    }

    public /* synthetic */ QueryInviteMsgResponse(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
    }
}
