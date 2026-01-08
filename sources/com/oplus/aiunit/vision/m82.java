package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurVM.kt */
/* loaded from: classes10.dex */
public final class m82 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m82(int i) {
        super(0);
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyChangeSelectedIndex] index: " + this.$index;
    }
}
