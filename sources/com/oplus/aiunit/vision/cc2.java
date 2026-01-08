package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cc2 implements COUIDynamicAnimation.OnAnimationUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2719a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cc2(Object obj, int i) {
        this.f2719a = i;
        this.b = obj;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.f2719a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ic2 ic2 = (ic2) obj;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                ic2.c(ic2.m, f);
                return;
            default:
                gq0 gq0 = (gq0) obj;
                int i2 = gq0.b;
                Intrinsics.checkNotNullParameter(gq0, "this$0");
                gq0.setAlpha((int) f);
                return;
        }
    }
}
