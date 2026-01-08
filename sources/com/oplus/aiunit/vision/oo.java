package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import com.oplus.aiunit.vision.qo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class oo implements Interpolator {
    public /* synthetic */ oo() {
        qo.a aVar = qo.y;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        qo.a aVar = qo.y;
        Intrinsics.checkNotNullParameter(aVar, "$tmp0");
        return aVar.invoke((qo.a) Float.valueOf(f)).floatValue();
    }
}
