package com.oplus.gallery.timelinepage.header;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import com.oplus.aiunit.vision.a21;
import com.oplus.aiunit.vision.dn5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p9m;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.timeline.view.TimelineCountTextView;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimelineHeaderLayout.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006J\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\u000fH\u0002R\"\u0010\u0018\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u001b\u0010\u001f\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u001b\u0010\"\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u0015R\u0011\u0010%\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b#\u0010$R$\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068F@FX\u000e¢\u0006\f\u001a\u0004\b'\u0010$\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/gallery/timelinepage/header/TimelineHeaderLayout;", "Landroid/widget/LinearLayout;", "Lcom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer$d;", "listener", "", "setHeadCloudSyncChangeListener", "", "isOnTop", "setCloudShowOnTop", "visible", "setCountViewVisible", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineCountTextView;", "getTimelineCountView", "interactionDisabled", "setInteractionDisabled", "", "getCurrentCloudSyncViewHeight", "getCloudViewTopMargin", "c", "I", "getCountViewHeight", "()I", "setCountViewHeight", "(I)V", "countViewHeight", "d", "getCloudViewMarginTop", "cloudViewMarginTop", "e", "Lkotlin/Lazy;", "getHeaderViewMarginTop", "headerViewMarginTop", "f", "getHeaderViewMarginBottom", "headerViewMarginBottom", "getShowSyncState", "()Z", "showSyncState", "value", "isSkipMeasureAndLayout", "setSkipMeasureAndLayout", "(Z)V", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineHeaderLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineHeaderLayout.kt\ncom/oplus/gallery/timelinepage/header/TimelineHeaderLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,372:1\n350#2:373\n350#2:374\n262#2,2:375\n*S KotlinDebug\n*F\n+ 1 TimelineHeaderLayout.kt\ncom/oplus/gallery/timelinepage/header/TimelineHeaderLayout\n*L\n127#1:373\n137#1:374\n277#1:375,2\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineHeaderLayout extends LinearLayout {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public TimeLineHeaderCloudSyncTipsContainer f15597a;
    public final TimelineCountTextView b;
    public int c;
    public final int d;
    public final Lazy e;
    public final Lazy f;

    /* compiled from: TimelineHeaderLayout.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) this.$context.getResources().getDimension(R$dimen.base_timeline_header_view_margin_bottom));
        }
    }

    /* compiled from: TimelineHeaderLayout.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) this.$context.getResources().getDimension(R$dimen.base_timeline_header_view_margin_top));
        }
    }

    /* compiled from: TimelineHeaderLayout.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ TimelineHeaderLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TimelineHeaderLayout timelineHeaderLayout) {
            super(0);
            this.this$0 = timelineHeaderLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addCloudSyncHeaderView]: start childCount->" + this.this$0.getChildCount();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineHeaderLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getCloudViewTopMargin() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = timeLineHeaderCloudSyncTipsContainer.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    private final int getHeaderViewMarginBottom() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final int getHeaderViewMarginTop() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (z) {
            i3 = i2 + i;
        } else {
            i3 = i2 - i;
        }
        int dimension = (int) getContext().getResources().getDimension(R$dimen.base_timeline_header_view_margin_top);
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            i4 = timeLineHeaderCloudSyncTipsContainer.getNewSyncViewHeight();
        } else {
            i4 = 0;
        }
        d(false, false);
        int cloudViewTopMargin = getCloudViewTopMargin();
        if (getShowSyncState()) {
            i5 = this.c + dimension;
        } else {
            i5 = this.c;
        }
        if (getShowSyncState()) {
            i6 = i5 + cloudViewTopMargin;
        } else {
            i6 = i5 + dimension;
        }
        TimelineCountTextView timelineCountTextView = this.b;
        if (i3 < i5) {
            if (timelineCountTextView != null) {
                timelineCountTextView.setAlpha(0.0f);
            }
            if (timelineCountTextView != null) {
                timelineCountTextView.setVisibility(4);
            }
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer2 = this.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer2 != null) {
                timeLineHeaderCloudSyncTipsContainer2.setVisibility(4);
            }
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer3 = this.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer3 != null) {
                timeLineHeaderCloudSyncTipsContainer3.s(i4);
            }
        } else if (i3 <= i6) {
            if (timelineCountTextView != null) {
                timelineCountTextView.setAlpha(((float) (Math.abs(i3) - i5)) / ((float) (i6 - i5)));
            }
            if (timelineCountTextView != null) {
                timelineCountTextView.setVisibility(0);
            }
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer4 = this.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer4 != null) {
                timeLineHeaderCloudSyncTipsContainer4.setVisibility(4);
            }
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer5 = this.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer5 != null) {
                timeLineHeaderCloudSyncTipsContainer5.s(i4);
            }
        } else {
            if (timelineCountTextView != null) {
                timelineCountTextView.setAlpha(1.0f);
            }
            if (timelineCountTextView != null) {
                timelineCountTextView.setVisibility(0);
            }
            if (getShowSyncState()) {
                if (i3 <= dimension + this.c + cloudViewTopMargin + i4) {
                    TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer6 = this.f15597a;
                    if (timeLineHeaderCloudSyncTipsContainer6 != null) {
                        timeLineHeaderCloudSyncTipsContainer6.setVisibility(0);
                        if (z) {
                            timeLineHeaderCloudSyncTipsContainer6.n(i);
                        } else {
                            timeLineHeaderCloudSyncTipsContainer6.s(i);
                        }
                    }
                } else {
                    TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer7 = this.f15597a;
                    if (timeLineHeaderCloudSyncTipsContainer7 != null) {
                        timeLineHeaderCloudSyncTipsContainer7.setVisibility(0);
                        timeLineHeaderCloudSyncTipsContainer7.n(i);
                    }
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        int i3;
        int i4;
        if (z) {
            i3 = i2 + i;
        } else {
            i3 = i2 - i;
        }
        int i5 = this.c;
        int i6 = this.d;
        int headerViewMarginBottom = i5 + i6 + getHeaderViewMarginBottom();
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            i4 = timeLineHeaderCloudSyncTipsContainer.getNewSyncViewHeight();
        } else {
            i4 = 0;
        }
        int i7 = this.c;
        TimelineCountTextView timelineCountTextView = this.b;
        if (i3 < i7) {
            if (timelineCountTextView != null) {
                timelineCountTextView.setAlpha(0.0f);
            }
            if (timelineCountTextView != null) {
                timelineCountTextView.setVisibility(4);
            }
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer2 = this.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer2 != null) {
                timeLineHeaderCloudSyncTipsContainer2.setVisibility(4);
            }
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer3 = this.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer3 != null) {
                timeLineHeaderCloudSyncTipsContainer3.s(i4);
            }
        } else if (i3 <= headerViewMarginBottom) {
            if (timelineCountTextView != null) {
                timelineCountTextView.setAlpha(((float) (Math.abs(i3) - this.c)) / ((float) i6));
            }
            if (timelineCountTextView != null) {
                timelineCountTextView.setVisibility(0);
            }
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer4 = this.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer4 != null) {
                timeLineHeaderCloudSyncTipsContainer4.setVisibility(4);
            }
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer5 = this.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer5 != null) {
                timeLineHeaderCloudSyncTipsContainer5.s(i4);
            }
        } else {
            if (timelineCountTextView != null) {
                timelineCountTextView.setAlpha(1.0f);
            }
            if (timelineCountTextView != null) {
                timelineCountTextView.setVisibility(0);
            }
            if (getShowSyncState()) {
                if (i3 <= headerViewMarginBottom + i4 + getHeaderViewMarginBottom()) {
                    TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer6 = this.f15597a;
                    if (timeLineHeaderCloudSyncTipsContainer6 != null) {
                        timeLineHeaderCloudSyncTipsContainer6.setVisibility(0);
                        if (z) {
                            timeLineHeaderCloudSyncTipsContainer6.n(i);
                        } else {
                            timeLineHeaderCloudSyncTipsContainer6.s(i);
                        }
                    }
                } else {
                    TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer7 = this.f15597a;
                    if (timeLineHeaderCloudSyncTipsContainer7 != null) {
                        timeLineHeaderCloudSyncTipsContainer7.setVisibility(0);
                        timeLineHeaderCloudSyncTipsContainer7.n(i);
                    }
                }
            }
        }
    }

    public final void c() {
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new p9m(timeLineHeaderCloudSyncTipsContainer));
            FrameLayout frameLayout = timeLineHeaderCloudSyncTipsContainer.i;
            if (frameLayout != null) {
                if (frameLayout.getParent() instanceof TimeLineHeaderCloudSyncTipsContainer) {
                    timeLineHeaderCloudSyncTipsContainer.u();
                } else {
                    timeLineHeaderCloudSyncTipsContainer.post(new a21(timeLineHeaderCloudSyncTipsContainer, 8));
                }
            }
        }
    }

    public final void d(boolean z, boolean z2) {
        int i;
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer;
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        boolean z3 = false;
        if ((!z2 || z) && (getShowSyncState() || getCurrentCloudSyncViewHeight() != 0 || z)) {
            i = this.d;
        } else {
            i = 0;
        }
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer2 = this.f15597a;
        LinearLayout.LayoutParams layoutParams2 = null;
        if (timeLineHeaderCloudSyncTipsContainer2 != null) {
            ViewGroup.LayoutParams layoutParams3 = timeLineHeaderCloudSyncTipsContainer2.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i2 = marginLayoutParams.topMargin;
            } else {
                i2 = 0;
            }
            if (i == i2) {
                z3 = true;
            }
        }
        if (!z3 && (timeLineHeaderCloudSyncTipsContainer = this.f15597a) != null) {
            ViewGroup.LayoutParams layoutParams4 = timeLineHeaderCloudSyncTipsContainer.getLayoutParams();
            if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                layoutParams = (LinearLayout.LayoutParams) layoutParams4;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.setMargins(layoutParams.leftMargin, i, layoutParams.rightMargin, layoutParams.bottomMargin);
                layoutParams2 = layoutParams;
            }
            timeLineHeaderCloudSyncTipsContainer.setLayoutParams(layoutParams2);
        }
    }

    public final int getCloudViewMarginTop() {
        return this.d;
    }

    public final int getCountViewHeight() {
        return this.c;
    }

    public final int getCurrentCloudSyncViewHeight() {
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            return timeLineHeaderCloudSyncTipsContainer.getContentHeight();
        }
        return 0;
    }

    public final boolean getShowSyncState() {
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer == null || !timeLineHeaderCloudSyncTipsContainer.getShowSyncState()) {
            return false;
        }
        return true;
    }

    public final TimelineCountTextView getTimelineCountView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        ViewTreeObserver viewTreeObserver;
        qi8.d("TimelineHeaderLayout.onFinishInflate");
        super.onFinishInflate();
        TimelineCountTextView timelineCountTextView = this.b;
        if (!(timelineCountTextView == null || (viewTreeObserver = timelineCountTextView.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnGlobalLayoutListener(new dn5(this, 1));
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = new TimeLineHeaderCloudSyncTipsContainer(context, null, 0, 14);
        this.f15597a = timeLineHeaderCloudSyncTipsContainer;
        timeLineHeaderCloudSyncTipsContainer.setVisibility(4);
        View view = this.f15597a;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, this.d, 0, 0);
        Unit unit = Unit.INSTANCE;
        addView(view, layoutParams);
        kg8.c("TimelineHeaderLayout", 3, new c(this));
        qi8.g();
    }

    public final void setCloudShowOnTop(boolean z) {
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            timeLineHeaderCloudSyncTipsContainer.setCloudShowOnTop(z);
        }
    }

    public final void setCountViewHeight(int i) {
        this.c = i;
    }

    public final void setCountViewVisible(boolean z) {
        int i;
        TimelineCountTextView timelineCountTextView = this.b;
        if (timelineCountTextView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            timelineCountTextView.setVisibility(i);
        }
    }

    public final void setHeadCloudSyncChangeListener(TimeLineHeaderCloudSyncTipsContainer.d dVar) {
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            timeLineHeaderCloudSyncTipsContainer.setOnSyncViewChangeListener(dVar);
        }
    }

    public final void setInteractionDisabled(boolean z) {
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            timeLineHeaderCloudSyncTipsContainer.setInteractionDisabled(z);
        }
    }

    public final void setSkipMeasureAndLayout(boolean z) {
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            timeLineHeaderCloudSyncTipsContainer.setSkipMeasureAndLayout(z);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineHeaderLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineHeaderLayout(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TimelineHeaderLayout(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r4 = r1
        L_0x0006:
            r6 = r6 & 4
            r0 = 0
            if (r6 == 0) goto L_0x000c
            r5 = r0
        L_0x000c:
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            r2.<init>(r3, r4, r5, r0)
            android.content.res.Resources r4 = r2.getResources()
            int r5 = com.oplus.gallery.basebiz.R$dimen.base_timeline_default_count_view_height
            float r4 = r4.getDimension(r5)
            int r4 = (int) r4
            r2.c = r4
            android.content.res.Resources r4 = r2.getResources()
            int r5 = com.oplus.gallery.basebiz.R$dimen.base_timeline_cloud_view_margin_top
            float r4 = r4.getDimension(r5)
            int r4 = (int) r4
            r2.d = r4
            com.oplus.gallery.timelinepage.header.TimelineHeaderLayout$b r4 = new com.oplus.gallery.timelinepage.header.TimelineHeaderLayout$b
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r2.e = r4
            com.oplus.gallery.timelinepage.header.TimelineHeaderLayout$a r4 = new com.oplus.gallery.timelinepage.header.TimelineHeaderLayout$a
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r2.f = r4
            r4 = 1
            r2.setOrientation(r4)
            r2.setGravity(r4)
            android.content.res.Resources r4 = r2.getResources()
            int r5 = com.oplus.gallery.business_lib.R$dimen.base_timeline_cloudsync_tips_padding_horizontal
            int r4 = r4.getDimensionPixelSize(r5)
            r2.setPadding(r4, r0, r4, r0)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.oplus.gallery.timelinepage.R$layout.base_timeline_photo_count_view
            android.view.View r3 = r3.inflate(r4, r2, r0)
            boolean r4 = r3 instanceof com.oplus.gallery.business_lib.timeline.view.TimelineCountTextView
            if (r4 == 0) goto L_0x0069
            r1 = r3
            com.oplus.gallery.business_lib.timeline.view.TimelineCountTextView r1 = (com.oplus.gallery.business_lib.timeline.view.TimelineCountTextView) r1
        L_0x0069:
            r2.b = r1
            if (r1 == 0) goto L_0x0074
            r2.addView(r1)
            r2 = 0
            r1.setAlpha(r2)
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.header.TimelineHeaderLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
