package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageSpecChecker.kt */
/* loaded from: classes11.dex */
public final class xxa extends Lambda implements Function0<String> {
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xxa(int i, int i2) {
        super(0);
        this.$width = i;
        this.$height = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[checkDimensions] dimension out of range: ");
        sb.append(this.$width);
        sb.append('x');
        return cic.a(sb, this.$height, ", range: 100-16000");
    }
}
