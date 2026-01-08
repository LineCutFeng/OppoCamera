package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerContract.kt */
/* loaded from: classes9.dex */
public final class fng extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fng(int i) {
        super(0);
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[focusHint] focus hint position " + this.$position;
    }
}
