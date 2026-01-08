package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.widget.FrameLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotCoverAnimManager.kt */
/* loaded from: classes8.dex */
public final class co2 extends Lambda implements Function0<String> {
    final /* synthetic */ FrameLayout.LayoutParams $targetLayout;
    final /* synthetic */ Rect $targetPresentationRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public co2(Rect rect, FrameLayout.LayoutParams layoutParams) {
        super(0);
        this.$targetPresentationRect = rect;
        this.$targetLayout = layoutParams;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startPresent] coverMaskImageView layout: leftMargin=" + this.$targetPresentationRect.left + ", topMargin=" + this.$targetPresentationRect.top + ", width=" + this.$targetLayout.width + ", height=" + this.$targetLayout.height;
    }
}
