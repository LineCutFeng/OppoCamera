package com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.helper;

import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.x76;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutViewDataDiffCallback.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/viewmodel/helper/EditShortcutViewDataDiffCallback;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffCallback;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditShortcutViewDataDiffCallback extends BaseDiffCallback<AlbumViewData> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditShortcutViewDataDiffCallback(List<? extends AlbumViewData> list, List<? extends AlbumViewData> list2) {
        super(list, list2);
        Intrinsics.checkNotNullParameter(list, "oldList");
        Intrinsics.checkNotNullParameter(list2, "newList");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        boolean z;
        ax1 ax1;
        AlbumViewData albumViewData = (AlbumViewData) this.f13730a.get(i);
        AlbumViewData albumViewData2 = (AlbumViewData) this.b.get(i2);
        if (albumViewData2 == null || !albumViewData2.needUpdateUI(albumViewData)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ax1 ax12 = null;
            if (albumViewData != null) {
                ax1 = albumViewData.getThumbnail();
            } else {
                ax1 = null;
            }
            if (albumViewData2 != null) {
                ax12 = albumViewData2.getThumbnail();
            }
            if (Intrinsics.areEqual(ax1, ax12)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        boolean z;
        AlbumViewData albumViewData = (AlbumViewData) this.f13730a.get(i);
        AlbumViewData albumViewData2 = (AlbumViewData) this.b.get(i2);
        if (!(albumViewData2 instanceof MediaAlbumViewData) || !(albumViewData instanceof MediaAlbumViewData)) {
            if (albumViewData2 != null) {
                if (albumViewData == null || albumViewData2.getAlbumId() != albumViewData.getAlbumId()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && x76.h(albumViewData2) == x76.h(albumViewData)) {
                    return true;
                }
            }
        } else if (((MediaAlbumViewData) albumViewData2).getAlbumId() == ((MediaAlbumViewData) albumViewData).getAlbumId()) {
            return true;
        }
        return false;
    }
}
