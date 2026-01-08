package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class i8c extends Lambda implements Function0<String> {
    final /* synthetic */ int $positionFrom;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i8c(int i) {
        super(0);
        this.$positionFrom = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("selectedChangeListener positionFrom "), this.$positionFrom, ", not valid, no need to setPagers currentItem");
    }
}
