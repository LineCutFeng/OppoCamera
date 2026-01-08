package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SectionSelector.kt */
/* loaded from: classes9.dex */
public final class vnj extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldEnableConciseAppbar;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vnj(boolean z) {
        super(0);
        this.$shouldEnableConciseAppbar = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createConciseSectionsForMultiDisplay] shouldEnableConciseAppbar=" + this.$shouldEnableConciseAppbar;
    }
}
