package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchRecommendFragment;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;

/* compiled from: SearchRecommendFragment.java */
/* loaded from: classes10.dex */
public final class lkj extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchRecommendFragment f6817a;

    public lkj(SearchRecommendFragment searchRecommendFragment) {
        this.f6817a = searchRecommendFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        GallerySearchLayout gallerySearchLayout;
        super.onScrollStateChanged(recyclerView, i);
        tij tij = this.f6817a.D;
        if (tij != null && (gallerySearchLayout = ((SearchActivity) tij).O) != null && i == 1) {
            gallerySearchLayout.b(false);
        }
    }
}
