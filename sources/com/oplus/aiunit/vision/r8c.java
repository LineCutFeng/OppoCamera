package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class r8c extends Lambda implements Function0<String> {
    final /* synthetic */ TextView $segmentItemView;
    final /* synthetic */ MapTravelTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r8c(TextView textView, MapTravelTabFragment mapTravelTabFragment) {
        super(0);
        this.$segmentItemView = textView;
        this.this$0 = mapTravelTabFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return " segmentItemView click VIEW " + ((Object) this.$segmentItemView.getText()) + ", currentTabIndex " + this.this$0.q0;
    }
}
