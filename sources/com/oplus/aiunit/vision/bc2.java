package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.aiunit.vision.ic2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bc2 implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2301a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bc2(Object obj, int i) {
        this.f2301a = i;
        this.b = obj;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.f2301a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ic2 ic2 = (ic2) obj;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                ic2.d(ic2.m, false);
                ic2.a aVar = ic2.p;
                if (aVar != null) {
                    aVar.b();
                    return;
                }
                return;
            default:
                gq0 gq0 = (gq0) obj;
                int i2 = gq0.b;
                Intrinsics.checkNotNullParameter(gq0, "this$0");
                gq0.f4697a = null;
                return;
        }
    }
}
