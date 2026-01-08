package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFilterEditorImpl.kt */
/* loaded from: classes10.dex */
public final class cfn extends Lambda implements Function0<String> {
    final /* synthetic */ efn $effect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cfn(efn efn) {
        super(0);
        this.$effect = efn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setFilter, effect=" + this.$effect;
    }
}
