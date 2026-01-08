package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetHeaderViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetHeaderViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetHeaderViewDataBinding$getDiffCallback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,556:1\n1#2:557\n*E\n"})
/* loaded from: classes8.dex */
public final class zye extends BaseListFragment.b<AlbumViewData> {
    public final /* synthetic */ vye d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zye(vye vye, BaseListAdapter<AlbumViewData> baseListAdapter) {
        super(baseListAdapter);
        this.d = vye;
    }

    @Override // com.oplus.aiunit.vision.mj5, com.oplus.aiunit.vision.c6n
    public final void onInserted(int i, int i2) {
        RecyclerView recyclerView;
        boolean z;
        super.onInserted(i, i2);
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = this.d.u;
        if (personPetAlbumSetHeaderView != null && (recyclerView = personPetAlbumSetHeaderView.getRecyclerView()) != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                recyclerView = null;
            }
            if (recyclerView == null) {
                return;
            }
            if (recyclerView.isComputingLayout() || recyclerView.isAnimating()) {
                recyclerView.post(new yye(recyclerView, 0));
            } else {
                recyclerView.scrollToPosition(0);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mj5, com.oplus.aiunit.vision.c6n
    public final void onRemoved(int i, int i2) {
        RecyclerView recyclerView;
        AlbumViewData albumViewData;
        boolean z;
        AlbumViewData[] albumViewDataArr;
        super.onRemoved(i, i2);
        vye vye = this.d;
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = vye.u;
        if (personPetAlbumSetHeaderView != null && (recyclerView = personPetAlbumSetHeaderView.getRecyclerView()) != null) {
            ListViewModel<wmc, AlbumViewData>.a value = vye.y().getActiveInfoLiveData().getValue();
            if (value == null || (albumViewDataArr = value.f13734a) == null) {
                albumViewData = null;
            } else {
                albumViewData = (AlbumViewData) ArraysKt.firstOrNull(albumViewDataArr);
            }
            if (albumViewData == null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                recyclerView = null;
            }
            if (recyclerView != null) {
                vye.y().releaseViewDataAndRange();
                MultiTypeListAdapter multiTypeListAdapter = this.c;
                vei vei = multiTypeListAdapter.h;
                vei.f11210a = -1;
                vei.b = -1;
                multiTypeListAdapter.N();
                if (!vye.v) {
                    return;
                }
                if (recyclerView.isComputingLayout() || recyclerView.isAnimating()) {
                    recyclerView.post(new xpk(2, recyclerView, this));
                } else {
                    recyclerView.scrollToPosition(multiTypeListAdapter.getItemCount() - 1);
                }
            }
        }
    }
}
