package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import kotlin.Lazy;

/* compiled from: TimelineFrameLayout.kt */
/* loaded from: classes10.dex */
public final class obm implements TimelineView.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineFrameLayout f7974a;

    public obm(TimelineFrameLayout timelineFrameLayout) {
        this.f7974a = timelineFrameLayout;
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.i
    public final boolean a(int i, boolean z) {
        Lazy<PathInterpolator> lazy = TimelineFrameLayout.z;
        TimelineFrameLayout timelineFrameLayout = this.f7974a;
        if (!timelineFrameLayout.A()) {
            return z;
        }
        if (!timelineFrameLayout.s || i == 0) {
            return z;
        }
        if (Math.abs(i) != timelineFrameLayout.getLimitOverScrollHeight()) {
            return true;
        }
        return false;
    }
}
