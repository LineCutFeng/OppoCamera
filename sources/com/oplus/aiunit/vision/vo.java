package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class vo extends Lambda implements Function0<String> {
    final /* synthetic */ float $end;
    final /* synthetic */ float $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vo(float f, float f2) {
        super(0);
        this.$start = f;
        this.$end = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[clampAngleRange] [" + this.$start + "°, " + this.$end + "°] -> [" + this.$start + "°, " + (this.$end + 360.0f) + "°]";
    }
}
