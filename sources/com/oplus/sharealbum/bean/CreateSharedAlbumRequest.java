package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateSharedAlbumRequest.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/oplus/sharealbum/bean/CreateSharedAlbumRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", SmartOpenProvider.COLUMN_ALBUM_NAME, "", "(Ljava/lang/String;)V", "getAlbumName", "()Ljava/lang/String;", "setAlbumName", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CreateSharedAlbumRequest extends SharedAlbumRequest {
    @SerializedName("atlasName")
    private String albumName;

    public CreateSharedAlbumRequest() {
        this(null, 1, null);
    }

    public static /* synthetic */ CreateSharedAlbumRequest copy$default(CreateSharedAlbumRequest createSharedAlbumRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createSharedAlbumRequest.albumName;
        }
        return createSharedAlbumRequest.copy(str);
    }

    public final String component1() {
        return this.albumName;
    }

    public final CreateSharedAlbumRequest copy(String str) {
        Intrinsics.checkNotNullParameter(str, SmartOpenProvider.COLUMN_ALBUM_NAME);
        return new CreateSharedAlbumRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CreateSharedAlbumRequest) && Intrinsics.areEqual(this.albumName, ((CreateSharedAlbumRequest) obj).albumName)) {
            return true;
        }
        return false;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public int hashCode() {
        return this.albumName.hashCode();
    }

    public final void setAlbumName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.albumName = str;
    }

    public String toString() {
        return q15.a(new StringBuilder("CreateSharedAlbumRequest(albumName="), this.albumName, ')');
    }

    public /* synthetic */ CreateSharedAlbumRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public CreateSharedAlbumRequest(String str) {
        Intrinsics.checkNotNullParameter(str, SmartOpenProvider.COLUMN_ALBUM_NAME);
        this.albumName = str;
    }
}
