package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import com.oplus.gallery.business_lib.timeline.presentation.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class by0 implements Interpolator {
    public /* synthetic */ by0() {
        a.C0677a aVar = a.h;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        a.C0677a aVar = a.h;
        Intrinsics.checkNotNullParameter(aVar, "$tmp0");
        return aVar.invoke((a.C0677a) Float.valueOf(f)).floatValue();
    }
}
