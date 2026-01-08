package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisViewModel.kt */
/* loaded from: classes10.dex */
public final class c69 extends Lambda implements Function0<String> {
    final /* synthetic */ int $resourceSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c69(int i) {
        super(0);
        this.$resourceSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateResData] resourceSize is invalid: " + this.$resourceSize;
    }
}
