package com.oplus.aiunit.vision;

import android.widget.AbsListView;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;

/* compiled from: SearchResultFragment.java */
/* loaded from: classes10.dex */
public final class clj implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultFragment f2885a;

    public clj(SearchResultFragment searchResultFragment) {
        this.f2885a = searchResultFragment;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        GallerySearchLayout gallerySearchLayout;
        tij tij = this.f2885a.F;
        if (tij != null && (gallerySearchLayout = ((SearchActivity) tij).O) != null && i == 1) {
            gallerySearchLayout.b(false);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
