package com.oplus.gallery.albumsetpage.selection.viewdata;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionAlbumSetAlbumViewData.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/viewdata/SelectionAlbumSetAlbumViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "albumViewData", "(Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SelectionAlbumSetAlbumViewData extends AlbumViewData {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionAlbumSetAlbumViewData(AlbumViewData albumViewData) {
        super(albumViewData.getId(), albumViewData.getPosition(), albumViewData.getModelType(), albumViewData.isMediaAlbum(), albumViewData.getVersion(), albumViewData.getTotalCount(), albumViewData.getTitle(), albumViewData.getSubTitle(), albumViewData.getDescription(), albumViewData.getThumbnail(), albumViewData.getSpecifiedCount(), albumViewData.getSupportedAbilities(), albumViewData.getAlbumId());
        Intrinsics.checkNotNullParameter(albumViewData, "albumViewData");
    }
}
