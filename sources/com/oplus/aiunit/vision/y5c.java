package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.dda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapAdapterImpl.kt */
/* loaded from: classes9.dex */
public final class y5c extends Lambda implements Function0<String> {
    final /* synthetic */ dda.d $markerOption;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y5c(dda.d dVar) {
        super(0);
        this.$markerOption = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addMarker markerOption " + this.$markerOption + " start";
    }
}
