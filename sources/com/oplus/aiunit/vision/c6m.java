package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBar.kt */
/* loaded from: classes8.dex */
public final class c6m extends Lambda implements Function0<COUISpringAnimation> {
    final /* synthetic */ ThumbnailSeekBar this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c6m(ThumbnailSeekBar thumbnailSeekBar) {
        super(0);
        this.this$0 = thumbnailSeekBar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final COUISpringAnimation invoke() {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.this$0.v);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f);
        cOUISpringForce.setResponse(0.3f);
        cOUISpringForce.setFinalPosition(0.0f);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        cOUISpringAnimation.setStartValue(1.0f);
        return cOUISpringAnimation;
    }
}
