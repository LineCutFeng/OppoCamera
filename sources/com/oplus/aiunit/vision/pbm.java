package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineFrameLayout.kt */
/* loaded from: classes10.dex */
public final class pbm implements TimelineView.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineFrameLayout f8422a;

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $overScrolling;
        final /* synthetic */ int $overY;
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, boolean z, TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.$overY = i;
            this.$overScrolling = z;
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onTouchEvent]:ACTION_UP overY->" + this.$overY + ", overScrolling->" + this.$overScrolling + ", isShowHeaderView->" + this.this$0.s;
        }
    }

    public pbm(TimelineFrameLayout timelineFrameLayout) {
        this.f8422a = timelineFrameLayout;
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.g
    public final boolean a(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        Lazy<PathInterpolator> lazy = TimelineFrameLayout.z;
        TimelineFrameLayout timelineFrameLayout = this.f8422a;
        if (!timelineFrameLayout.A()) {
            timelineFrameLayout.v = true;
            return false;
        }
        if (motionEvent.getAction() == 0) {
            timelineFrameLayout.p = 0;
            timelineFrameLayout.q = false;
            if (timelineFrameLayout.getTimelineView().h.f13668a && timelineFrameLayout.getTimelineView().u()) {
                timelineFrameLayout.t = true;
            }
            if (timelineFrameLayout.getTimelineView().r) {
                timelineFrameLayout.v = false;
            }
        } else if (motionEvent.getAction() == 1) {
            timelineFrameLayout.v = true;
            int scrollY = timelineFrameLayout.getTimelineView().getScrollY();
            boolean u = timelineFrameLayout.getTimelineView().u();
            kg8.c("TimelineFrameLayout", 3, new a(scrollY, u, timelineFrameLayout));
            boolean z2 = timelineFrameLayout.f;
            if ((!z2 || scrollY < 0) && (z2 || scrollY > 0)) {
                z = false;
            } else {
                z = true;
            }
            if (u && TimelineFrameLayout.k(timelineFrameLayout, scrollY)) {
                timelineFrameLayout.z(scrollY);
                return true;
            } else if (u || z) {
                timelineFrameLayout.s = false;
            }
        } else if (motionEvent.getAction() == 3) {
            timelineFrameLayout.v = true;
        }
        return false;
    }
}
