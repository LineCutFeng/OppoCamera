package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.searchpage.SearchRecommendFragment;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class okj implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.a f8097a;
    public final /* synthetic */ int b;

    public /* synthetic */ okj(SearchRecommendFragment.SearchRecommendRecyclerViewAdapter.a aVar, int i) {
        this.f8097a = aVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f8097a.z(this.b);
    }
}
