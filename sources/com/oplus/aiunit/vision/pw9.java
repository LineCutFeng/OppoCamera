package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: HealthScanner.kt */
/* loaded from: classes9.dex */
public final class pw9 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $remainSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pw9(Ref.IntRef intRef) {
        super(0);
        this.$remainSize = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loopDealItems],  mediaItemList.size = " + this.$remainSize.element;
    }
}
