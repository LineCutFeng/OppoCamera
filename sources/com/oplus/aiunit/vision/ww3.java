package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class ww3 extends Lambda implements Function0<String> {
    final /* synthetic */ szk $solution;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ww3(szk szk) {
        super(0);
        this.$solution = szk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        szk szk = this.$solution;
        return "[switchSolution] solution: " + szk;
    }
}
