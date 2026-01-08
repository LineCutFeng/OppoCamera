package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FragmentTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class q58 extends Lambda implements Function0<String> {
    final /* synthetic */ int $animResId;
    final /* synthetic */ boolean $isEnter;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q58(boolean z, int i) {
        super(0);
        this.$isEnter = z;
        this.$animResId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCreateAnimation. loadAnimation failed, isEnter=" + this.$isEnter + ", nextAnim=" + this.$animResId;
    }
}
