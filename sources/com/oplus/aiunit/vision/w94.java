package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class w94 implements COUIDynamicAnimation.OnAnimationUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollageFloatActionBarViewBinder.b f11610a;

    public /* synthetic */ w94(CollageFloatActionBarViewBinder.b bVar) {
        this.f11610a = bVar;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        CollageFloatActionBarViewBinder.b bVar = this.f11610a;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        bVar.f13849a.invoke(Float.valueOf(f));
    }
}
