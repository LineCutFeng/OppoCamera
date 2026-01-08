package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchResultFragment;

/* compiled from: SearchResultFragment.java */
/* loaded from: classes10.dex */
public final class blj implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultFragment f2423a;

    public blj(SearchResultFragment searchResultFragment) {
        this.f2423a = searchResultFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SearchResultFragment searchResultFragment = this.f2423a;
        if (searchResultFragment.F != null) {
            ((SearchActivity) searchResultFragment.F).D0(128, (String) view.getTag(), null);
        }
    }
}
