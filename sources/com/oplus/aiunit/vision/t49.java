package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GifSynthesisSpecificationChecker.kt */
/* loaded from: classes8.dex */
public final class t49 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $isSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t49(Ref.BooleanRef booleanRef) {
        super(0);
        this.$isSuccess = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkOliveVideo: isSuccess =" + this.$isSuccess.element;
    }
}
