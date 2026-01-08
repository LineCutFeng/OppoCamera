package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class sog extends Lambda implements Function0<String> {
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sog(int i) {
        super(0);
        this.$slot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifySlotInvalidate] notify slot invalidate: " + this.$slot;
    }
}
