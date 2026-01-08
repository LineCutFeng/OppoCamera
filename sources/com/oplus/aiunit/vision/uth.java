package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class uth implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vth f10975a;

    public /* synthetic */ uth(vth vth) {
        this.f10975a = vth;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        vth vth = this.f10975a;
        Intrinsics.checkNotNullParameter(vth, "this$0");
        if (f > 0.8f) {
            return 1.0f;
        }
        return vth.c.getInterpolation(f);
    }
}
