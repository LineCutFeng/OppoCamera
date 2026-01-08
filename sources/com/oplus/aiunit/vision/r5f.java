package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class r5f extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.LongRef $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r5f(Ref.LongRef longRef) {
        super(0);
        this.$time = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateDefaultCover, update default cover cost:");
        long j = this.$time.element;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
