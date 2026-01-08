package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class c6 extends Lambda implements Function0<String> {
    final /* synthetic */ wn7 $faceFrame;
    final /* synthetic */ RectF $faceRectOnScreen;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c6(wn7 wn7, RectF rectF) {
        super(0);
        this.$faceFrame = wn7;
        this.$faceRectOnScreen = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "zoomInIfNecessary: faceRectOnPhoto = " + this.$faceFrame.c + " , faceRectOnScreen = " + this.$faceRectOnScreen;
    }
}
