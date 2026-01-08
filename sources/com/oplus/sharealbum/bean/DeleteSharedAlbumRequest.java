package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeleteSharedAlbumRequest.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/oplus/sharealbum/bean/DeleteSharedAlbumRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "albumId", "", "(Ljava/lang/String;)V", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DeleteSharedAlbumRequest extends SharedAlbumRequest {
    @SerializedName("atlasId")
    private String albumId;

    public DeleteSharedAlbumRequest() {
        this(null, 1, null);
    }

    public static /* synthetic */ DeleteSharedAlbumRequest copy$default(DeleteSharedAlbumRequest deleteSharedAlbumRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deleteSharedAlbumRequest.albumId;
        }
        return deleteSharedAlbumRequest.copy(str);
    }

    public final String component1() {
        return this.albumId;
    }

    public final DeleteSharedAlbumRequest copy(String str) {
        return new DeleteSharedAlbumRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof DeleteSharedAlbumRequest) && Intrinsics.areEqual(this.albumId, ((DeleteSharedAlbumRequest) obj).albumId)) {
            return true;
        }
        return false;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public int hashCode() {
        String str = this.albumId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public String toString() {
        return q15.a(new StringBuilder("DeleteSharedAlbumRequest(albumId="), this.albumId, ')');
    }

    public /* synthetic */ DeleteSharedAlbumRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public DeleteSharedAlbumRequest(String str) {
        this.albumId = str;
    }
}
