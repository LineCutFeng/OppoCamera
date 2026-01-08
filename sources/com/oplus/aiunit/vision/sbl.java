package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerVM.kt */
/* loaded from: classes10.dex */
public final class sbl extends Lambda implements Function0<String> {
    final /* synthetic */ int $currentPosition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sbl(int i) {
        super(0);
        this.$currentPosition = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyCurrentPagerPos] The notify page is not the current page,currentPosition:" + this.$currentPosition;
    }
}
