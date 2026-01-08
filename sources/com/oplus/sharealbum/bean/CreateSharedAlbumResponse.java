package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateSharedAlbumResponse.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/oplus/sharealbum/bean/CreateSharedAlbumResponse;", "", FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "(Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;)V", "getAlbum", "()Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "setAlbum", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CreateSharedAlbumResponse {
    @SerializedName("atlas")
    private SharedAlbumResponse album;

    public CreateSharedAlbumResponse() {
        this(null, 1, null);
    }

    public static /* synthetic */ CreateSharedAlbumResponse copy$default(CreateSharedAlbumResponse createSharedAlbumResponse, SharedAlbumResponse sharedAlbumResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            sharedAlbumResponse = createSharedAlbumResponse.album;
        }
        return createSharedAlbumResponse.copy(sharedAlbumResponse);
    }

    public final SharedAlbumResponse component1() {
        return this.album;
    }

    public final CreateSharedAlbumResponse copy(SharedAlbumResponse sharedAlbumResponse) {
        return new CreateSharedAlbumResponse(sharedAlbumResponse);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CreateSharedAlbumResponse) && Intrinsics.areEqual(this.album, ((CreateSharedAlbumResponse) obj).album)) {
            return true;
        }
        return false;
    }

    public final SharedAlbumResponse getAlbum() {
        return this.album;
    }

    public int hashCode() {
        SharedAlbumResponse sharedAlbumResponse = this.album;
        if (sharedAlbumResponse == null) {
            return 0;
        }
        return sharedAlbumResponse.hashCode();
    }

    public final void setAlbum(SharedAlbumResponse sharedAlbumResponse) {
        this.album = sharedAlbumResponse;
    }

    public String toString() {
        return "CreateSharedAlbumResponse(album=" + this.album + ')';
    }

    public CreateSharedAlbumResponse(SharedAlbumResponse sharedAlbumResponse) {
        this.album = sharedAlbumResponse;
    }

    public /* synthetic */ CreateSharedAlbumResponse(SharedAlbumResponse sharedAlbumResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : sharedAlbumResponse);
    }
}
