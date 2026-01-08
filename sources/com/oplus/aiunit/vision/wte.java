package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PasserbyInfo.kt */
/* loaded from: classes10.dex */
public final class wte extends Lambda implements Function0<String> {
    final /* synthetic */ int $centerX;
    final /* synthetic */ int $centerY;
    final /* synthetic */ vkb $maxAreaLayer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wte(vkb vkb, int i, int i2) {
        super(0);
        this.$maxAreaLayer = vkb;
        this.$centerX = i;
        this.$centerY = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getMaxPasserbyCenterPosition] tipsLayer:" + this.$maxAreaLayer + ", centerX:" + this.$centerX + ", centerY:" + this.$centerY;
    }
}
