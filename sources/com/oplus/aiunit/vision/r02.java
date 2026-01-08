package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class r02 extends Lambda implements Function0<String> {
    final /* synthetic */ int $code;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r02(int i) {
        super(0);
        this.$code = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "handleBeautyRenderResult, code: " + this.$code;
    }
}
