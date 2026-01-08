package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumDeleteItemRequest.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedAlbumDeleteItemRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "albumId", "", "delGids", "", "(Ljava/lang/String;Ljava/util/Set;)V", "getAlbumId", "()Ljava/lang/String;", "getDelGids", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SharedAlbumDeleteItemRequest extends SharedAlbumRequest {
    @SerializedName("atlasId")
    private final String albumId;
    private final Set<String> delGids;

    public SharedAlbumDeleteItemRequest(String str, Set<String> set) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(set, "delGids");
        this.albumId = str;
        this.delGids = set;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.SharedAlbumDeleteItemRequest */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedAlbumDeleteItemRequest copy$default(SharedAlbumDeleteItemRequest sharedAlbumDeleteItemRequest, String str, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharedAlbumDeleteItemRequest.albumId;
        }
        if ((i & 2) != 0) {
            set = sharedAlbumDeleteItemRequest.delGids;
        }
        return sharedAlbumDeleteItemRequest.copy(str, set);
    }

    public final String component1() {
        return this.albumId;
    }

    public final Set<String> component2() {
        return this.delGids;
    }

    public final SharedAlbumDeleteItemRequest copy(String str, Set<String> set) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(set, "delGids");
        return new SharedAlbumDeleteItemRequest(str, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAlbumDeleteItemRequest)) {
            return false;
        }
        SharedAlbumDeleteItemRequest sharedAlbumDeleteItemRequest = (SharedAlbumDeleteItemRequest) obj;
        if (Intrinsics.areEqual(this.albumId, sharedAlbumDeleteItemRequest.albumId) && Intrinsics.areEqual(this.delGids, sharedAlbumDeleteItemRequest.delGids)) {
            return true;
        }
        return false;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final Set<String> getDelGids() {
        return this.delGids;
    }

    public int hashCode() {
        return this.delGids.hashCode() + (this.albumId.hashCode() * 31);
    }

    public String toString() {
        return "SharedAlbumDeleteItemRequest(albumId=" + this.albumId + ", delGids=" + this.delGids + ')';
    }
}
