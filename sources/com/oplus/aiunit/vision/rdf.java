package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseMaskTipsSection.kt */
/* loaded from: classes8.dex */
public final class rdf extends Lambda implements Function0<String> {
    final /* synthetic */ String $reason;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rdf(String str) {
        super(0);
        this.$reason = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyMaskTips] reason=" + this.$reason;
    }
}
