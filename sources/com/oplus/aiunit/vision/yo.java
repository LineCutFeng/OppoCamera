package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class yo extends Lambda implements Function0<String> {
    final /* synthetic */ int $bottom;
    final /* synthetic */ int $left;
    final /* synthetic */ int $right;
    final /* synthetic */ int $top;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yo(int i, int i2, int i3, int i4) {
        super(0);
        this.$left = i;
        this.$top = i2;
        this.$right = i3;
        this.$bottom = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setConstraintArea] constraint: (");
        sb.append(this.$left);
        sb.append(", ");
        sb.append(this.$top);
        sb.append(" - ");
        sb.append(this.$right);
        sb.append(", ");
        return cic.a(sb, this.$bottom, "), reject this change for same dimens");
    }
}
