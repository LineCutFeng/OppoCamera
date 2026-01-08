package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class r0n extends Lambda implements Function0<String> {
    final /* synthetic */ int $insertNewTravelData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r0n(int i) {
        super(0);
        this.$insertNewTravelData = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dealExistNewTravelDataNotInTravelTable, insertNewTravelData size:" + this.$insertNewTravelData;
    }
}
