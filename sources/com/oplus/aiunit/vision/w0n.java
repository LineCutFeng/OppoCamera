package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class w0n extends Lambda implements Function0<String> {
    final /* synthetic */ p0n this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w0n(p0n p0n) {
        super(0);
        this.this$0 = p0n;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.this$0.d, new StringBuilder("isValidDTTravelData, validTravelList size:"));
    }
}
