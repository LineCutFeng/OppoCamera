package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class h37 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h37(Ref.IntRef intRef) {
        super(0);
        this.$index = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "currentPasserbyOriginBitmap index:" + this.$index.element;
    }
}
