package com.oplus.aiunit.vision;

import android.view.animation.AnimationSet;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FadeInTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class mp7 extends p58 {
    public static final int[] h = {R$anim.common_fade_in, R$anim.common_fade_no, 0, 0};

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mp7(BaseFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void b(AnimationSet animationSet, int i) {
        Intrinsics.checkNotNullParameter(animationSet, "animationSet");
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void c() {
    }
}
