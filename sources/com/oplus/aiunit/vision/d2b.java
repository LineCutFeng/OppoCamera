package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.aiunit.eraser.client.InpaintClient;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class d2b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InpaintClient.InternalPaintCallback f3094a;

    public /* synthetic */ d2b(InpaintClient.InternalPaintCallback internalPaintCallback) {
        this.f3094a = internalPaintCallback;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        InpaintClient.InternalPaintCallback.a(this.f3094a, valueAnimator);
    }
}
