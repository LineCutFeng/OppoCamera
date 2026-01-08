package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineFrameLayout.kt */
/* loaded from: classes10.dex */
public final class qbm implements TimeLineHeaderCloudSyncTipsContainer.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineFrameLayout f8905a;

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $expand;
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TimelineFrameLayout timelineFrameLayout, boolean z) {
            super(0);
            this.this$0 = timelineFrameLayout;
            this.$expand = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[canShowHeadCloudSyncView]: isShowHeaderView->" + this.this$0.s + ",forceHideHeaderView = " + this.this$0.r + ", scrollY->" + this.this$0.getTimelineView().getScrollY() + ",expand->" + this.$expand + ", isPressed->" + this.this$0.getFastScroller().isPressed() + '}';
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[canUpdateTimelineHead] isSupportDayOnly = " + this.this$0.getTimelineView().w();
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[canUpdateTimelineHead] isIdle = false";
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[canUpdateTimelineHead]:timelineView.paddingTop->" + this.this$0.getTimelineView().H() + ",position->" + this.this$0.getTimelineView().n.d.i().A;
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $headLimitedHeight;
        final /* synthetic */ int $overY;
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.$overY = i;
            this.$headLimitedHeight = i2;
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAfterHeadUpdated]: overY->" + this.$overY + ",headLimitedHeight->" + this.$headLimitedHeight + ",isShowHeaderView->" + this.this$0.s;
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isShow;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z) {
            super(0);
            this.$isShow = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCloudSyncViewVisible]: isShow->" + this.$isShow;
        }
    }

    public qbm(TimelineFrameLayout timelineFrameLayout) {
        this.f8905a = timelineFrameLayout;
    }

    @Override // com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.d
    public final void a(int i) {
        TimelineFrameLayout timelineFrameLayout = this.f8905a;
        timelineFrameLayout.u = true;
        timelineFrameLayout.getTimelineView().setTouchEventEnabled(false);
        timelineFrameLayout.l = i;
        timelineFrameLayout.E();
    }

    @Override // com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.d
    public final void b() {
        TimelineFrameLayout timelineFrameLayout = this.f8905a;
        timelineFrameLayout.u = false;
        timelineFrameLayout.getTimelineView().setTouchEventEnabled(true);
        int scrollY = timelineFrameLayout.getTimelineView().getScrollY();
        int limitOverScrollHeight = timelineFrameLayout.getLimitOverScrollHeight();
        kg8.c("TimelineFrameLayout", 3, new e(scrollY, limitOverScrollHeight, timelineFrameLayout));
        if (timelineFrameLayout.s()) {
            timelineFrameLayout.s = true;
            if (Math.abs(scrollY) != limitOverScrollHeight) {
                if (timelineFrameLayout.f) {
                    limitOverScrollHeight = -limitOverScrollHeight;
                }
                timelineFrameLayout.getTimelineView().setScrollY(limitOverScrollHeight);
            }
        }
    }

    @Override // com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.d
    public final void c(int i) {
        Lazy<PathInterpolator> lazy = TimelineFrameLayout.z;
        TimelineFrameLayout timelineFrameLayout = this.f8905a;
        timelineFrameLayout.l = i;
        timelineFrameLayout.E();
    }

    @Override // com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.d
    public final boolean d() {
        TimelineFrameLayout timelineFrameLayout = this.f8905a;
        if (!timelineFrameLayout.f || !timelineFrameLayout.getTimelineView().t() || TimelineFrameLayout.l(timelineFrameLayout)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.d
    public final boolean e(int i) {
        boolean z;
        boolean z2 = true;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        TimelineFrameLayout timelineFrameLayout = this.f8905a;
        kg8.c("TimelineFrameLayout", 3, new a(timelineFrameLayout, z));
        if ((!z && !timelineFrameLayout.s) || !h(true) || timelineFrameLayout.r || timelineFrameLayout.getTimelineView().x() || TimelineFrameLayout.j(timelineFrameLayout)) {
            z2 = false;
        }
        timelineFrameLayout.r = false;
        return z2;
    }

    @Override // com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.d
    public final void f(boolean z) {
        int i;
        kg8.c("TimelineFrameLayout", 3, new f(z));
        boolean h = h(z);
        TimelineFrameLayout timelineFrameLayout = this.f8905a;
        if (!h || !timelineFrameLayout.f15592a) {
            timelineFrameLayout.s = false;
            timelineFrameLayout.n(-timelineFrameLayout.getTimelineView().getScrollY(), timelineFrameLayout.getTimelineView().getScrollY(), true);
        } else if (z) {
            timelineFrameLayout.y();
        } else {
            timelineFrameLayout.l = 0;
            timelineFrameLayout.E();
            if (timelineFrameLayout.f) {
                i = -timelineFrameLayout.getLimitOverScrollHeight();
            } else {
                i = timelineFrameLayout.getLimitOverScrollHeight();
            }
            TimelineFrameLayout.q(timelineFrameLayout, false, Integer.valueOf(i), 1);
            timelineFrameLayout.getHeaderView().d(timelineFrameLayout.f, true);
        }
        if (!z && !timelineFrameLayout.getHeaderView().getShowSyncState()) {
            timelineFrameLayout.setHeadViewHeight(0);
        }
    }

    @Override // com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.d
    public final void g(int i) {
        if (i != 0) {
            TimelineFrameLayout timelineFrameLayout = this.f8905a;
            if (!timelineFrameLayout.f) {
                i = -i;
            }
            timelineFrameLayout.getTimelineView().A(i, false);
        }
    }

    public final boolean h(boolean z) {
        Lazy<PathInterpolator> lazy = TimelineFrameLayout.z;
        TimelineFrameLayout timelineFrameLayout = this.f8905a;
        if (!timelineFrameLayout.A()) {
            kg8.c("TimelineFrameLayout", 3, new b(timelineFrameLayout));
            return false;
        } else if (!TimelineFrameLayout.l(timelineFrameLayout)) {
            kg8.c("TimelineFrameLayout", 3, c.INSTANCE);
            return false;
        } else if (!z || TimelineFrameLayout.i(timelineFrameLayout)) {
            return true;
        } else {
            kg8.c("TimelineFrameLayout", 3, new d(timelineFrameLayout));
            return false;
        }
    }
}
