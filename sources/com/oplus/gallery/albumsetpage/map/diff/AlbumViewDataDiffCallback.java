package com.oplus.gallery.albumsetpage.map.diff;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumViewDataDiffCallback.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/albumsetpage/map/diff/AlbumViewDataDiffCallback;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffCallback;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AlbumViewDataDiffCallback extends BaseDiffCallback<AlbumViewData> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumViewDataDiffCallback(List<? extends AlbumViewData> list, List<? extends AlbumViewData> list2) {
        super(list, list2);
        Intrinsics.checkNotNullParameter(list, "oldList");
        Intrinsics.checkNotNullParameter(list2, "newList");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        AlbumViewData albumViewData = (AlbumViewData) this.f13730a.get(i);
        AlbumViewData albumViewData2 = (AlbumViewData) this.b.get(i2);
        if (albumViewData2 == null || !albumViewData2.isContentEquals(albumViewData)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        boolean z;
        AlbumViewData albumViewData = (AlbumViewData) this.f13730a.get(i);
        AlbumViewData albumViewData2 = (AlbumViewData) this.b.get(i2);
        if (albumViewData2 == null) {
            return false;
        }
        if (albumViewData == null || albumViewData2.getAlbumId() != albumViewData.getAlbumId()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }
}
