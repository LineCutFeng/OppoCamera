package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Math2DUtil.kt */
/* loaded from: classes9.dex */
public final class qgc extends Lambda implements Function0<String> {
    final /* synthetic */ float[] $polygon;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qgc(float[] fArr) {
        super(0);
        this.$polygon = fArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isLineCrossRegion: polygon is invalid, because polygon's size is " + this.$polygon.length;
    }
}
