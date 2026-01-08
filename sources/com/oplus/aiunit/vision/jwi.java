package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResolutionUtil.kt */
/* loaded from: classes11.dex */
public final class jwi extends Lambda implements Function0<String> {
    final /* synthetic */ fin $specification;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jwi(fin fin) {
        super(0);
        this.$specification = fin;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[processSpecification] max specification: " + this.$specification;
    }
}
