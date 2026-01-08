package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class x94 implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollageFloatActionBarViewBinder.b f12016a;

    public /* synthetic */ x94(CollageFloatActionBarViewBinder.b bVar) {
        this.f12016a = bVar;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        CollageFloatActionBarViewBinder.b bVar = this.f12016a;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        bVar.a();
    }
}
