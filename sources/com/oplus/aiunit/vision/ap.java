package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class ap extends Lambda implements Function0<String> {
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ap(int i, int i2) {
        super(0);
        this.$width = i;
        this.$height = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setContentSize] size: (");
        sb.append(this.$width);
        sb.append(", ");
        return cic.a(sb, this.$height, "), reject this change for same dimens");
    }
}
