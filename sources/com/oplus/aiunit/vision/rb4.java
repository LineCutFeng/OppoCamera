package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageLivePhotoToolViewModel.kt */
/* loaded from: classes8.dex */
public final class rb4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $playbackOrderOrdinal;
    final /* synthetic */ pb4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rb4(int i, pb4 pb4) {
        super(0);
        this.$playbackOrderOrdinal = i;
        this.this$0 = pb4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onPlayModeSelect]: " + this.$playbackOrderOrdinal + ", " + this.this$0.h;
    }
}
