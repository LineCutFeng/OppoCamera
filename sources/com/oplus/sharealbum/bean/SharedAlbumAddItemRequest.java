package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.nl;
import com.oplus.sharealbum.bean.QueryItemResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumAddItemRequest.kt */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedAlbumAddItemRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "albumId", "", "spaceId", "addItems", "", "Lcom/oplus/sharealbum/bean/QueryItemResponse$Item;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAddItems", "()Ljava/util/List;", "getAlbumId", "()Ljava/lang/String;", "getSpaceId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SharedAlbumAddItemRequest extends SharedAlbumRequest {
    private final List<QueryItemResponse.Item> addItems;
    @SerializedName("atlasId")
    private final String albumId;
    private final String spaceId;

    public SharedAlbumAddItemRequest(String str, String str2, List<QueryItemResponse.Item> list) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, "spaceId");
        Intrinsics.checkNotNullParameter(list, "addItems");
        this.albumId = str;
        this.spaceId = str2;
        this.addItems = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.SharedAlbumAddItemRequest */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedAlbumAddItemRequest copy$default(SharedAlbumAddItemRequest sharedAlbumAddItemRequest, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharedAlbumAddItemRequest.albumId;
        }
        if ((i & 2) != 0) {
            str2 = sharedAlbumAddItemRequest.spaceId;
        }
        if ((i & 4) != 0) {
            list = sharedAlbumAddItemRequest.addItems;
        }
        return sharedAlbumAddItemRequest.copy(str, str2, list);
    }

    public final String component1() {
        return this.albumId;
    }

    public final String component2() {
        return this.spaceId;
    }

    public final List<QueryItemResponse.Item> component3() {
        return this.addItems;
    }

    public final SharedAlbumAddItemRequest copy(String str, String str2, List<QueryItemResponse.Item> list) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, "spaceId");
        Intrinsics.checkNotNullParameter(list, "addItems");
        return new SharedAlbumAddItemRequest(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAlbumAddItemRequest)) {
            return false;
        }
        SharedAlbumAddItemRequest sharedAlbumAddItemRequest = (SharedAlbumAddItemRequest) obj;
        if (Intrinsics.areEqual(this.albumId, sharedAlbumAddItemRequest.albumId) && Intrinsics.areEqual(this.spaceId, sharedAlbumAddItemRequest.spaceId) && Intrinsics.areEqual(this.addItems, sharedAlbumAddItemRequest.addItems)) {
            return true;
        }
        return false;
    }

    public final List<QueryItemResponse.Item> getAddItems() {
        return this.addItems;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getSpaceId() {
        return this.spaceId;
    }

    public int hashCode() {
        return this.addItems.hashCode() + nl.b(this.spaceId, this.albumId.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumAddItemRequest(albumId=");
        sb.append(this.albumId);
        sb.append(", spaceId=");
        sb.append(this.spaceId);
        sb.append(", addItems=");
        return irl.a(sb, this.addItems, ')');
    }
}
