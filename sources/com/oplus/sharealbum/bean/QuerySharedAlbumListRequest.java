package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuerySharedAlbumListBean.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/oplus/sharealbum/bean/QuerySharedAlbumListRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "pageSize", "", "pageSession", "", "index", "(ILjava/lang/String;I)V", "getIndex", "()I", "setIndex", "(I)V", "getPageSession", "()Ljava/lang/String;", "setPageSession", "(Ljava/lang/String;)V", "getPageSize", "setPageSize", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QuerySharedAlbumListRequest extends SharedAlbumRequest {
    private int index;
    private String pageSession;
    private int pageSize;

    public QuerySharedAlbumListRequest() {
        this(0, null, 0, 7, null);
    }

    public static /* synthetic */ QuerySharedAlbumListRequest copy$default(QuerySharedAlbumListRequest querySharedAlbumListRequest, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = querySharedAlbumListRequest.pageSize;
        }
        if ((i3 & 2) != 0) {
            str = querySharedAlbumListRequest.pageSession;
        }
        if ((i3 & 4) != 0) {
            i2 = querySharedAlbumListRequest.index;
        }
        return querySharedAlbumListRequest.copy(i, str, i2);
    }

    public final int component1() {
        return this.pageSize;
    }

    public final String component2() {
        return this.pageSession;
    }

    public final int component3() {
        return this.index;
    }

    public final QuerySharedAlbumListRequest copy(int i, String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "pageSession");
        return new QuerySharedAlbumListRequest(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuerySharedAlbumListRequest)) {
            return false;
        }
        QuerySharedAlbumListRequest querySharedAlbumListRequest = (QuerySharedAlbumListRequest) obj;
        if (this.pageSize == querySharedAlbumListRequest.pageSize && Intrinsics.areEqual(this.pageSession, querySharedAlbumListRequest.pageSession) && this.index == querySharedAlbumListRequest.index) {
            return true;
        }
        return false;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getPageSession() {
        return this.pageSession;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        return Integer.hashCode(this.index) + nl.b(this.pageSession, Integer.hashCode(this.pageSize) * 31, 31);
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setPageSession(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageSession = str;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QuerySharedAlbumListRequest(pageSize=");
        sb.append(this.pageSize);
        sb.append(", pageSession=");
        sb.append(this.pageSession);
        sb.append(", index=");
        return kj1.a(sb, this.index, ')');
    }

    public /* synthetic */ QuerySharedAlbumListRequest(int i, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 20 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? 0 : i2);
    }

    public QuerySharedAlbumListRequest(int i, String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "pageSession");
        this.pageSize = i;
        this.pageSession = str;
        this.index = i2;
    }
}
