package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class ro8 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ro8(Ref.IntRef intRef) {
        super(0);
        this.$result = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "freeFaceFromGroup, result: " + this.$result.element;
    }
}
