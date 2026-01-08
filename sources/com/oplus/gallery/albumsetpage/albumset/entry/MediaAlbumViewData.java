package com.oplus.gallery.albumsetpage.albumset.entry;

import android.os.Bundle;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.x76;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaAlbumViewData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010#\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010!\u0012\u0006\u0010%\u001a\u00020\u0015\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010&\u001a\u00020\u0015¢\u0006\u0004\b'\u0010(J\b\u0010\u0002\u001a\u00020\u0000H\u0016J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Lcom/oplus/gallery/albumsetpage/albumset/entry/MediaAlbumViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "copy", "Lcom/oplus/aiunit/vision/uln;", "other", "", "needUpdateUI", "Lcom/oplus/aiunit/vision/thc;", "mediaEntry", "Lcom/oplus/aiunit/vision/thc;", "getMediaEntry", "()Lcom/oplus/aiunit/vision/thc;", "setMediaEntry", "(Lcom/oplus/aiunit/vision/thc;)V", "Lcom/oplus/aiunit/vision/qlc;", "coverMediaItem", "Lcom/oplus/aiunit/vision/qlc;", "getCoverMediaItem", "()Lcom/oplus/aiunit/vision/qlc;", "setCoverMediaItem", "(Lcom/oplus/aiunit/vision/qlc;)V", "", "positionInGroup", "I", "getPositionInGroup", "()I", "setPositionInGroup", "(I)V", "isShowItemDivider", "Z", "()Z", "setShowItemDivider", "(Z)V", "", "id", "modelType", "title", GalleryOpenProvider.COLUMN_COUNT, "position", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/oplus/aiunit/vision/thc;I)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MediaAlbumViewData extends AlbumViewData {
    private qlc coverMediaItem;
    private boolean isShowItemDivider;
    private thc mediaEntry;
    private int positionInGroup;

    public /* synthetic */ MediaAlbumViewData(String str, String str2, String str3, int i, thc thc, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : str3, i, thc, (i3 & 32) != 0 ? 0 : i2);
    }

    public final qlc getCoverMediaItem() {
        return this.coverMediaItem;
    }

    public final thc getMediaEntry() {
        return this.mediaEntry;
    }

    public final int getPositionInGroup() {
        return this.positionInGroup;
    }

    public final boolean isShowItemDivider() {
        return this.isShowItemDivider;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        if (!(uln instanceof MediaAlbumViewData) || x76.h(this) != x76.h((AlbumViewData) uln)) {
            return true;
        }
        MediaAlbumViewData mediaAlbumViewData = (MediaAlbumViewData) uln;
        if (!Intrinsics.areEqual(this.mediaEntry, mediaAlbumViewData.mediaEntry) || this.isShowItemDivider != mediaAlbumViewData.isShowItemDivider || this.positionInGroup != mediaAlbumViewData.positionInGroup || super.needUpdateUI(uln)) {
            return true;
        }
        return false;
    }

    public final void setCoverMediaItem(qlc qlc) {
        this.coverMediaItem = qlc;
    }

    public final void setMediaEntry(thc thc) {
        Intrinsics.checkNotNullParameter(thc, "<set-?>");
        this.mediaEntry = thc;
    }

    public final void setPositionInGroup(int i) {
        this.positionInGroup = i;
    }

    public final void setShowItemDivider(boolean z) {
        this.isShowItemDivider = z;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MediaAlbumViewData(String str, String str2, String str3, int i, thc thc, int i2) {
        super(str, i2, str2, true, 0, i, str3, null, null, null, null, null, 0, 8064, null);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        Intrinsics.checkNotNullParameter(thc, "mediaEntry");
        this.mediaEntry = thc;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData
    public MediaAlbumViewData copy() {
        MediaAlbumViewData mediaAlbumViewData = new MediaAlbumViewData(getId(), getModelType(), getTitle(), getTotalCount(), thc.a(this.mediaEntry), getPosition());
        mediaAlbumViewData.setAlbumId(getAlbumId());
        mediaAlbumViewData.setThumbnail(getThumbnail());
        mediaAlbumViewData.coverMediaItem = this.coverMediaItem;
        Bundle supportedAbilities = getSupportedAbilities();
        mediaAlbumViewData.setSupportedAbilities(supportedAbilities != null ? supportedAbilities.deepCopy() : null);
        mediaAlbumViewData.positionInGroup = this.positionInGroup;
        mediaAlbumViewData.isShowItemDivider = this.isShowItemDivider;
        return mediaAlbumViewData;
    }
}
