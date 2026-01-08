package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class p47 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $length;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p47(Ref.IntRef intRef) {
        super(0);
        this.$length = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getLayerValidLength] length:" + this.$length.element;
    }
}
