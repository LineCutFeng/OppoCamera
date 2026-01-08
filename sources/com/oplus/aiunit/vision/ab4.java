package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageInputArgumentViewModel.kt */
/* loaded from: classes8.dex */
public final class ab4 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isWideColorGamut;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ab4(boolean z) {
        super(0);
        this.$isWideColorGamut = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryCollectWideColorGamut] isWideColorGamut=" + this.$isWideColorGamut;
    }
}
