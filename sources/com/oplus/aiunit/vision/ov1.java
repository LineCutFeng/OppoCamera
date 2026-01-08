package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel;
import java.util.ArrayList;

/* compiled from: BaseSharedAlbumTabListFragment.kt */
/* loaded from: classes10.dex */
public final class ov1 extends lk {
    public final ArrayList b;

    public ov1(BaseSharedAlbumTabListFragment<Object, uln, BaseSharedAlbumListViewModel<Object, Object>> baseSharedAlbumTabListFragment) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(baseSharedAlbumTabListFragment.J2());
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
