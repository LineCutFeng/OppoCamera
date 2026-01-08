package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class pvf extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ int $targetLongSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pvf(qlc qlc, int i) {
        super(0);
        this.$mediaItem = qlc;
        this.$targetLongSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectForQuickInfo] mediaId: " + this.$mediaItem.F() + ", targetLongSize: " + this.$targetLongSize;
    }
}
