package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.rd5;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuerySharedAlbumListBean.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b!\b\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JO\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\bHÖ\u0001R&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019¨\u0006-"}, d2 = {"Lcom/oplus/sharealbum/bean/QuerySharedAlbumListResponse;", "", "pageSize", "", "complete", "", "index", "pageSession", "", GalleryOpenProvider.COLUMN_COUNT, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, "", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "(IZILjava/lang/String;ILjava/util/List;)V", "getAlbum", "()Ljava/util/List;", "setAlbum", "(Ljava/util/List;)V", "getComplete", "()Z", "setComplete", "(Z)V", "getCount", "()I", "setCount", "(I)V", "getIndex", "setIndex", "getPageSession", "()Ljava/lang/String;", "setPageSession", "(Ljava/lang/String;)V", "getPageSize", "setPageSize", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QuerySharedAlbumListResponse {
    @SerializedName("atlas")
    private List<SharedAlbumResponse> album;
    private boolean complete;
    private int count;
    private int index;
    private String pageSession;
    private int pageSize;

    public QuerySharedAlbumListResponse() {
        this(0, false, 0, null, 0, null, 63, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.sharealbum.bean.QuerySharedAlbumListResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuerySharedAlbumListResponse copy$default(QuerySharedAlbumListResponse querySharedAlbumListResponse, int i, boolean z, int i2, String str, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = querySharedAlbumListResponse.pageSize;
        }
        if ((i4 & 2) != 0) {
            z = querySharedAlbumListResponse.complete;
        }
        if ((i4 & 4) != 0) {
            i2 = querySharedAlbumListResponse.index;
        }
        if ((i4 & 8) != 0) {
            str = querySharedAlbumListResponse.pageSession;
        }
        if ((i4 & 16) != 0) {
            i3 = querySharedAlbumListResponse.count;
        }
        if ((i4 & 32) != 0) {
            list = querySharedAlbumListResponse.album;
        }
        return querySharedAlbumListResponse.copy(i, z, i2, str, i3, list);
    }

    public final int component1() {
        return this.pageSize;
    }

    public final boolean component2() {
        return this.complete;
    }

    public final int component3() {
        return this.index;
    }

    public final String component4() {
        return this.pageSession;
    }

    public final int component5() {
        return this.count;
    }

    public final List<SharedAlbumResponse> component6() {
        return this.album;
    }

    public final QuerySharedAlbumListResponse copy(int i, boolean z, int i2, String str, int i3, List<SharedAlbumResponse> list) {
        return new QuerySharedAlbumListResponse(i, z, i2, str, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuerySharedAlbumListResponse)) {
            return false;
        }
        QuerySharedAlbumListResponse querySharedAlbumListResponse = (QuerySharedAlbumListResponse) obj;
        if (this.pageSize == querySharedAlbumListResponse.pageSize && this.complete == querySharedAlbumListResponse.complete && this.index == querySharedAlbumListResponse.index && Intrinsics.areEqual(this.pageSession, querySharedAlbumListResponse.pageSession) && this.count == querySharedAlbumListResponse.count && Intrinsics.areEqual(this.album, querySharedAlbumListResponse.album)) {
            return true;
        }
        return false;
    }

    public final List<SharedAlbumResponse> getAlbum() {
        return this.album;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    public final int getCount() {
        return this.count;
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
        int i;
        int a2 = l65.a(this.index, rd5.a(this.complete, Integer.hashCode(this.pageSize) * 31, 31), 31);
        String str = this.pageSession;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a3 = l65.a(this.count, (a2 + i) * 31, 31);
        List<SharedAlbumResponse> list = this.album;
        if (list != null) {
            i2 = list.hashCode();
        }
        return a3 + i2;
    }

    public final void setAlbum(List<SharedAlbumResponse> list) {
        this.album = list;
    }

    public final void setComplete(boolean z) {
        this.complete = z;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setPageSession(String str) {
        this.pageSession = str;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QuerySharedAlbumListResponse(pageSize=");
        sb.append(this.pageSize);
        sb.append(", complete=");
        sb.append(this.complete);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", pageSession=");
        sb.append(this.pageSession);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", album=");
        return irl.a(sb, this.album, ')');
    }

    public QuerySharedAlbumListResponse(int i, boolean z, int i2, String str, int i3, List<SharedAlbumResponse> list) {
        this.pageSize = i;
        this.complete = z;
        this.index = i2;
        this.pageSession = str;
        this.count = i3;
        this.album = list;
    }

    public /* synthetic */ QuerySharedAlbumListResponse(int i, boolean z, int i2, String str, int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? false : z, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? null : str, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? null : list);
    }
}
