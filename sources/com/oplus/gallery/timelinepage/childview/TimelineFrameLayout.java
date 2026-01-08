package com.oplus.gallery.timelinepage.childview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lbm;
import com.oplus.aiunit.vision.mbm;
import com.oplus.aiunit.vision.nbm;
import com.oplus.aiunit.vision.obm;
import com.oplus.aiunit.vision.okl;
import com.oplus.aiunit.vision.pbm;
import com.oplus.aiunit.vision.qbm;
import com.oplus.aiunit.vision.rbm;
import com.oplus.aiunit.vision.sbm;
import com.oplus.aiunit.vision.tbm;
import com.oplus.aiunit.vision.u9m;
import com.oplus.aiunit.vision.ufm;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.timeline.view.TimelineCountTextView;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.timelinepage.R$id;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import com.oplus.gallery.timelinepage.header.TimelineHeaderLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: TimelineFrameLayout.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\r\u0015R*\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\nR\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R!\u00104\u001a\b\u0012\u0004\u0012\u0002000/8BX\u0002¢\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001b\u0010?\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b=\u0010!\u001a\u0004\b>\u00109R\u001b\u0010B\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b@\u0010!\u001a\u0004\bA\u00109R\u0014\u0010D\u001a\u0002058BX\u0004¢\u0006\u0006\u001a\u0004\bC\u00109R\u0014\u0010F\u001a\u0002058BX\u0004¢\u0006\u0006\u001a\u0004\bE\u00109¨\u0006G"}, d2 = {"Lcom/oplus/gallery/timelinepage/childview/TimelineFrameLayout;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/okl;", "", "value", "b", "Z", "isTimelineEmptyPage", "()Z", "setTimelineEmptyPage", "(Z)V", "Lkotlin/Function0;", "", "c", "Lkotlin/jvm/functions/Function0;", "getOnDragStart", "()Lkotlin/jvm/functions/Function0;", "setOnDragStart", "(Lkotlin/jvm/functions/Function0;)V", "onDragStart", "Lcom/oplus/gallery/timelinepage/childview/TimelineFrameLayout$d;", "d", "Lcom/oplus/gallery/timelinepage/childview/TimelineFrameLayout$d;", "getOnScrollerStateChangeListener", "()Lcom/oplus/gallery/timelinepage/childview/TimelineFrameLayout$d;", "setOnScrollerStateChangeListener", "(Lcom/oplus/gallery/timelinepage/childview/TimelineFrameLayout$d;)V", "onScrollerStateChangeListener", "e", "isPageVisible", "setPageVisible", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView;", "g", "Lkotlin/Lazy;", "getTimelineView", "()Lcom/oplus/gallery/business_lib/timeline/view/TimelineView;", "timelineView", "Lcom/oplus/gallery/basebiz/widget/scroller/FastScrollerButtonView;", "h", "getFastScroller", "()Lcom/oplus/gallery/basebiz/widget/scroller/FastScrollerButtonView;", "fastScroller", "Lcom/oplus/gallery/timelinepage/header/TimelineHeaderLayout;", "i", "getHeaderView", "()Lcom/oplus/gallery/timelinepage/header/TimelineHeaderLayout;", "headerView", "", "", "j", "getSupportScrollerMessageLayoutTypes", "()[Ljava/lang/String;", "supportScrollerMessageLayoutTypes", "", "l", "I", "getHeadViewHeight", "()I", "setHeadViewHeight", "(I)V", "headViewHeight", "m", "getHeaderViewMarginTop", "headerViewMarginTop", "n", "getHeaderViewMarginBottom", "headerViewMarginBottom", "getHeadThreshold", "headThreshold", "getLimitOverScrollHeight", "limitOverScrollHeight", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineFrameLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineFrameLayout.kt\ncom/oplus/gallery/timelinepage/childview/TimelineFrameLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,826:1\n350#2:827\n329#2,4:828\n368#2:832\n350#2:833\n329#2,4:834\n*S KotlinDebug\n*F\n+ 1 TimelineFrameLayout.kt\ncom/oplus/gallery/timelinepage/childview/TimelineFrameLayout\n*L\n255#1:827\n256#1:828,4\n263#1:832\n263#1:833\n747#1:834,4\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineFrameLayout extends FrameLayout implements okl {

    /* renamed from: a */
    public boolean f15592a;
    public boolean b;
    public Function0<Unit> c;
    public d d;
    public boolean e;
    public boolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public float k;
    public int l;
    public final Lazy m;
    public final Lazy n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public final p y;
    public static final Lazy<PathInterpolator> z = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<PathInterpolator> A = LazyKt.lazy(a.INSTANCE);

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<PathInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PathInterpolator invoke() {
            return new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<PathInterpolator> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PathInterpolator invoke() {
            return new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class c {
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public interface d {
        void a();

        void b();

        void c(boolean z, boolean z2);

        void d();
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<FastScrollerButtonView> {
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FastScrollerButtonView invoke() {
            return (FastScrollerButtonView) this.this$0.findViewById(R$id.timeline_fast_scroller);
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<TimelineHeaderLayout> {
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TimelineHeaderLayout invoke() {
            return (TimelineHeaderLayout) this.this$0.findViewById(R$id.timeline_header);
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) this.$context.getResources().getDimension(R$dimen.base_timeline_header_view_margin_bottom));
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) this.$context.getResources().getDimension(R$dimen.base_timeline_header_view_margin_top));
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $force;
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TimelineFrameLayout timelineFrameLayout, boolean z) {
            super(0);
            this.this$0 = timelineFrameLayout;
            this.$force = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hideHeadWithoutAnim]: isShowHeaderView->" + this.this$0.s + ", force=" + this.$force;
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d onScrollerStateChangeListener = this.this$0.getOnScrollerStateChangeListener();
            if (onScrollerStateChangeListener != null) {
                onScrollerStateChangeListener.d();
            }
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ boolean $forceHideHeader;
        final /* synthetic */ boolean $needAnimation;
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z, boolean z2, boolean z3, TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.$enable = z;
            this.$needAnimation = z2;
            this.$forceHideHeader = z3;
            this.this$0 = timelineFrameLayout;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0034, code lost:
            if (r2.p() == true) goto L_0x0038;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "[setHeaderEnable]: enable->"
                r0.<init>(r1)
                boolean r1 = r2.$enable
                r0.append(r1)
                java.lang.String r1 = ", needAnimation="
                r0.append(r1)
                boolean r1 = r2.$needAnimation
                r0.append(r1)
                java.lang.String r1 = ", forceHideHeader="
                r0.append(r1)
                boolean r1 = r2.$forceHideHeader
                r0.append(r1)
                java.lang.String r1 = ", isDataEmpty="
                r0.append(r1)
                com.oplus.gallery.timelinepage.childview.TimelineFrameLayout r2 = r2.this$0
                com.oplus.gallery.timelinepage.header.TimelineHeaderLayout r2 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.e(r2)
                com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer r2 = r2.f15597a
                if (r2 == 0) goto L_0x0037
                boolean r2 = r2.p()
                r1 = 1
                if (r2 != r1) goto L_0x0037
                goto L_0x0038
            L_0x0037:
                r1 = 0
            L_0x0038:
                r0.append(r1)
                java.lang.String r2 = r0.toString()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.k.invoke():java.lang.String");
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $forceHideHeader;
        final /* synthetic */ boolean $needAnimation;
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z, boolean z2, TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.$needAnimation = z;
            this.$forceHideHeader = z2;
            this.this$0 = timelineFrameLayout;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
            if (r2.p() == true) goto L_0x002e;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "[setHeaderEnable]: cloudView already hided, no need to operate headerView again.needAnimation="
                r0.<init>(r1)
                boolean r1 = r2.$needAnimation
                r0.append(r1)
                java.lang.String r1 = " forceHideHeader="
                r0.append(r1)
                boolean r1 = r2.$forceHideHeader
                r0.append(r1)
                java.lang.String r1 = ", isDataEmpty="
                r0.append(r1)
                com.oplus.gallery.timelinepage.childview.TimelineFrameLayout r2 = r2.this$0
                com.oplus.gallery.timelinepage.header.TimelineHeaderLayout r2 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.e(r2)
                com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer r2 = r2.f15597a
                if (r2 == 0) goto L_0x002d
                boolean r2 = r2.p()
                r1 = 1
                if (r2 != r1) goto L_0x002d
                goto L_0x002e
            L_0x002d:
                r1 = 0
            L_0x002e:
                r0.append(r1)
                java.lang.String r2 = r0.toString()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.l.invoke():java.lang.String");
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ int $overY;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i) {
            super(0);
            this.$overY = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showHeadWithAnim]: overY->" + this.$overY;
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[smoothToHeadByMotionUp]: start overScrollEnable->" + this.this$0.getTimelineView().getOverScrollEnable();
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String[]> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return new String[]{"DAY", "DAY_LESS_COL", "DAY_MORE_COL", "PICKED_DAY"};
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    @SourceDebugExtension({"SMAP\nTimelineFrameLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineFrameLayout.kt\ncom/oplus/gallery/timelinepage/childview/TimelineFrameLayout$timelineScrollListener$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,826:1\n260#2:827\n*S KotlinDebug\n*F\n+ 1 TimelineFrameLayout.kt\ncom/oplus/gallery/timelinepage/childview/TimelineFrameLayout$timelineScrollListener$1\n*L\n167#1:827\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class p implements TimelineView.f {

        /* renamed from: a */
        public final /* synthetic */ TimelineFrameLayout f15593a;

        /* compiled from: TimelineFrameLayout.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ TimelineFrameLayout this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelineFrameLayout timelineFrameLayout) {
                super(0);
                this.this$0 = timelineFrameLayout;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onViewIdle:isShowHeaderView:" + this.this$0.s;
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
                return "onViewIdle:scrollY->" + this.this$0.getTimelineView().getScrollY();
            }
        }

        public p(TimelineFrameLayout timelineFrameLayout) {
            this.f15593a = timelineFrameLayout;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0065, code lost:
            if (r0 == true) goto L_0x0069;
         */
        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(int r6) {
            /*
                r5 = this;
                com.oplus.gallery.timelinepage.childview.TimelineFrameLayout r5 = r5.f15593a
                com.oplus.gallery.business_lib.timeline.view.TimelineView r6 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.h(r5)
                int r6 = r6.getScrollY()
                com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView r0 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.d(r5)
                int r0 = r0.getVisibility()
                r1 = 1
                r2 = 0
                if (r0 != 0) goto L_0x0018
                r0 = r1
                goto L_0x0019
            L_0x0018:
                r0 = r2
            L_0x0019:
                if (r0 == 0) goto L_0x003d
                int r0 = r5.p()
                com.oplus.gallery.business_lib.timeline.view.TimelineView r3 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.h(r5)
                int r3 = r3.G()
                float r3 = (float) r3
                int r4 = r5.o()
                float r4 = (float) r4
                float r3 = r3 / r4
                r4 = 1065353216(0x3f800000, float:1.0)
                float r3 = kotlin.ranges.RangesKt.coerceAtMost(r3, r4)
                com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView r4 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.d(r5)
                float r0 = (float) r0
                float r0 = r0 * r3
                r4.setTranslationY(r0)
            L_0x003d:
                com.oplus.gallery.timelinepage.header.TimelineHeaderLayout r0 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.e(r5)
                com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer r0 = r0.f15597a
                if (r0 == 0) goto L_0x004d
                boolean r0 = r0.p()
                if (r0 != r1) goto L_0x004d
                r0 = r1
                goto L_0x004e
            L_0x004d:
                r0 = r2
            L_0x004e:
                if (r0 != 0) goto L_0x0072
                com.oplus.gallery.timelinepage.header.TimelineHeaderLayout r0 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.e(r5)
                com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer r0 = r0.f15597a
                if (r0 == 0) goto L_0x0068
                android.animation.AnimatorSet r0 = r0.n
                if (r0 == 0) goto L_0x0064
                boolean r0 = r0.isRunning()
                if (r0 != r1) goto L_0x0064
                r0 = r1
                goto L_0x0065
            L_0x0064:
                r0 = r2
            L_0x0065:
                if (r0 != r1) goto L_0x0068
                goto L_0x0069
            L_0x0068:
                r1 = r2
            L_0x0069:
                if (r1 != 0) goto L_0x0072
                int r0 = r5.w
                int r1 = r6 - r0
                com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.m(r1, r0, r5)
            L_0x0072:
                r5.w = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.p.b(int):void");
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void c(int i, int i2) {
            int i3;
            Lazy<PathInterpolator> lazy = TimelineFrameLayout.z;
            TimelineFrameLayout timelineFrameLayout = this.f15593a;
            timelineFrameLayout.E();
            if (i == 0) {
                timelineFrameLayout.v = true;
                timelineFrameLayout.getTimelineView().setTouchEventEnabled(true);
                if (timelineFrameLayout.A()) {
                    kg8.c("TimelineFrameLayout", 3, new a(timelineFrameLayout));
                    timelineFrameLayout.t = false;
                    int scrollY = timelineFrameLayout.getTimelineView().getScrollY();
                    if (timelineFrameLayout.s && timelineFrameLayout.getLimitOverScrollHeight() != Math.abs(scrollY) && scrollY != 0 && !timelineFrameLayout.e) {
                        kg8.c("TimelineFrameLayout", 3, new b(timelineFrameLayout));
                        if (timelineFrameLayout.f) {
                            i3 = -timelineFrameLayout.getLimitOverScrollHeight();
                        } else {
                            i3 = timelineFrameLayout.getLimitOverScrollHeight();
                        }
                        timelineFrameLayout.getTimelineView().setScrollY(i3);
                    }
                    if (timelineFrameLayout.getHeaderView().getShowSyncState()) {
                        timelineFrameLayout.getHeaderView().c();
                    }
                }
            }
        }
    }

    /* compiled from: TimelineFrameLayout.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<TimelineView> {
        final /* synthetic */ TimelineFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(TimelineFrameLayout timelineFrameLayout) {
            super(0);
            this.this$0 = timelineFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TimelineView invoke() {
            return (TimelineView) this.this$0.findViewById(R$id.timeline_view);
        }
    }

    static {
        new c();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineFrameLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void c(TimelineFrameLayout timelineFrameLayout, MotionEvent motionEvent) {
        d dVar;
        d dVar2;
        d dVar3;
        boolean z2;
        Intrinsics.checkNotNullParameter(timelineFrameLayout, "this$0");
        int action = motionEvent.getAction();
        boolean z3 = true;
        if (action == 0) {
            timelineFrameLayout.getParent().requestDisallowInterceptTouchEvent(true);
            TimelineView.l lVar = timelineFrameLayout.getTimelineView().h;
            TimelineView timelineView = TimelineView.this;
            timelineView.h.f13668a = false;
            timelineView.removeCallbacks(lVar);
            timelineView.getOverScroller().abortAnimation();
            timelineFrameLayout.k = motionEvent.getRawY();
            Function0<Unit> function0 = timelineFrameLayout.c;
            if (function0 != null) {
                function0.invoke();
            }
            timelineFrameLayout.r(false);
            boolean contains = ArraysKt.contains(timelineFrameLayout.getSupportScrollerMessageLayoutTypes(), timelineFrameLayout.getTimelineView().n.d.i.f4628a);
            timelineFrameLayout.o = contains;
            if (contains && (dVar = timelineFrameLayout.d) != null) {
                dVar.a();
            }
        } else if (action == 1) {
            timelineFrameLayout.getParent().requestDisallowInterceptTouchEvent(false);
            if (timelineFrameLayout.o && (dVar2 = timelineFrameLayout.d) != null) {
                dVar2.b();
            }
            timelineFrameLayout.o = false;
            TimelineView timelineView2 = timelineFrameLayout.getTimelineView();
            if (timelineView2.getScrollY() == 0) {
                timelineView2.n.d.b();
            }
        } else if (action == 2) {
            float rawY = motionEvent.getRawY() - timelineFrameLayout.k;
            timelineFrameLayout.k = motionEvent.getRawY();
            float p2 = (float) timelineFrameLayout.p();
            timelineFrameLayout.getTimelineView().scrollBy(0, (int) ((rawY * ((float) timelineFrameLayout.o())) / p2));
            if (timelineFrameLayout.o && (dVar3 = timelineFrameLayout.d) != null) {
                if (timelineFrameLayout.getFastScroller().getTranslationY() == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (timelineFrameLayout.getFastScroller().getTranslationY() < p2) {
                    z3 = false;
                }
                dVar3.c(z2, z3);
            }
        }
    }

    public final FastScrollerButtonView getFastScroller() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FastScrollerButtonView) value;
    }

    private final int getHeadThreshold() {
        return this.l / 3;
    }

    public final TimelineHeaderLayout getHeaderView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TimelineHeaderLayout) value;
    }

    private final int getHeaderViewMarginBottom() {
        return ((Number) this.n.getValue()).intValue();
    }

    public final int getHeaderViewMarginTop() {
        return ((Number) this.m.getValue()).intValue();
    }

    public final int getLimitOverScrollHeight() {
        boolean z2;
        int i2;
        if (this.l == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int countViewHeight = getHeaderView().getCountViewHeight();
        int cloudViewMarginTop = getHeaderView().getCloudViewMarginTop();
        if (this.f) {
            i2 = getHeaderViewMarginBottom();
        } else {
            i2 = getHeaderViewMarginTop();
        }
        if (!z2) {
            return this.l + countViewHeight + cloudViewMarginTop + i2;
        }
        if (this.f) {
            return countViewHeight + cloudViewMarginTop;
        }
        return i2 + countViewHeight;
    }

    private final String[] getSupportScrollerMessageLayoutTypes() {
        return (String[]) this.j.getValue();
    }

    public final TimelineView getTimelineView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TimelineView) value;
    }

    public static final boolean i(TimelineFrameLayout timelineFrameLayout) {
        if (!timelineFrameLayout.f ? timelineFrameLayout.getTimelineView().getScrollY() < 0 || !timelineFrameLayout.getTimelineView().n.d.i().y() : timelineFrameLayout.getTimelineView().getScrollY() > 0 || !timelineFrameLayout.getTimelineView().t()) {
            return false;
        }
        return true;
    }

    public static final boolean j(TimelineFrameLayout timelineFrameLayout) {
        return !timelineFrameLayout.getTimelineView().getOverScroller().isCOUIFinished();
    }

    public static final boolean k(TimelineFrameLayout timelineFrameLayout, int i2) {
        timelineFrameLayout.getClass();
        kg8.c("TimelineFrameLayout", 3, new rbm(timelineFrameLayout, i2));
        if (timelineFrameLayout.getLimitOverScrollHeight() <= 0 || !timelineFrameLayout.s() || !timelineFrameLayout.q) {
            return false;
        }
        return true;
    }

    public static final boolean l(TimelineFrameLayout timelineFrameLayout) {
        if (!timelineFrameLayout.v || timelineFrameLayout.getTimelineView().h.f13668a || timelineFrameLayout.getFastScroller().isPressed()) {
            return false;
        }
        return true;
    }

    public static final void m(int i2, int i3, TimelineFrameLayout timelineFrameLayout) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = timelineFrameLayout.f;
        if ((!z5 || i3 > 0) && (z5 || i3 < 0)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (timelineFrameLayout.u || timelineFrameLayout.t || !timelineFrameLayout.A() || timelineFrameLayout.getTimelineView().h.f13668a || i2 == 0 || !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (bi8.X()) {
            kg8.c("TimelineFrameLayout", 3, new sbm(i2, i3, timelineFrameLayout, z3));
        }
        if (z3) {
            int i4 = i3 + i2;
            boolean n2 = timelineFrameLayout.n(i2, i3, false);
            if (!timelineFrameLayout.f ? i2 <= 0 : i2 >= 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (n2) {
                timelineFrameLayout.p = Math.abs(i2) + timelineFrameLayout.p;
            }
            if (timelineFrameLayout.f && i4 < (-timelineFrameLayout.getLimitOverScrollHeight())) {
                timelineFrameLayout.q = true;
            } else if (!timelineFrameLayout.f && i4 > timelineFrameLayout.getLimitOverScrollHeight()) {
                timelineFrameLayout.q = true;
            } else if (z4 && timelineFrameLayout.p > timelineFrameLayout.getHeadThreshold()) {
                timelineFrameLayout.q = true;
            } else if (z4 || timelineFrameLayout.p >= timelineFrameLayout.getHeadThreshold()) {
                timelineFrameLayout.q = false;
            } else {
                timelineFrameLayout.q = true;
            }
        } else if (timelineFrameLayout.getTimelineView().h.f13668a) {
            int currentCloudSyncViewHeight = timelineFrameLayout.getHeaderView().getCurrentCloudSyncViewHeight();
            if (timelineFrameLayout.getTimelineView().getScrollY() == 0 && currentCloudSyncViewHeight != 0) {
                kg8.c("TimelineFrameLayout", 3, new mbm(currentCloudSyncViewHeight));
                timelineFrameLayout.n(-timelineFrameLayout.getTimelineView().getScrollY(), timelineFrameLayout.getTimelineView().getScrollY(), true);
            }
        }
    }

    public static void q(TimelineFrameLayout timelineFrameLayout, boolean z2, Integer num, int i2) {
        int i3;
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        int scrollY = timelineFrameLayout.getTimelineView().getScrollY();
        if (num != null) {
            i3 = num.intValue();
        } else {
            i3 = 0;
        }
        int i4 = i3 - scrollY;
        kg8.c("TimelineFrameLayout", 3, new nbm(scrollY, timelineFrameLayout));
        if (timelineFrameLayout.s()) {
            TimelineView.M(timelineFrameLayout.getTimelineView(), scrollY, i4, z.getValue());
        } else if (timelineFrameLayout.getHeaderView().getCurrentCloudSyncViewHeight() > 0) {
            timelineFrameLayout.n(-timelineFrameLayout.getTimelineView().getScrollY(), timelineFrameLayout.getTimelineView().getScrollY(), true);
        }
        timelineFrameLayout.s = false;
        if (z2) {
            timelineFrameLayout.r = true;
        }
    }

    public static /* synthetic */ void w(TimelineFrameLayout timelineFrameLayout, boolean z2, boolean z3, int i2) {
        if ((i2 & 2) != 0) {
            z3 = false;
        }
        timelineFrameLayout.v(z2, z3, false);
    }

    public final boolean A() {
        return CollectionsKt.listOf((Object[]) new String[]{"DAY_MORE_COL", "DAY", "DAY_LESS_COL"}).contains(getTimelineView().l());
    }

    public final void B(boolean z2) {
        getHeaderView().setInteractionDisabled(z2);
    }

    public final void C(boolean z2) {
        TimelineHeaderLayout headerView = getHeaderView();
        int i2 = TimelineHeaderLayout.g;
        headerView.d(z2, false);
        if (z2 != this.f) {
            r(false);
            this.f = z2;
            getHeaderView().setCloudShowOnTop(z2);
            getHeaderView().c();
            D();
            E();
        }
    }

    public final void D() {
        int i2;
        int i3;
        FrameLayout.LayoutParams layoutParams;
        boolean z2 = this.f;
        if (z2) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        if (z2) {
            i3 = 0;
        } else {
            i3 = getTimelineView().n.d.i().k;
        }
        TimelineHeaderLayout headerView = getHeaderView();
        ViewGroup.LayoutParams layoutParams2 = getHeaderView().getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = null;
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.gravity = i2;
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, i3);
            layoutParams3 = layoutParams;
        }
        headerView.setLayoutParams(layoutParams3);
        getHeaderView().d(this.f, false);
    }

    public final void E() {
        if (this.f) {
            getTimelineView().setTopOverScrollDistance(getLimitOverScrollHeight());
            getTimelineView().setBottomOverScrollDistance(0);
            return;
        }
        int i2 = getTimelineView().n.d.i.k;
        getTimelineView().setTopOverScrollDistance(0);
        getTimelineView().setBottomOverScrollDistance(getLimitOverScrollHeight() + i2);
    }

    public final void F(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        TimelineHeaderLayout headerView = getHeaderView();
        headerView.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        TimelineCountTextView timelineCountTextView = headerView.b;
        if (timelineCountTextView != null) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            timelineCountTextView.post(new Runnable(bundle.getInt("key_image_count"), bundle.getInt("key_video_count")) { // from class: com.oplus.aiunit.vision.cbm
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    int i2 = TimelineCountTextView.f13661a;
                    TimelineCountTextView timelineCountTextView2 = TimelineCountTextView.this;
                    Intrinsics.checkNotNullParameter(timelineCountTextView2, "this$0");
                    timelineCountTextView2.getClass();
                    int i3 = this.b;
                    int i4 = this.c;
                    if (i3 <= 0 && i4 <= 0) {
                        str = "";
                    } else if (i4 <= 0) {
                        str = timelineCountTextView2.getContext().getResources().getQuantityString(R$plurals.base_timer_shaft_only_have_image, i3, Integer.valueOf(i3));
                        Intrinsics.checkNotNull(str);
                    } else if (i3 <= 0) {
                        str = timelineCountTextView2.getContext().getResources().getQuantityString(R$plurals.base_timer_shaft_only_have_video, i4, Integer.valueOf(i4));
                        Intrinsics.checkNotNull(str);
                    } else {
                        str = timelineCountTextView2.getContext().getResources().getQuantityString(R$plurals.base_timer_shaft_only_have_image, i3, Integer.valueOf(i3)) + timelineCountTextView2.getContext().getResources().getString(R$string.base_join_symbol) + timelineCountTextView2.getContext().getResources().getQuantityString(R$plurals.base_timer_shaft_only_have_video, i4, Integer.valueOf(i4));
                        Intrinsics.checkNotNull(str);
                    }
                    timelineCountTextView2.setText(str);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.okl
    public final void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "fromType");
        Intrinsics.checkNotNullParameter(str2, "toType");
    }

    @Override // com.oplus.aiunit.vision.okl
    public final void b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "fromType");
        Intrinsics.checkNotNullParameter(str2, "toType");
        r(false);
    }

    public final int getHeadViewHeight() {
        return this.l;
    }

    public final Function0<Unit> getOnDragStart() {
        return this.c;
    }

    public final d getOnScrollerStateChangeListener() {
        return this.d;
    }

    public final boolean n(int i2, int i3, boolean z2) {
        boolean z3 = false;
        if (!z2) {
            if (i2 > 0 && this.f && i3 < (-getLimitOverScrollHeight())) {
                return false;
            }
            if (i2 < 0 && !this.f && i3 > getLimitOverScrollHeight()) {
                return false;
            }
        }
        boolean z4 = this.f;
        if ((z4 && i3 > 0) || (!z4 && i3 < 0)) {
            return false;
        }
        if (!z4 ? i2 > 0 : i2 < 0) {
            z3 = true;
        }
        int abs = Math.abs(i3);
        int abs2 = Math.abs(i2);
        if (this.f) {
            getHeaderView().b(abs2, abs, z3);
        } else {
            getHeaderView().a(abs2, abs, z3);
        }
        return true;
    }

    public final int o() {
        return getTimelineView().F() - this.x;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getTimelineView().i(this);
        getTimelineView().g(this.y);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimelineView timelineView = getTimelineView();
        timelineView.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        com.oplus.gallery.business_lib.timeline.presentation.b bVar = timelineView.o;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        bVar.e.remove(this);
        TimelineView timelineView2 = getTimelineView();
        timelineView2.getClass();
        p pVar = this.y;
        Intrinsics.checkNotNullParameter(pVar, "listener");
        timelineView2.e0.remove(pVar);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final void onFinishInflate() {
        super.onFinishInflate();
        TimelineView timelineView = getTimelineView();
        FastScrollerButtonView fastScroller = getFastScroller();
        timelineView.q = fastScroller;
        if (fastScroller != null) {
            fastScroller.setOnPressedListener(new ufm(timelineView));
        }
        getFastScroller().setOnHide(new j(this));
        getFastScroller().setOnTouchListener(new lbm(this, 0));
        getTimelineView().setOnViewStateListener(new obm(this));
        getTimelineView().setOnTouchEventInterceptor(new pbm(this));
        getHeaderView().setHeadCloudSyncChangeListener(new qbm(this));
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
    }

    public final int p() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        int height = getHeight();
        ViewGroup.LayoutParams layoutParams = getFastScroller().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int i3 = 0;
        if (marginLayoutParams != null) {
            i2 = marginLayoutParams.bottomMargin;
        } else {
            i2 = 0;
        }
        int i4 = height - i2;
        ViewGroup.LayoutParams layoutParams2 = getFastScroller().getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        }
        if (marginLayoutParams2 != null) {
            i3 = marginLayoutParams2.topMargin;
        }
        return RangesKt.coerceAtLeast((((i4 - i3) - getFastScroller().getPaddingTop()) - getFastScroller().getPaddingBottom()) - this.x, 1);
    }

    public final void r(boolean z2) {
        kg8.c("TimelineFrameLayout", 3, new i(this, z2));
        this.s = false;
        n(-getTimelineView().getScrollY(), getTimelineView().getScrollY(), true);
        getTimelineView().setScrollY(0);
        getHeaderView().setCountViewVisible(false);
        if (z2) {
            this.r = true;
        }
    }

    public final boolean s() {
        int scrollY = getTimelineView().getScrollY();
        boolean z2 = this.f;
        if ((!z2 || scrollY >= 0) && (z2 || scrollY <= 0)) {
            return false;
        }
        return true;
    }

    public final void setHeadViewHeight(int i2) {
        this.l = i2;
    }

    public final void setOnDragStart(Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setOnScrollerStateChangeListener(d dVar) {
        this.d = dVar;
    }

    public final void setPageVisible(boolean z2) {
        this.e = z2;
    }

    public final void setTimelineEmptyPage(boolean z2) {
        int i2;
        this.b = z2;
        TimelineHeaderLayout headerView = getHeaderView();
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = headerView.f15597a;
        int i3 = 4;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            timeLineHeaderCloudSyncTipsContainer.setEmptyPageMode(z2);
            if (z2) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            timeLineHeaderCloudSyncTipsContainer.setVisibility(i2);
        }
        TimelineCountTextView timelineCountTextView = headerView.b;
        if (timelineCountTextView != null) {
            if (!z2) {
                i3 = 0;
            }
            timelineCountTextView.setVisibility(i3);
        }
    }

    public final void t() {
        this.f15592a = true;
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = getHeaderView().f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null && !timeLineHeaderCloudSyncTipsContainer.s) {
            timeLineHeaderCloudSyncTipsContainer.s = true;
            timeLineHeaderCloudSyncTipsContainer.k(timeLineHeaderCloudSyncTipsContainer.getCurrentSyncStateInfo());
        }
    }

    public final void u() {
        this.f15592a = false;
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = getHeaderView().f15597a;
        if (timeLineHeaderCloudSyncTipsContainer != null) {
            timeLineHeaderCloudSyncTipsContainer.s = false;
        }
    }

    public final void v(boolean z2, boolean z3, boolean z4) {
        kg8.c("TimelineFrameLayout", 3, new k(z2, z3, z4, this));
        if (!z2 && !getHeaderView().getShowSyncState()) {
            kg8.c("TimelineFrameLayout", 3, new l(z3, z4, this));
        } else if (z2) {
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = getHeaderView().f15597a;
            if (timeLineHeaderCloudSyncTipsContainer != null) {
                kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, u9m.INSTANCE);
                if (!timeLineHeaderCloudSyncTipsContainer.p) {
                    timeLineHeaderCloudSyncTipsContainer.p = true;
                    timeLineHeaderCloudSyncTipsContainer.k(timeLineHeaderCloudSyncTipsContainer.getCurrentSyncStateInfo());
                }
            }
        } else {
            if (z3) {
                q(this, z4, null, 2);
            } else {
                r(z4);
            }
            this.l = 0;
            E();
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer2 = getHeaderView().f15597a;
            if (timeLineHeaderCloudSyncTipsContainer2 != null) {
                timeLineHeaderCloudSyncTipsContainer2.c();
            }
        }
    }

    public final void x(int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i4;
        TimelineHeaderLayout headerView = getHeaderView();
        ViewGroup.LayoutParams layoutParams = headerView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams2.topMargin = i2;
            headerView.setLayoutParams(marginLayoutParams2);
            if (!this.f) {
                D();
            }
            FastScrollerButtonView fastScroller = getFastScroller();
            int dimensionPixelSize = fastScroller.getResources().getDimensionPixelSize(com.oplus.gallery.timelinepage.R$dimen.base_timeline_tab_fast_scroller_margin_top_offset) + i2;
            kg8.c("TimelineFrameLayout", 3, new tbm(i2, dimensionPixelSize));
            ViewGroup.LayoutParams layoutParams2 = fastScroller.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i4 = marginLayoutParams.topMargin;
            } else {
                i4 = 0;
            }
            if (i4 != dimensionPixelSize) {
                ViewGroup.LayoutParams layoutParams3 = fastScroller.getLayoutParams();
                if (layoutParams3 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.topMargin = dimensionPixelSize;
                    fastScroller.setLayoutParams(marginLayoutParams3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            this.x = i3;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public final void y() {
        int scrollY = getTimelineView().getScrollY();
        kg8.c("TimelineFrameLayout", 3, new m(scrollY));
        z(scrollY);
    }

    public final void z(int i2) {
        int i3;
        kg8.c("TimelineFrameLayout", 3, new n(this));
        if (this.f) {
            i3 = -(getLimitOverScrollHeight() + i2);
        } else {
            i3 = getLimitOverScrollHeight() - i2;
        }
        this.s = true;
        getTimelineView().setTouchEventEnabled(false);
        TimelineView.M(getTimelineView(), i2, i3, z.getValue());
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineFrameLayout(Context context, AttributeSet attributeSet, @AttrRes int i2) {
        this(context, attributeSet, i2, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TimelineFrameLayout(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            r3 = 1
            r1.e = r3
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$q r4 = new com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$q
            r4.<init>(r1)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r1.g = r4
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$e r4 = new com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$e
            r4.<init>(r1)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r1.h = r4
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$f r4 = new com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$f
            r4.<init>(r1)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r1.i = r4
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$o r4 = com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.o.INSTANCE
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r1.j = r4
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$h r4 = new com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$h
            r4.<init>(r2)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r1.m = r4
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$g r4 = new com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$g
            r4.<init>(r2)
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r4)
            r1.n = r2
            r1.v = r3
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$p r2 = new com.oplus.gallery.timelinepage.childview.TimelineFrameLayout$p
            r2.<init>(r1)
            r1.y = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
