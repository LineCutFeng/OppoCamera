package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class skn extends Lambda implements Function0<String> {
    final /* synthetic */ double $bottom;
    final /* synthetic */ double $left;
    final /* synthetic */ double $right;
    final /* synthetic */ double $top;
    final /* synthetic */ double $tranX;
    final /* synthetic */ double $tranY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public skn(double d, double d2, double d3, double d4, double d5, double d6) {
        super(0);
        this.$left = d;
        this.$top = d2;
        this.$right = d3;
        this.$bottom = d4;
        this.$tranX = d5;
        this.$tranY = d6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cropVideoClip] crop=(" + this.$left + FileHighlighter.PARAMS_DIVIDER + this.$top + FileHighlighter.PARAMS_DIVIDER + this.$right + FileHighlighter.PARAMS_DIVIDER + this.$bottom + "), tranX=" + this.$tranX + ", tranY=" + this.$tranY;
    }
}
