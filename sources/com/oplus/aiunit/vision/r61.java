package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ArraysExt.kt */
/* loaded from: classes9.dex */
public final class r61 extends Lambda implements Function0<String> {
    final /* synthetic */ int $restDegree;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r61(int i) {
        super(0);
        this.$restDegree = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("<rotateTable> restDegree="), this.$restDegree, " is not 0, wont rotate.");
    }
}
