package com.coui.appcompat.chip;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.chip.COUIChipDrawable;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIChipDrawable.CloseIconAnimation f1306a;

    public /* synthetic */ b(COUIChipDrawable.CloseIconAnimation closeIconAnimation) {
        this.f1306a = closeIconAnimation;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        COUIChipDrawable.CloseIconAnimation.a(this.f1306a, cOUIDynamicAnimation, z, f, f2);
    }
}
