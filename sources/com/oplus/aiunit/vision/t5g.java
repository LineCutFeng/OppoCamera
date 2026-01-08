package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class t5g extends Lambda implements Function0<String> {
    final /* synthetic */ bim $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t5g(bim bim) {
        super(0);
        this.$it = bim;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[subscribeSelfFlow] updateTitleFlow collect: " + this.$it;
    }
}
