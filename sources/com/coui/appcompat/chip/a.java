package com.coui.appcompat.chip;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.chip.COUIChip;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIChip.ChipGroupAnimatorImpl f1305a;

    public /* synthetic */ a(COUIChip.ChipGroupAnimatorImpl chipGroupAnimatorImpl) {
        this.f1305a = chipGroupAnimatorImpl;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.f1305a.lambda$initAnimation$0(cOUIDynamicAnimation, z, f, f2);
    }
}
