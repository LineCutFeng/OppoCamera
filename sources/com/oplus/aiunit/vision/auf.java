package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class auf extends Lambda implements Function0<String> {
    final /* synthetic */ ntf $content;
    final /* synthetic */ rtf $direction;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public auf(rtf rtf, ntf ntf) {
        super(0);
        this.$direction = rtf;
        this.$content = ntf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeFunctionalContent] can't find functionalManager for " + this.$direction + ", area=" + this.$content;
    }
}
