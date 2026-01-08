package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class k8c extends Lambda implements Function0<String> {
    final /* synthetic */ MapTravelTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k8c(MapTravelTabFragment mapTravelTabFragment) {
        super(0);
        this.this$0 = mapTravelTabFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("initViewPager firstSelectMap "), this.this$0.q0, ' ');
    }
}
