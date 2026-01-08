package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisViewModel.kt */
/* loaded from: classes10.dex */
public final class e69 extends Lambda implements Function0<String> {
    final /* synthetic */ int $maxValue;
    final /* synthetic */ int $resourceSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e69(int i, int i2) {
        super(0);
        this.$resourceSize = i;
        this.$maxValue = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePreviewResDataForOlive] resourceSize is invalid: " + this.$resourceSize + ", maxValue: " + this.$maxValue;
    }
}
