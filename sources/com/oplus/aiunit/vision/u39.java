package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPreviewOperator.kt */
/* loaded from: classes10.dex */
public final class u39 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldPlay;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u39(boolean z) {
        super(0);
        this.$shouldPlay = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePlayState target value not changed, play=" + this.$shouldPlay;
    }
}
