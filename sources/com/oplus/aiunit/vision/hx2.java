package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.oplus.gallery.searchpage.SearchResultFragment;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class hx2 implements Interpolator, SearchResultFragment.d, bkl {
    public static float a(float f, float f2, float f3, float f4) {
        return (f * f2 * f3) + f4;
    }

    public static void b(String str, int i, String str2) {
        kg8.d(str2, str + i);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public Object get() {
        return "调用AppStart";
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f) {
        return Transition.lambda$getInterpolator$2(f);
    }
}
