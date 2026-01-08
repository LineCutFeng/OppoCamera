package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.searchpage.ui.SearchView;

/* compiled from: SearchView.java */
/* loaded from: classes10.dex */
public final class gnj implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f4669a;

    public gnj(SearchView searchView) {
        this.f4669a = searchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        SearchView searchView = this.f4669a;
        View.OnFocusChangeListener onFocusChangeListener = searchView.s;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z);
        }
    }
}
