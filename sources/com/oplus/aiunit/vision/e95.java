package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DecorationFadeAnimation.kt */
/* loaded from: classes10.dex */
public final class e95 {

    /* renamed from: a  reason: collision with root package name */
    public final View f3588a;
    public ValueAnimator d;
    public ValueAnimator e;
    public final HashMap<Integer, Pair<Integer, ValueAnimator>> b = new HashMap<>();
    public final HashMap<Integer, Pair<Integer, ValueAnimator>> c = new HashMap<>();
    public final AnimatorSet f = new AnimatorSet();
    public final PathInterpolator g = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    public e95(TimelineView timelineView) {
        Intrinsics.checkNotNullParameter(timelineView, "targetView");
        this.f3588a = timelineView;
    }

    public final void a(float f, int i, int i2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f);
        this.b.put(Integer.valueOf(i), new Pair<>(Integer.valueOf(i2), ofFloat));
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(this.g);
        ofFloat.addUpdateListener(new nu5(this, 2));
        this.d = ofFloat;
    }

    public final void b(float f, int i, int i2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        this.c.put(Integer.valueOf(i), new Pair<>(Integer.valueOf(i2), ofFloat));
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(this.g);
        ofFloat.addUpdateListener(new ou5(this, 1));
        this.e = ofFloat;
    }
}
