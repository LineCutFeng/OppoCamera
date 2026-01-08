package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import com.oplus.aiunit.vision.nl7;
import com.oplus.aiunit.vision.tkj;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;
import com.oplus.gallery.searchpage.ui.SearchView;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class elj implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultFragment.SearchResultGridAdapter f3748a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rlj c;

    public /* synthetic */ elj(SearchResultFragment.SearchResultGridAdapter searchResultGridAdapter, int i, rlj rlj) {
        this.f3748a = searchResultGridAdapter;
        this.b = i;
        this.c = rlj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fue fue;
        fue fue2;
        qlj qlj;
        SearchResultFragment.SearchResultGridAdapter searchResultGridAdapter = this.f3748a;
        int i = this.b;
        rlj rlj = this.c;
        SearchResultFragment searchResultFragment = SearchResultFragment.this;
        tij tij = searchResultFragment.F;
        if (!(tij == null || (qlj = searchResultFragment.j0) == null)) {
            String str = qlj.f9050a;
            SearchActivity searchActivity = (SearchActivity) tij;
            if (searchResultGridAdapter.g) {
                searchActivity.F0(str);
            }
        }
        SearchResultFragment searchResultFragment2 = SearchResultFragment.this;
        String str2 = searchResultGridAdapter.c;
        String str3 = searchResultGridAdapter.d;
        int i2 = rlj.f9530a;
        int i3 = rlj.c;
        boolean z = searchResultGridAdapter.g;
        searchResultFragment2.getClass();
        kg8.c("SearchResultFragment", 3, new Function0(i, str2, i2) { // from class: com.oplus.aiunit.vision.wkj

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f11732a;
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;

            {
                this.f11732a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = SearchResultFragment.E0;
                return "startPicture , position = " + this.f11732a + "galleryIdList = " + this.b + ", id = " + this.c;
            }
        });
        if (z) {
            fue = t1l.d1.c(str2.hashCode());
            ckj ckj = (ckj) j45.h(fue);
            if (ckj == null) {
                kg8.o("SearchResultFragment", "startPicture, goToMultiModalAlbumPage error, album is null, path = " + fue, null);
                return;
            }
            ckj.d0(new nl7.a(str3));
            if (ckj.J0().isEmpty()) {
                ckj.n();
            }
        } else {
            fue = t1l.c1.c(str2.hashCode());
            tkj tkj = (tkj) j45.h(fue);
            if (tkj == null) {
                kg8.o("SearchResultFragment", "startPicture, goToAlbumPage error, album is null, path = " + fue, null);
                return;
            }
            tkj.d0(new tkj.a(str2, zjj.b(), 8192, false, e01.j().e()));
        }
        if (i3 == 3) {
            umj.c("2006004001", new nmj(searchResultFragment2.g0, umj.f10885a));
            fue2 = lxb.n0.c(i2);
        } else {
            umj.c("2006004001", new lmj(searchResultFragment2.g0, umj.f10885a));
            fue2 = uvb.q0.c(i2);
        }
        Bundle bundle = new Bundle();
        bundle.putString("media-set-path", fue.toString());
        bundle.putString("media-item-path", fue2.toString());
        bundle.putInt("index-hint", i);
        bundle.putBoolean("key_enter_photo_animate", true);
        bundle.putString("position_controller", searchResultFragment2.C);
        bundle.putParcelable("open-animation-rect", searchResultFragment2.n1(i, true));
        tij tij2 = searchResultFragment2.F;
        if (tij2 != null) {
            SearchActivity searchActivity2 = (SearchActivity) tij2;
            SearchView searchView = searchActivity2.P;
            if (searchView != null) {
                searchView.clearFocus();
            }
            GallerySearchLayout gallerySearchLayout = searchActivity2.O;
            if (gallerySearchLayout != null) {
                gallerySearchLayout.b(false);
            }
        }
        searchResultFragment2.A2(null, e65.c(searchResultFragment2.getActivity()), new pkh("router://picture3d/picture_fragment"), "default_tag", null, bundle, new int[]{0, 0, 0, 0});
    }
}
