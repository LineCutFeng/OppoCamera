package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class mn1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ln1 f7238a;
    public final /* synthetic */ TimelineView b;

    public /* synthetic */ mn1(ln1 ln1, TimelineView timelineView) {
        this.f7238a = ln1;
        this.b = timelineView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ln1 ln1 = this.f7238a;
        Intrinsics.checkNotNullParameter(ln1, "this$0");
        TimelineView timelineView = this.b;
        Intrinsics.checkNotNullParameter(timelineView, "$timelineView");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        float h = ln1.h();
        for (Map.Entry<Integer, wii> entry : ln1.f.entrySet()) {
            entry.getValue().c(h);
        }
        timelineView.invalidate();
    }
}
