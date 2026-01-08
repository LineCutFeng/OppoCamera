package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zyb implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationSuggestionFragment.a f13189a;
    public final /* synthetic */ int b;

    public /* synthetic */ zyb(LocationSuggestionFragment.a aVar, int i) {
        this.f13189a = aVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LocationSuggestionFragment.a aVar = this.f13189a;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        aVar.getClass();
        if (bc3.a()) {
            StringBuilder sb = new StringBuilder("onItemClick. position=");
            int i = this.b;
            d3c.a(sb, i, "LocationSuggestionFragment", null);
            kyb kyb = aVar.f15372a.get(i);
            pkh pkh = new pkh("router://main/time_node_fragment");
            int[] iArr = BaseFragment.B;
            Bundle bundle = new Bundle();
            bundle.putString("media-path", kyb.b);
            bundle.putString("album_title", kyb.f6534a);
            bundle.putBoolean("show_map_title", false);
            bundle.putBoolean("from_search_activity", true);
            bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "local_album");
            BaseFragment.D2(aVar.c, null, 0, pkh, null, null, bundle, iArr, 27);
            tij tij = aVar.c.F;
            if (tij != null) {
                ((SearchActivity) tij).B0();
            }
        }
    }
}
