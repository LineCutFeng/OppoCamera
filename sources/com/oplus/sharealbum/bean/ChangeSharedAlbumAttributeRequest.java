package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChangeSharedAlbumAttributeRequest.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/oplus/sharealbum/bean/ChangeSharedAlbumAttributeRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "albumId", "", SmartOpenProvider.COLUMN_ALBUM_NAME, "(Ljava/lang/String;Ljava/lang/String;)V", "getAlbumId", "()Ljava/lang/String;", "setAlbumId", "(Ljava/lang/String;)V", "getAlbumName", "setAlbumName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ChangeSharedAlbumAttributeRequest extends SharedAlbumRequest {
    @SerializedName("atlasId")
    private String albumId;
    @SerializedName("atlasName")
    private String albumName;

    public ChangeSharedAlbumAttributeRequest() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ ChangeSharedAlbumAttributeRequest copy$default(ChangeSharedAlbumAttributeRequest changeSharedAlbumAttributeRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = changeSharedAlbumAttributeRequest.albumId;
        }
        if ((i & 2) != 0) {
            str2 = changeSharedAlbumAttributeRequest.albumName;
        }
        return changeSharedAlbumAttributeRequest.copy(str, str2);
    }

    public final String component1() {
        return this.albumId;
    }

    public final String component2() {
        return this.albumName;
    }

    public final ChangeSharedAlbumAttributeRequest copy(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, SmartOpenProvider.COLUMN_ALBUM_NAME);
        return new ChangeSharedAlbumAttributeRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeSharedAlbumAttributeRequest)) {
            return false;
        }
        ChangeSharedAlbumAttributeRequest changeSharedAlbumAttributeRequest = (ChangeSharedAlbumAttributeRequest) obj;
        if (Intrinsics.areEqual(this.albumId, changeSharedAlbumAttributeRequest.albumId) && Intrinsics.areEqual(this.albumName, changeSharedAlbumAttributeRequest.albumName)) {
            return true;
        }
        return false;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public int hashCode() {
        return this.albumName.hashCode() + (this.albumId.hashCode() * 31);
    }

    public final void setAlbumId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.albumId = str;
    }

    public final void setAlbumName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.albumName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChangeSharedAlbumAttributeRequest(albumId=");
        sb.append(this.albumId);
        sb.append(", albumName=");
        return q15.a(sb, this.albumName, ')');
    }

    public /* synthetic */ ChangeSharedAlbumAttributeRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }

    public ChangeSharedAlbumAttributeRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, SmartOpenProvider.COLUMN_ALBUM_NAME);
        this.albumId = str;
        this.albumName = str2;
    }
}
