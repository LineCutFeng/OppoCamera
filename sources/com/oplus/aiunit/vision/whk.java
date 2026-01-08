package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumFileResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumUserResponse;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumViewData.kt */
/* loaded from: classes10.dex */
public final class whk extends uln {

    /* renamed from: a  reason: collision with root package name */
    public final SharedAlbumResponse f11700a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public whk(SharedAlbumResponse sharedAlbumResponse) {
        super("", 0, "/Shared/SharedAlbum");
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, "data");
        this.f11700a = sharedAlbumResponse;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof whk)) {
            return false;
        }
        return Intrinsics.areEqual(this.f11700a.getAlbumId(), ((whk) obj).f11700a.getAlbumId());
    }

    public final int hashCode() {
        String albumId = this.f11700a.getAlbumId();
        if (albumId != null) {
            return albumId.hashCode();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.uln
    public final boolean isContentEquals(uln uln) {
        String str;
        String str2;
        String str3;
        if (!(uln instanceof whk)) {
            return false;
        }
        SharedAlbumResponse sharedAlbumResponse = this.f11700a;
        whk whk = (whk) uln;
        if (sharedAlbumResponse.getTotalFileCount() != whk.f11700a.getTotalFileCount()) {
            return false;
        }
        SharedAlbumFileResponse coverFile = sharedAlbumResponse.getCoverFile();
        String str4 = null;
        if (coverFile != null) {
            str = coverFile.getFileId();
        } else {
            str = null;
        }
        SharedAlbumFileResponse coverFile2 = whk.f11700a.getCoverFile();
        if (coverFile2 != null) {
            str2 = coverFile2.getFileId();
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str, str2) || sharedAlbumResponse.isCoverThumbnailDownloaded() != whk.f11700a.isCoverThumbnailDownloaded() || !Intrinsics.areEqual(sharedAlbumResponse.getAlbumName(), whk.f11700a.getAlbumName())) {
            return false;
        }
        SharedAlbumUserResponse owner = sharedAlbumResponse.getOwner();
        if (owner != null) {
            str3 = owner.getUserName();
        } else {
            str3 = null;
        }
        SharedAlbumUserResponse owner2 = whk.f11700a.getOwner();
        if (owner2 != null) {
            str4 = owner2.getUserName();
        }
        if (Intrinsics.areEqual(str3, str4)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.uln
    public final boolean isThumbnailSame(uln uln) {
        String str;
        if (!(uln instanceof whk)) {
            return false;
        }
        SharedAlbumResponse sharedAlbumResponse = this.f11700a;
        SharedAlbumFileResponse coverFile = sharedAlbumResponse.getCoverFile();
        String str2 = null;
        if (coverFile != null) {
            str = coverFile.getFileId();
        } else {
            str = null;
        }
        whk whk = (whk) uln;
        SharedAlbumFileResponse coverFile2 = whk.f11700a.getCoverFile();
        if (coverFile2 != null) {
            str2 = coverFile2.getFileId();
        }
        if (!Intrinsics.areEqual(str, str2) || sharedAlbumResponse.isCoverThumbnailDownloaded() != whk.f11700a.isCoverThumbnailDownloaded()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.uln
    public final boolean needUpdateUI(uln uln) {
        return !isContentEquals(uln);
    }
}
