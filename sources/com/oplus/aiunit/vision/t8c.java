package com.oplus.aiunit.vision;

import androidx.viewpager2.widget.ViewPager2;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class t8c implements mwe.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MapTravelTabFragment f10249a;

    public t8c(MapTravelTabFragment mapTravelTabFragment) {
        this.f10249a = mapTravelTabFragment;
    }

    @Override // com.oplus.aiunit.vision.mwe.a
    public final void a() {
        ViewPager2 viewPager2 = this.f10249a.h0;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(1, true);
        }
    }
}
