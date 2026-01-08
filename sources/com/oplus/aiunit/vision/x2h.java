package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoViewModel.kt */
/* loaded from: classes7.dex */
public final class x2h extends Lambda implements Function0<String> {
    final /* synthetic */ int $correctedAngleInDegree;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x2h(int i, qlc qlc, int i2) {
        super(0);
        this.$slot = i;
        this.$mediaItem = qlc;
        this.$correctedAngleInDegree = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifySlotRotated] slot : " + this.$slot + " , mediaItem : " + this.$mediaItem + " , correctedAngleInDegree : " + this.$correctedAngleInDegree;
    }
}
