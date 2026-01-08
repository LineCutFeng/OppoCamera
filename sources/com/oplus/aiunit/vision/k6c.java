package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.map.IMapAbility;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapAdapterImpl.kt */
/* loaded from: classes9.dex */
public final class k6c extends Lambda implements Function0<String> {
    final /* synthetic */ IMapAbility.a $captureMapRegionListener;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k6c(IMapAbility.a aVar) {
        super(0);
        this.$captureMapRegionListener = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "registerCaptureMapRegionListener captureMapRegionListener " + this.$captureMapRegionListener;
    }
}
