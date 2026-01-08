package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class mz8 extends Lambda implements Function0<String> {
    final /* synthetic */ float $deltaDegree;
    final /* synthetic */ float $pivotX;
    final /* synthetic */ float $pivotY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mz8(float f, float f2, float f3) {
        super(0);
        this.$deltaDegree = f;
        this.$pivotX = f2;
        this.$pivotY = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[rotate] degree ");
        sb.append(this.$deltaDegree);
        sb.append("° around pivot(");
        sb.append(this.$pivotX);
        sb.append(", ");
        return tue.b(sb, this.$pivotY, ')');
    }
}
