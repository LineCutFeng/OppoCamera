package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class y4f extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y4f(qlc qlc) {
        super(0);
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loopScanNew,  path: " + this.$item.b + ",  this file is abort file!";
    }
}
