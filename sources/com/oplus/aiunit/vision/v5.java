package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class v5 extends Lambda implements Function0<String> {
    final /* synthetic */ int $selectedIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v5(int i) {
        super(0);
        this.$selectedIndex = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("updateFaceFrames  selectedIndex:"), this.$selectedIndex, ' ');
    }
}
