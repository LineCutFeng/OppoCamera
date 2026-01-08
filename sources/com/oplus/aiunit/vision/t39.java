package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPreviewOperator.kt */
/* loaded from: classes10.dex */
public final class t39 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldPlay;
    final /* synthetic */ l39<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t39(boolean z, l39<Object> l39) {
        super(0);
        this.$shouldPlay = z;
        this.this$0 = l39;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePlayState play=" + this.$shouldPlay + " this.play=" + this.this$0.k;
    }
}
