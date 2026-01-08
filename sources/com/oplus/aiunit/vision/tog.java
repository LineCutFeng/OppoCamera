package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class tog extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldInterruptSwipe;
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tog(int i, boolean z) {
        super(0);
        this.$slot = i;
        this.$shouldInterruptSwipe = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSwipingPagerInterrupting] slot=" + this.$slot + ", shouldInterruptSwipe=" + this.$shouldInterruptSwipe;
    }
}
