package com.oplus.aiunit.vision;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleKt;
import com.oplus.aiunit.vision.fm6;
import com.oplus.aiunit.vision.q6d;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsDocumentCardView;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchRecommendFragment;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class hof implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5159a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hof(Object obj, int i) {
        this.f5159a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f5159a;
        Object obj = this.b;
        switch (i) {
            case 0:
                PhotoDetailsDocumentCardView photoDetailsDocumentCardView = (PhotoDetailsDocumentCardView) obj;
                int i2 = PhotoDetailsDocumentCardView.m;
                Intrinsics.checkNotNullParameter(photoDetailsDocumentCardView, "this$0");
                PhotoDetailsBaseCardView.a onCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease = photoDetailsDocumentCardView.getOnCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease();
                if (onCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease != null) {
                    onCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease.onClick();
                    return;
                }
                return;
            case 1:
                m1h m1h = (m1h) obj;
                int i3 = m1h.F;
                Intrinsics.checkNotNullParameter(m1h, "this$0");
                FragmentActivity activity = m1h.f7006a.w1().getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            case 2:
                fm6 fm6 = (fm6) obj;
                fm6.getClass();
                view.setSelected(!view.isSelected());
                if (view.isSelected()) {
                    fm6.d dVar = fm6.W;
                    if (dVar != null) {
                        ((q6d.b) dVar).b(0);
                        return;
                    }
                    return;
                }
                fm6.d dVar2 = fm6.W;
                if (dVar2 != null) {
                    ((q6d.b) dVar2).b(1);
                    return;
                }
                return;
            case 3:
                SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.b bVar = (SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.b) obj;
                int i4 = SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.b.e;
                bVar.getClass();
                kg8.e("SearchRecommendFragment", "RECORD onClick", null);
                SearchRecommendFragment.SearchRecommendRecyclerViewAdapter searchRecommendRecyclerViewAdapter = SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.this;
                tij tij = SearchRecommendFragment.this.D;
                if (tij != null) {
                    kg8.c("SearchActivity", 3, new rij(0));
                    BuildersKt.launch(LifecycleKt.getCoroutineScope(((SearchActivity) tij).getLifecycle()), Dispatchers.getIO(), CoroutineStart.DEFAULT, new bij());
                    umj.c("2006004001", new omj(umj.f10885a));
                    searchRecommendRecyclerViewAdapter.d.remove(4096);
                    searchRecommendRecyclerViewAdapter.b.remove(4096);
                    searchRecommendRecyclerViewAdapter.f15342a.remove((Object) 4096);
                    searchRecommendRecyclerViewAdapter.notifyItemRemoved(0);
                    return;
                }
                return;
            default:
                BaseSharedAlbumTabListFragment baseSharedAlbumTabListFragment = (BaseSharedAlbumTabListFragment) obj;
                int i5 = BaseSharedAlbumTabListFragment.T;
                Intrinsics.checkNotNullParameter(baseSharedAlbumTabListFragment, "this$0");
                if (bc3.a()) {
                    baseSharedAlbumTabListFragment.S2(103);
                    return;
                }
                return;
        }
    }
}
