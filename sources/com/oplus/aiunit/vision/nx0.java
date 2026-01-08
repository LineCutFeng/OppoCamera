package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimationControl.kt */
/* loaded from: classes9.dex */
public final class nx0 extends Lambda implements Function0<String> {
    final /* synthetic */ float $currentHeight;
    final /* synthetic */ float $currentWidth;
    final /* synthetic */ float $previousHeight;
    final /* synthetic */ float $previousWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nx0(float f, float f2, float f3, float f4) {
        super(0);
        this.$previousWidth = f;
        this.$previousHeight = f2;
        this.$currentWidth = f3;
        this.$currentHeight = f4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isRatioChange] size is invalid, from(");
        sb.append(this.$previousWidth);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.$previousHeight);
        sb.append(") -> to(");
        sb.append(this.$currentWidth);
        sb.append(", ");
        return tue.b(sb, this.$currentHeight, ')');
    }
}
