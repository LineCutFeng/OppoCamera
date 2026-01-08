package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryItemBean.kt */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/oplus/sharealbum/bean/QueryItemRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "albumId", "", "pageSession", "index", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "(Ljava/lang/String;)V", "getIndex", "()I", "setIndex", "(I)V", "getPageSession", "setPageSession", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QueryItemRequest extends SharedAlbumRequest {
    @SerializedName("atlasId")
    private String albumId;
    private int index;
    private String pageSession;

    public QueryItemRequest() {
        this(null, null, 0, 7, null);
    }

    public static /* synthetic */ QueryItemRequest copy$default(QueryItemRequest queryItemRequest, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = queryItemRequest.albumId;
        }
        if ((i2 & 2) != 0) {
            str2 = queryItemRequest.pageSession;
        }
        if ((i2 & 4) != 0) {
            i = queryItemRequest.index;
        }
        return queryItemRequest.copy(str, str2, i);
    }

    public final String component1() {
        return this.albumId;
    }

    public final String component2() {
        return this.pageSession;
    }

    public final int component3() {
        return this.index;
    }

    public final QueryItemRequest copy(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, "pageSession");
        return new QueryItemRequest(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryItemRequest)) {
            return false;
        }
        QueryItemRequest queryItemRequest = (QueryItemRequest) obj;
        if (Intrinsics.areEqual(this.albumId, queryItemRequest.albumId) && Intrinsics.areEqual(this.pageSession, queryItemRequest.pageSession) && this.index == queryItemRequest.index) {
            return true;
        }
        return false;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getPageSession() {
        return this.pageSession;
    }

    public int hashCode() {
        return Integer.hashCode(this.index) + nl.b(this.pageSession, this.albumId.hashCode() * 31, 31);
    }

    public final void setAlbumId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.albumId = str;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setPageSession(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageSession = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QueryItemRequest(albumId=");
        sb.append(this.albumId);
        sb.append(", pageSession=");
        sb.append(this.pageSession);
        sb.append(", index=");
        return kj1.a(sb, this.index, ')');
    }

    public /* synthetic */ QueryItemRequest(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i);
    }

    public QueryItemRequest(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, "pageSession");
        this.albumId = str;
        this.pageSession = str2;
        this.index = i;
    }
}
