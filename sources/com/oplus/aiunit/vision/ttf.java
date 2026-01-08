package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class ttf extends Lambda implements Function0<String> {
    final /* synthetic */ rtf $direction;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ttf(rtf rtf) {
        super(0);
        this.$direction = rtf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addFunctionalContent] can't find functionalManager for " + this.$direction;
    }
}
