package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class i8f extends Lambda implements Function0<String> {
    final /* synthetic */ int $newIndex;
    final /* synthetic */ int $oldIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i8f(int i, int i2) {
        super(0);
        this.$oldIndex = i;
        this.$newIndex = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[handleFocusChange]. focusSlot change form ");
        sb.append(this.$oldIndex);
        sb.append(" to ");
        return cic.a(sb, this.$newIndex, ", need notify the event.");
    }
}
