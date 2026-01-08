package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class k4f extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k4f(qlc qlc) {
        super(0);
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPetCluster,  detect result is null, media type:" + this.$item.G() + ", uri:" + this.$item.e() + ", data:" + hma.l(this.$item.w());
    }
}
