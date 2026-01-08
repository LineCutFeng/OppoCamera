package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ae4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewModel.kt */
/* loaded from: classes8.dex */
public final class ma4 extends Lambda implements Function0<String> {
    final /* synthetic */ ae4.a $popoutingState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ma4(ae4.a aVar) {
        super(0);
        this.$popoutingState = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[supportFloatActionBar] not support for popoutingState: " + this.$popoutingState + '}';
    }
}
