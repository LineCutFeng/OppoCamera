package com.oplus.aiunit.vision;

import com.oplus.gallery.mappage.MapViewFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapViewFragment.kt */
/* loaded from: classes9.dex */
public final class a9c extends Lambda implements Function0<Unit> {
    final /* synthetic */ MapViewFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a9c(MapViewFragment mapViewFragment) {
        super(0);
        this.this$0 = mapViewFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!e8k.h(700)) {
            MapViewFragment mapViewFragment = this.this$0;
            int i = MapViewFragment.I0;
            mapViewFragment.x0.launch(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        }
    }
}
