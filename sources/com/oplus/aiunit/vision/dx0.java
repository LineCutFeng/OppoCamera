package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.gallery.basebiz.widget.AnimatedReplacementView;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class dx0 implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnimatedReplacementView f3452a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ dx0(AnimatedReplacementView animatedReplacementView, View view, Function0 function0) {
        this.f3452a = animatedReplacementView;
        this.b = view;
        this.c = function0;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        AnimatedReplacementView.c(this.f3452a, this.b, this.c);
    }
}
