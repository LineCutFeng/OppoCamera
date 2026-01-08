package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class a6 extends Lambda implements Function0<String> {
    final /* synthetic */ um7 $area;
    final /* synthetic */ RectF $fullVisibleRect;
    final /* synthetic */ RectF $previewArea;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a6(um7 um7, RectF rectF, RectF rectF2) {
        super(0);
        this.$area = um7;
        this.$fullVisibleRect = rectF;
        this.$previewArea = rectF2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "zoomIn: area = " + this.$area + " , fullVisibleRect = " + this.$fullVisibleRect + " , previewArea = " + this.$previewArea;
    }
}
