package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.p0n;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class f1n extends Lambda implements Function0<String> {
    final /* synthetic */ p0n.a $newDTResidence;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f1n(p0n.a aVar) {
        super(0);
        this.$newDTResidence = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateDTResidence, newDTResidence:" + MapsKt.toList(this.$newDTResidence.f8304a);
    }
}
