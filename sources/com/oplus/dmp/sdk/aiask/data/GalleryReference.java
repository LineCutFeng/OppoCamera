package com.oplus.dmp.sdk.aiask.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.tmc;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryReference.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006!"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/GalleryReference;", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", SearchProtocol.DOC_ID_FIELD_NAME, "", "uri", "", "curMediaId", "mediaIdList", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, "", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;J)V", "getCurMediaId", "()Ljava/lang/String;", "getDate", "()J", "getDocID", "()I", "getMediaIdList", "()Ljava/util/List;", "getUri", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GalleryReference extends Reference {
    private final String curMediaId;
    private final long date;
    private final int docID;
    private final List<String> mediaIdList;
    private final String uri;

    public /* synthetic */ GalleryReference(int i, String str, String str2, List list, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, str, str2, list, j);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.dmp.sdk.aiask.data.GalleryReference */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalleryReference copy$default(GalleryReference galleryReference, int i, String str, String str2, List list, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = galleryReference.docID;
        }
        if ((i2 & 2) != 0) {
            str = galleryReference.uri;
        }
        if ((i2 & 4) != 0) {
            str2 = galleryReference.curMediaId;
        }
        if ((i2 & 8) != 0) {
            list = galleryReference.mediaIdList;
        }
        if ((i2 & 16) != 0) {
            j = galleryReference.date;
        }
        return galleryReference.copy(i, str, str2, list, j);
    }

    public final int component1() {
        return this.docID;
    }

    public final String component2() {
        return this.uri;
    }

    public final String component3() {
        return this.curMediaId;
    }

    public final List<String> component4() {
        return this.mediaIdList;
    }

    public final long component5() {
        return this.date;
    }

    public final GalleryReference copy(int i, String str, String str2, List<String> list, long j) {
        Intrinsics.checkNotNullParameter(str, "uri");
        Intrinsics.checkNotNullParameter(str2, "curMediaId");
        Intrinsics.checkNotNullParameter(list, "mediaIdList");
        return new GalleryReference(i, str, str2, list, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GalleryReference)) {
            return false;
        }
        GalleryReference galleryReference = (GalleryReference) obj;
        if (this.docID == galleryReference.docID && Intrinsics.areEqual(this.uri, galleryReference.uri) && Intrinsics.areEqual(this.curMediaId, galleryReference.curMediaId) && Intrinsics.areEqual(this.mediaIdList, galleryReference.mediaIdList) && this.date == galleryReference.date) {
            return true;
        }
        return false;
    }

    public final String getCurMediaId() {
        return this.curMediaId;
    }

    public final long getDate() {
        return this.date;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public int getDocID() {
        return this.docID;
    }

    public final List<String> getMediaIdList() {
        return this.mediaIdList;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return Long.hashCode(this.date) + ra3.a(this.mediaIdList, nl.b(this.curMediaId, nl.b(this.uri, Integer.hashCode(this.docID) * 31, 31), 31), 31);
    }

    public String toString() {
        int i = this.docID;
        String str = this.uri;
        String str2 = this.curMediaId;
        List<String> list = this.mediaIdList;
        long j = this.date;
        StringBuilder b = s13.b("GalleryReference(docID=", i, ", uri=", str, ", curMediaId=");
        b.append(str2);
        b.append(", mediaIdList=");
        b.append(list);
        b.append(", date=");
        return tmc.a(b, j, ")");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryReference(int i, String str, String str2, List<String> list, long j) {
        super(QueryScope.PICTURE, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "uri");
        Intrinsics.checkNotNullParameter(str2, "curMediaId");
        Intrinsics.checkNotNullParameter(list, "mediaIdList");
        this.docID = i;
        this.uri = str;
        this.curMediaId = str2;
        this.mediaIdList = list;
        this.date = j;
    }
}
