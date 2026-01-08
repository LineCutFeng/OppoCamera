package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DTTravelApi.kt */
/* loaded from: classes9.dex */
public final class y25 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<String> $travelData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y25(Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$travelData = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getDTLabelData, travelData:" + this.$travelData.element;
    }
}
