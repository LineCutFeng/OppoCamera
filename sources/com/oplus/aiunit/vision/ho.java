package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AbsPenView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ho implements DynamicAnimation.OnAnimationEndListener {
    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = AbsPenView.h;
        Intrinsics.checkNotNullParameter(dynamicAnimation, "<anonymous parameter 0>");
        Log.d("PAINT:AbsPenView", "animation end, cancel: " + z + ", value: " + f);
    }
}
