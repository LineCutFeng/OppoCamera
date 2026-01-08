package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class o1m implements COUIDynamicAnimation.OnAnimationUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7871a;
    public final /* synthetic */ float b;
    public final /* synthetic */ r1m c;
    public final /* synthetic */ int d;

    public /* synthetic */ o1m(int i, float f, r1m r1m, int i2) {
        this.f7871a = i;
        this.b = f;
        this.c = r1m;
        this.d = i2;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        r1m r1m = this.c;
        Intrinsics.checkNotNullParameter(r1m, "this$0");
        float f3 = (float) this.f7871a;
        r1m.c.c.l(r1m.o, new d2m(this.d, kw5.a(this.b, f3, f, f3)));
    }
}
