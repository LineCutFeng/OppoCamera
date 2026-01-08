package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.mappage.MapViewFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapViewFragment.kt */
/* loaded from: classes9.dex */
public final class z8c extends Lambda implements Function0<Unit> {
    final /* synthetic */ MapViewFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z8c(MapViewFragment mapViewFragment) {
        super(0);
        this.this$0 = mapViewFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        MapViewFragment mapViewFragment = this.this$0;
        int i = MapViewFragment.I0;
        ((BaseActivity) mapViewFragment.h0.getValue()).onBackPressed();
    }
}
