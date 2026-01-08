package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AdjustRecord.kt */
/* loaded from: classes11.dex */
public final class ev extends Lambda implements Function0<String> {
    final /* synthetic */ av $currentAttr;
    final /* synthetic */ float $currentValue;
    final /* synthetic */ int $maxVale;
    final /* synthetic */ int $minValue;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ev(av avVar, float f, int i, int i2) {
        super(0);
        this.$currentAttr = avVar;
        this.$currentValue = f;
        this.$minValue = i;
        this.$maxVale = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getValuePercent: " + this.$currentAttr + FileHighlighter.PARAMS_DIVIDER + this.$currentValue + FileHighlighter.PARAMS_DIVIDER + this.$minValue + FileHighlighter.PARAMS_DIVIDER + this.$maxVale;
    }
}
