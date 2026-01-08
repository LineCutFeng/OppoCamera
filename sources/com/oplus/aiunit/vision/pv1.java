package com.oplus.aiunit.vision;

import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseSharedAlbumTabListFragment.kt */
/* loaded from: classes10.dex */
public final class pv1 implements o8i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseSharedAlbumTabListFragment<Object, uln, BaseSharedAlbumListViewModel<Object, Object>> f8697a;

    public pv1(BaseSharedAlbumTabListFragment<Object, uln, BaseSharedAlbumListViewModel<Object, Object>> baseSharedAlbumTabListFragment) {
        this.f8697a = baseSharedAlbumTabListFragment;
    }

    @Override // com.oplus.aiunit.vision.o8i
    public final void a() {
        boolean z;
        boolean z2;
        kg8.e("BaseSharedAlbumListFragment", "initBounceLayout, startLoadingMore", null);
        BaseSharedAlbumTabListFragment<Object, uln, BaseSharedAlbumListViewModel<Object, Object>> baseSharedAlbumTabListFragment = this.f8697a;
        BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel = baseSharedAlbumTabListFragment.Q;
        if (baseSharedAlbumListViewModel == null || !baseSharedAlbumListViewModel.f15451a) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (NetworkMonitor.d) {
                BaseSharedAlbumListViewModel<Object, Object> baseSharedAlbumListViewModel2 = baseSharedAlbumTabListFragment.Q;
                if (baseSharedAlbumListViewModel2 != null) {
                    kg8.e("BaseSharedAlbumListViewModel", "loadMore, loadMore()", null);
                    if (baseSharedAlbumListViewModel2.F()) {
                        if (baseSharedAlbumListViewModel2.F()) {
                            z2 = ((kpi) baseSharedAlbumListViewModel2.b.getValue()).a();
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            baseSharedAlbumListViewModel2.f15451a = true;
                            Job unused = BuildersKt__Builders_commonKt.launch$default(baseSharedAlbumListViewModel2, Dispatchers.getIO(), null, new nv1(baseSharedAlbumListViewModel2, false, null), 2, null);
                            return;
                        }
                    }
                    baseSharedAlbumListViewModel2.f.postValue(-1);
                    baseSharedAlbumListViewModel2.f15451a = false;
                    return;
                }
                return;
            }
            kim.g(R$string.shared_album_no_network_load_failed);
            PullLayout pullLayout = baseSharedAlbumTabListFragment.H;
            if (pullLayout != null) {
                pullLayout.post(new iq2(baseSharedAlbumTabListFragment, 3));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o8i
    public final void b() {
        kg8.e("BaseSharedAlbumListFragment", "initBounceLayout, startRefresh", null);
        this.f8697a.U2();
    }
}
