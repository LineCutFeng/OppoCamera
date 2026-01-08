package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterSelector.kt */
/* loaded from: classes10.dex */
public final class m08 extends Lambda implements Function0<String> {
    final /* synthetic */ int $newPosition;
    final /* synthetic */ int $oldPosition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m08(int i, int i2) {
        super(0);
        this.$oldPosition = i;
        this.$newPosition = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCenterViewChanged. " + this.$oldPosition + " -> " + this.$newPosition;
    }
}
