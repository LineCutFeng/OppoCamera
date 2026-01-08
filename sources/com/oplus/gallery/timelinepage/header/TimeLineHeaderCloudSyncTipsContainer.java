package com.oplus.gallery.timelinepage.header;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.coui.appcompat.tips.def.COUIDefaultTopTipsView;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.gu9;
import com.oplus.aiunit.vision.iq2;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q9m;
import com.oplus.aiunit.vision.r9m;
import com.oplus.aiunit.vision.ski;
import com.oplus.aiunit.vision.z53;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer;
import com.oplus.gallery.business_lib.timeline.view.TimelineCountTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002:;J\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002R\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010#\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0006@BX\u000e¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u001b\u0010'\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\rR\u001b\u0010*\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010\rR\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001a\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010\u001eR+\u00101\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068F@FX\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b!\u0010\u001c\"\u0004\b0\u0010\u001eR\u001b\u00106\u001a\u0002028BX\u0002¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b4\u00105R$\u00109\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00068F@FX\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001c\"\u0004\b8\u0010\u001e¨\u0006<"}, d2 = {"Lcom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer;", "Lcom/oplus/gallery/business_lib/timeline/view/BaseCloudSyncTipsContainer;", "", "getContentHeight", "", "getLogTag", "", "isAnimatorStart", "", "setTipsViewGravity", "j", "I", "getNewSyncViewHeight", "()I", "setNewSyncViewHeight", "(I)V", "newSyncViewHeight", "Lcom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer$d;", "m", "Lcom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer$d;", "getOnSyncViewChangeListener", "()Lcom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer$d;", "setOnSyncViewChangeListener", "(Lcom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer$d;)V", "onSyncViewChangeListener", "o", "Z", "getShowCloudGuide", "()Z", "setShowCloudGuide", "(Z)V", "showCloudGuide", "<set-?>", "p", "getShowSyncState", "showSyncState", "q", "Lkotlin/Lazy;", "getHeaderViewMarginTop", "headerViewMarginTop", "r", "getHeaderViewMarginBottom", "headerViewMarginBottom", "u", "isCloudShowOnTop", "setCloudShowOnTop", "v", "Lkotlin/properties/ReadWriteProperty;", "setEmptyPageMode", "isEmptyPageMode", "Lcom/oplus/aiunit/vision/gu9;", "w", "getSkipMeasureLayoutHelper", "()Lcom/oplus/aiunit/vision/gu9;", "skipMeasureLayoutHelper", "value", "setSkipMeasureAndLayout", "isSkipMeasureAndLayout", "c", "d", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimeLineHeaderCloudSyncTipsContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeLineHeaderCloudSyncTipsContainer.kt\ncom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,797:1\n33#2,3:798\n1#3:801\n43#4:802\n95#4,14:803\n32#4:817\n95#4,14:818\n54#4:832\n95#4,14:833\n329#5,4:847\n329#5,4:851\n329#5,4:855\n*S KotlinDebug\n*F\n+ 1 TimeLineHeaderCloudSyncTipsContainer.kt\ncom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer\n*L\n101#1:798,3\n584#1:802\n584#1:803,14\n590#1:817\n590#1:818,14\n596#1:832\n596#1:833,14\n730#1:847,4\n733#1:851,4\n739#1:855,4\n*E\n"})
/* loaded from: classes10.dex */
public final class TimeLineHeaderCloudSyncTipsContainer extends BaseCloudSyncTipsContainer {
    public SyncStateInfo f;
    public SyncStateInfo g;
    public ViewGroup h;
    public FrameLayout i;
    public int j;
    public int k;
    public String l;
    public d m;
    public AnimatorSet n;
    public boolean o;
    public boolean p;
    public final Lazy q;
    public final Lazy r;
    public boolean s;
    public int t;
    public boolean u;
    public final u v;
    public final Lazy w;
    public static final /* synthetic */ KProperty<Object>[] y = {it1.a(TimeLineHeaderCloudSyncTipsContainer.class, "isEmptyPageMode", "isEmptyPageMode()Z", 0)};
    public static final c x = new c();
    public static final Lazy<PathInterpolator> z = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<PathInterpolator> A = LazyKt.lazy(b.INSTANCE);

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<PathInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PathInterpolator invoke() {
            return new PathInterpolator(0.17f, 0.17f, 0.83f, 0.83f);
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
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

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class c {
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public interface d {
        void a(int i);

        void b();

        void c(int i);

        boolean d();

        boolean e(int i);

        void f(boolean z);

        void g(int i);
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ SyncStateInfo $syncStateInfo;
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SyncStateInfo syncStateInfo, TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
            super(0);
            this.$syncStateInfo = syncStateInfo;
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[applyNewSyncStateInfo]:content->");
            sb.append(this.$syncStateInfo.f13551a);
            sb.append(",new,h->");
            sb.append(this.this$0.getNewSyncViewHeight());
            sb.append(",currHeight:");
            ViewGroup viewGroup = this.this$0.h;
            sb.append(viewGroup != null ? Integer.valueOf(viewGroup.getHeight()) : null);
            return sb.toString();
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ SyncStateInfo $stateInfo;
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer, SyncStateInfo syncStateInfo) {
            super(0);
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
            this.$stateInfo = syncStateInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[applySyncStateInfo] showSyncState->");
            sb.append(this.this$0.getShowSyncState());
            sb.append(",text->");
            sb.append(this.$stateInfo.f13551a);
            sb.append(",action->");
            return z53.b(this.$stateInfo.b, sb);
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ SyncStateInfo $stateInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SyncStateInfo syncStateInfo) {
            super(0);
            this.$stateInfo = syncStateInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[applySyncStateInfo] only update number text->" + this.$stateInfo.f13551a;
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ SyncStateInfo $stateInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SyncStateInfo syncStateInfo) {
            super(0);
            this.$stateInfo = syncStateInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[applySyncStateInfo] cacheStateInfo->" + this.$stateInfo.f13551a;
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $changeValue;
        final /* synthetic */ int $viewTotalHeight;
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer, int i2) {
            super(0);
            this.$viewTotalHeight = i;
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
            this.$changeValue = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeViewByPullDown]:viewTotalHeight:" + this.$viewTotalHeight + "，viewH->" + this.this$0.getHeight() + ",dy->" + this.$changeValue;
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ float $interpolatedProgress;
        final /* synthetic */ float $progress;
        final /* synthetic */ ViewGroup $syncView;
        final /* synthetic */ ViewGroup.LayoutParams $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(ViewGroup.LayoutParams layoutParams, float f, float f2, ViewGroup viewGroup) {
            super(0);
            this.$this_apply = layoutParams;
            this.$progress = f;
            this.$interpolatedProgress = f2;
            this.$syncView = viewGroup;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeViewByPullDown]:update viewH->" + this.$this_apply.height + ",progress->" + this.$progress + ",interpolatedProgress->" + this.$interpolatedProgress + ",alpha->" + this.$syncView.getAlpha();
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) this.$context.getResources().getDimension(R$dimen.base_timeline_header_view_margin_bottom));
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf((int) this.$context.getResources().getDimension(R$dimen.base_timeline_header_view_margin_top));
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hideSyncState]";
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
            super(0);
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[isEmptyPageMode]: newSyncViewSize[1]->");
            sb.append(this.this$0.getNewSyncViewHeight());
            sb.append(",newCurrentHeight->");
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.this$0;
            sb.append(timeLineHeaderCloudSyncTipsContainer.o(timeLineHeaderCloudSyncTipsContainer.h));
            return sb.toString();
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ SyncStateInfo $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(SyncStateInfo syncStateInfo) {
            super(0);
            this.$it = syncStateInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onMeasure]:text->");
            sb.append(this.$it.f13551a);
            sb.append(",action:");
            return z53.b(this.$it.b, sb);
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
            super(0);
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[replaceViewNewToCurrent]:newSyncViewH:");
            FrameLayout frameLayout = this.this$0.i;
            Integer num = null;
            sb.append(frameLayout != null ? Integer.valueOf(frameLayout.getHeight()) : null);
            sb.append("，currentSyncViewH->");
            ViewGroup viewGroup = this.this$0.h;
            sb.append(viewGroup != null ? Integer.valueOf(viewGroup.getHeight()) : null);
            sb.append("，new.alpha->");
            FrameLayout frameLayout2 = this.this$0.i;
            sb.append(frameLayout2 != null ? Float.valueOf(frameLayout2.getAlpha()) : null);
            sb.append("，new.visibility->");
            FrameLayout frameLayout3 = this.this$0.i;
            if (frameLayout3 != null) {
                num = Integer.valueOf(frameLayout3.getVisibility());
            }
            sb.append(num);
            return sb.toString();
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[replaceViewNewToCurrent]: update to newest sync state";
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ int $changeValue;
        final /* synthetic */ ViewGroup $syncView;
        final /* synthetic */ int $viewTotalHeight;
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i, TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer, int i2, ViewGroup viewGroup) {
            super(0);
            this.$viewTotalHeight = i;
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
            this.$changeValue = i2;
            this.$syncView = viewGroup;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeViewByPushUp]:viewTotalHeight:" + this.$viewTotalHeight + "，viewH->" + this.this$0.getHeight() + ",dy->" + this.$changeValue + ",alpha->" + this.$syncView.getAlpha();
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ float $interpolatedProgress;
        final /* synthetic */ float $progress;
        final /* synthetic */ ViewGroup $syncView;
        final /* synthetic */ ViewGroup.LayoutParams $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(ViewGroup.LayoutParams layoutParams, float f, float f2, ViewGroup viewGroup) {
            super(0);
            this.$this_apply = layoutParams;
            this.$progress = f;
            this.$interpolatedProgress = f2;
            this.$syncView = viewGroup;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeViewByPushUp]:update viewH->" + this.$this_apply.height + ",progress->" + this.$progress + ",interpolatedProgress->" + this.$interpolatedProgress + ",alpha->" + this.$syncView.getAlpha();
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<gu9> {
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
            super(0);
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final gu9 invoke() {
            return new gu9(this.this$0);
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 TimeLineHeaderCloudSyncTipsContainer.kt\ncom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer\n*L\n1#1,73:1\n102#2,23:74\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class u extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer f15596a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(Boolean bool, TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
            super(bool);
            this.f15596a = timeLineHeaderCloudSyncTipsContainer;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            boolean booleanValue2 = bool.booleanValue();
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f15596a;
            if (timeLineHeaderCloudSyncTipsContainer.getShowSyncState() && (booleanValue2 ^ booleanValue)) {
                kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new n(timeLineHeaderCloudSyncTipsContainer));
                boolean z = true;
                if (booleanValue) {
                    ViewGroup viewGroup = timeLineHeaderCloudSyncTipsContainer.h;
                    if (viewGroup != null) {
                        if (timeLineHeaderCloudSyncTipsContainer.getNewSyncViewHeight() == 0 || timeLineHeaderCloudSyncTipsContainer.getNewSyncViewHeight() == timeLineHeaderCloudSyncTipsContainer.o(timeLineHeaderCloudSyncTipsContainer.h)) {
                            z = false;
                        }
                        if (!z) {
                            viewGroup = null;
                        }
                        if (viewGroup != null) {
                            viewGroup.setAlpha(1.0f);
                            TimeLineHeaderCloudSyncTipsContainer.v(timeLineHeaderCloudSyncTipsContainer.getNewSyncViewHeight(), viewGroup);
                        }
                    }
                } else if (timeLineHeaderCloudSyncTipsContainer.h != null) {
                    d onSyncViewChangeListener = timeLineHeaderCloudSyncTipsContainer.getOnSyncViewChangeListener();
                    if (onSyncViewChangeListener != null) {
                        onSyncViewChangeListener.c(timeLineHeaderCloudSyncTipsContainer.getNewSyncViewHeight());
                    }
                    d onSyncViewChangeListener2 = timeLineHeaderCloudSyncTipsContainer.getOnSyncViewChangeListener();
                    if (onSyncViewChangeListener2 != null) {
                        onSyncViewChangeListener2.f(true);
                    }
                }
            }
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ int $currentSyncViewHeight;
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer, int i) {
            super(0);
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
            this.$currentSyncViewHeight = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateNewSyncViewSize]:,new,h->" + this.this$0.getNewSyncViewHeight() + ", currentSyncViewHeight->" + this.$currentSyncViewHeight;
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
            super(0);
            this.this$0 = timeLineHeaderCloudSyncTipsContainer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSyncView]: isEmptyPageMode->" + this.this$0.p();
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function0<String> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSyncView]: is running animation, return";
        }
    }

    /* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canShowCloudSyncView;
        final /* synthetic */ boolean $canUpdateCloudSyncView;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(boolean z, boolean z2) {
            super(0);
            this.$canShowCloudSyncView = z;
            this.$canUpdateCloudSyncView = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSyncView]: canShowCloudSyncView->" + this.$canShowCloudSyncView + ",canUpdateCloudSyncView->" + this.$canUpdateCloudSyncView;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimeLineHeaderCloudSyncTipsContainer(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getHeaderViewMarginBottom() {
        return ((Number) this.r.getValue()).intValue();
    }

    private final int getHeaderViewMarginTop() {
        return ((Number) this.q.getValue()).intValue();
    }

    private final gu9 getSkipMeasureLayoutHelper() {
        return (gu9) this.w.getValue();
    }

    public static void h(boolean z2, TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer, int i2, int i3, int i4, int i5, View view, View view2, Ref.IntRef intRef, ValueAnimator valueAnimator) {
        int i6;
        d dVar;
        int i7;
        TimelineHeaderLayout timelineHeaderLayout;
        TimelineCountTextView timelineCountView;
        boolean z3;
        float f2;
        int i8;
        Intrinsics.checkNotNullParameter(timeLineHeaderCloudSyncTipsContainer, "this$0");
        Intrinsics.checkNotNullParameter(intRef, "$lastValue");
        Intrinsics.checkNotNullParameter(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = null;
        if (z2) {
            ViewParent parent = timeLineHeaderCloudSyncTipsContainer.getParent();
            if (parent instanceof TimelineHeaderLayout) {
                timelineHeaderLayout = (TimelineHeaderLayout) parent;
            } else {
                timelineHeaderLayout = null;
            }
            if (!(timelineHeaderLayout == null || (timelineCountView = timelineHeaderLayout.getTimelineCountView()) == null)) {
                if (i2 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    timelineCountView = null;
                }
                if (timelineCountView != null) {
                    boolean z4 = timeLineHeaderCloudSyncTipsContainer.u;
                    if (!z4 || intValue >= i3) {
                        if (!z4) {
                            int cloudViewMarginTop = timelineHeaderLayout.getCloudViewMarginTop() + i4;
                            if (intValue > cloudViewMarginTop) {
                                i8 = intValue - cloudViewMarginTop;
                            } else {
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 1.0f;
                        }
                        timelineCountView.setAlpha(RangesKt.coerceIn(f2, 0.0f, 1.0f));
                    } else {
                        i8 = intValue;
                    }
                    f2 = ((float) i8) / ((float) i2);
                    timelineCountView.setAlpha(RangesKt.coerceIn(f2, 0.0f, 1.0f));
                }
            }
        }
        if (z2 && intValue > i3) {
            int i9 = intValue - i3;
            if (timeLineHeaderCloudSyncTipsContainer.u) {
                i7 = timeLineHeaderCloudSyncTipsContainer.getHeaderViewMarginBottom();
            } else {
                i7 = 0;
            }
            i6 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i9 - i7, 0), i4);
        } else if (!z2) {
            i6 = intValue;
        } else {
            i6 = i5;
        }
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if (layoutParams != null) {
            layoutParams.height = i6;
        }
        timeLineHeaderCloudSyncTipsContainer.getClass();
        v(i6, view2);
        int i10 = intRef.element - intValue;
        intRef.element = intValue;
        if (i10 != 0 && (dVar = timeLineHeaderCloudSyncTipsContainer.m) != null) {
            dVar.g(i10);
        }
    }

    public static ObjectAnimator l(ViewGroup viewGroup, boolean z2, PathInterpolator pathInterpolator) {
        ObjectAnimator objectAnimator;
        if (z2) {
            viewGroup.setAlpha(0.0f);
        }
        if (z2) {
            objectAnimator = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f, 1.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
        }
        objectAnimator.setDuration(183L);
        objectAnimator.setInterpolator(pathInterpolator);
        Intrinsics.checkNotNull(objectAnimator);
        return objectAnimator;
    }

    public static void m(AnimatorSet animatorSet) {
        if (animatorSet != null) {
            if (animatorSet instanceof ValueAnimator) {
                ((ValueAnimator) animatorSet).removeAllUpdateListeners();
            }
            animatorSet.removeAllListeners();
            if (animatorSet.isRunning()) {
                animatorSet.cancel();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void setTipsViewGravity(boolean z2) {
        int i2;
        View view;
        if (z2) {
            i2 = 48;
        } else {
            i2 = 17;
        }
        ViewGroup viewGroup = this.h;
        View view2 = null;
        if (viewGroup != null) {
            view = viewGroup.getChildAt(0);
        } else {
            view = null;
        }
        if (view != null) {
            if (z2) {
                FrameLayout frameLayout = this.i;
                if (frameLayout != null) {
                    view2 = frameLayout.getChildAt(0);
                }
                if (view2 != null && (view2 instanceof COUIDefaultTopTips) && (view instanceof COUIDefaultTopTips)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.gravity = i2;
                        view2.setLayoutParams(layoutParams2);
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if (layoutParams3 != null) {
                            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                            layoutParams4.gravity = i2;
                            view.setLayoutParams(layoutParams4);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
            } else if (view instanceof COUIDefaultTopTips) {
                ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                if (layoutParams5 != null) {
                    FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
                    layoutParams6.gravity = i2;
                    view.setLayoutParams(layoutParams6);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
        }
    }

    public static void v(int i2, View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && i2 != layoutParams.height) {
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer
    public final void c() {
        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, m.INSTANCE);
        m(this.n);
        this.p = false;
        this.l = null;
        setCurrentSyncStateInfo(null);
        this.g = null;
        v(0, this.h);
        v(0, this.i);
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer
    public final void e(boolean z2) {
        d dVar;
        if (!z2 && (dVar = this.m) != null) {
            dVar.f(false);
        }
    }

    public final int getContentHeight() {
        return o(this.h);
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer
    public String getLogTag() {
        return "TimeLineHeaderCloudSyncTipsContainer";
    }

    public final int getNewSyncViewHeight() {
        return this.j;
    }

    public final d getOnSyncViewChangeListener() {
        return this.m;
    }

    public final boolean getShowCloudGuide() {
        return this.o;
    }

    public final boolean getShowSyncState() {
        return this.p;
    }

    public final void j(SyncStateInfo syncStateInfo) {
        COUIDefaultTopTips cOUIDefaultTopTips;
        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new q9m(this));
        setSyncContentView(a(syncStateInfo));
        View syncContentView = getSyncContentView();
        if (syncContentView != null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            View syncContentView2 = getSyncContentView();
            if (syncContentView2 instanceof COUIDefaultTopTips) {
                cOUIDefaultTopTips = (COUIDefaultTopTips) syncContentView2;
            } else {
                cOUIDefaultTopTips = null;
            }
            if (cOUIDefaultTopTips != null) {
                frameLayout.setClipToOutline(true);
                frameLayout.setClipChildren(true);
                frameLayout.setClipToPadding(true);
                frameLayout.setOutlineProvider(new r9m(cOUIDefaultTopTips));
            }
            if (syncContentView instanceof COUIDefaultTopTips) {
                frameLayout.addView(getSyncContentView(), new FrameLayout.LayoutParams(-1, -2, 1));
            } else {
                frameLayout.addView(getSyncContentView(), new FrameLayout.LayoutParams(-2, -2, 1));
            }
            this.i = frameLayout;
        }
        g(getSyncContentView(), syncStateInfo);
        FrameLayout frameLayout2 = this.i;
        if (frameLayout2 != null) {
            frameLayout2.setAlpha(0.0f);
            this.j = 0;
            addView(this.i, new FrameLayout.LayoutParams(-1, -2));
        }
        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new e(syncStateInfo, this));
        post(new iq2(this, 4));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0081, code lost:
        if (r0 != false) goto L_0x0085;
     */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(com.oplus.gallery.business_lib.cloudsync.SyncStateInfo r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L_0x0003
            return
        L_0x0003:
            com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$f r0 = new com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$f
            r0.<init>(r6, r7)
            java.lang.String r1 = "TimeLineHeaderCloudSyncTipsContainer"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            boolean r0 = r6.s
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0020
            boolean r0 = r6.p
            if (r0 == 0) goto L_0x0020
            boolean r0 = r6.isAttachedToWindow()
            if (r0 == 0) goto L_0x0020
            r0 = r3
            goto L_0x0021
        L_0x0020:
            r0 = r4
        L_0x0021:
            if (r0 == 0) goto L_0x00b9
            java.lang.String r0 = r7.f13551a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x002c
            return
        L_0x002c:
            com.oplus.aiunit.vision.t9m r0 = new com.oplus.aiunit.vision.t9m
            r0.<init>(r6)
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            java.lang.String r0 = r6.l
            java.lang.String r5 = r7.f13551a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L_0x0084
            com.oplus.gallery.business_lib.cloudsync.SyncStateInfo r0 = r6.getCurrentSyncStateInfo()
            if (r0 == 0) goto L_0x0056
            java.util.ArrayList r0 = r0.b
            if (r0 == 0) goto L_0x0056
            int r0 = r0.size()
            java.util.ArrayList r5 = r7.b
            int r5 = r5.size()
            if (r0 != r5) goto L_0x0056
            r0 = r3
            goto L_0x0057
        L_0x0056:
            r0 = r4
        L_0x0057:
            if (r0 == 0) goto L_0x0084
            com.oplus.gallery.business_lib.cloudsync.SyncStateInfo r0 = r6.getCurrentSyncStateInfo()
            if (r0 == 0) goto L_0x006b
            boolean r0 = r0.d()
            boolean r5 = r7.d()
            if (r0 != r5) goto L_0x006b
            r0 = r3
            goto L_0x006c
        L_0x006b:
            r0 = r4
        L_0x006c:
            if (r0 == 0) goto L_0x0084
            int r0 = r6.j
            if (r0 <= 0) goto L_0x0084
            android.view.ViewGroup r0 = r6.h
            if (r0 == 0) goto L_0x0080
            int r0 = r0.getHeight()
            int r5 = r6.j
            if (r0 != r5) goto L_0x0080
            r0 = r3
            goto L_0x0081
        L_0x0080:
            r0 = r4
        L_0x0081:
            if (r0 == 0) goto L_0x0084
            goto L_0x0085
        L_0x0084:
            r3 = r4
        L_0x0085:
            if (r3 == 0) goto L_0x0097
            com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$g r0 = new com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$g
            r0.<init>(r7)
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            android.view.View r0 = r6.getSyncContentView()
            r6.g(r0, r7)
            return
        L_0x0097:
            android.widget.FrameLayout r0 = r6.i
            if (r0 == 0) goto L_0x00a6
            com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$h r0 = new com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$h
            r0.<init>(r7)
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            r6.f = r7
            return
        L_0x00a6:
            java.lang.String r0 = r7.f13551a
            r6.l = r0
            com.oplus.gallery.business_lib.cloudsync.SyncStateInfo r0 = r6.getCurrentSyncStateInfo()
            r6.g = r0
            r6.setCurrentSyncStateInfo(r7)
            r0 = 0
            r6.f = r0
            r6.j(r7)
        L_0x00b9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.k(com.oplus.gallery.business_lib.cloudsync.SyncStateInfo):void");
    }

    public final void n(int i2) {
        int i3;
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            boolean z2 = false;
            viewGroup.setVisibility(0);
            int i4 = this.j;
            if (bi8.X()) {
                kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new i(i4, this, i2));
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                Intrinsics.checkNotNull(layoutParams);
                if (i2 >= 1 && i4 > 0 && (i3 = layoutParams.height) < i4) {
                    int coerceAtMost = RangesKt.coerceAtMost(i3 + i2, i4);
                    layoutParams.height = coerceAtMost;
                    float f2 = ((float) coerceAtMost) / ((float) i4);
                    x.getClass();
                    float interpolation = z.getValue().getInterpolation(f2);
                    viewGroup.setAlpha(RangesKt.coerceIn(interpolation, 0.0f, 1.0f));
                    if (layoutParams.height < i4) {
                        z2 = true;
                    }
                    viewGroup.setClipToOutline(z2);
                    if (bi8.X()) {
                        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new j(layoutParams, f2, interpolation, viewGroup));
                    }
                    v(this.j, getSyncContentView());
                    viewGroup.setLayoutParams(layoutParams);
                }
            }
        }
    }

    public final int o(ViewGroup viewGroup) {
        if (viewGroup != null) {
            return viewGroup.getHeight();
        }
        return getPaddingTop() + getPaddingBottom() + 0;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k(getCurrentSyncStateInfo());
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m(this.n);
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        boolean z3;
        boolean z4;
        COUIDefaultTopTipsView cOUIDefaultTopTipsView;
        if (getSkipMeasureLayoutHelper().m) {
            gu9 skipMeasureLayoutHelper = getSkipMeasureLayoutHelper();
            int i8 = i4 - skipMeasureLayoutHelper.i;
            skipMeasureLayoutHelper.i = i4;
            gu9.a(i8, skipMeasureLayoutHelper.b);
            gu9.a(i8, skipMeasureLayoutHelper.c);
            gu9.a(i8, skipMeasureLayoutHelper.d);
            View view = skipMeasureLayoutHelper.f;
            if (view != null) {
                view.offsetLeftAndRight(i8);
            }
            View view2 = skipMeasureLayoutHelper.g;
            if (view2 != null) {
                view2.offsetLeftAndRight(i8);
            }
            View view3 = skipMeasureLayoutHelper.h;
            if (view3 != null) {
                view3.offsetLeftAndRight(i8);
            }
            View view4 = skipMeasureLayoutHelper.g;
            if (view4 != null) {
                i6 = view4.getLeft();
            } else {
                i6 = 0;
            }
            View view5 = skipMeasureLayoutHelper.e;
            if (view5 != null) {
                i7 = view5.getRight();
            } else {
                i7 = 0;
            }
            int i9 = i6 - i7;
            if (i9 >= 0 || i8 >= 0 || skipMeasureLayoutHelper.l) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!skipMeasureLayoutHelper.k || i8 <= 0 || i9 <= 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z3 || z4) {
                skipMeasureLayoutHelper.b(false);
                skipMeasureLayoutHelper.k = false;
                skipMeasureLayoutHelper.l = true;
                View view6 = skipMeasureLayoutHelper.d;
                if (view6 instanceof COUIDefaultTopTipsView) {
                    cOUIDefaultTopTipsView = (COUIDefaultTopTipsView) view6;
                } else {
                    cOUIDefaultTopTipsView = null;
                }
                if (cOUIDefaultTopTipsView != null) {
                    cOUIDefaultTopTipsView.setPositiveButton(null);
                    cOUIDefaultTopTipsView.setNegativeButton(null);
                    return;
                }
                return;
            }
            return;
        }
        super.onLayout(z2, i2, i3, i4, i5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        if (getSkipMeasureLayoutHelper().m) {
            setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
            return;
        }
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        gu9 skipMeasureLayoutHelper = getSkipMeasureLayoutHelper();
        boolean z2 = skipMeasureLayoutHelper.j;
        skipMeasureLayoutHelper.j = false;
        if (z2 || !((i4 = this.t) == size || i4 == 0)) {
            post(new ski(this, 6));
        }
        this.t = size;
    }

    public final boolean p() {
        return this.v.getValue(this, y[0]).booleanValue();
    }

    public final boolean q() {
        return getSkipMeasureLayoutHelper().m;
    }

    public final void r() {
        boolean z2;
        ViewGroup viewGroup;
        View childAt;
        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new p(this));
        if (this.i != null) {
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 != null) {
                removeView(viewGroup2);
                if (viewGroup2.getChildCount() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    viewGroup = viewGroup2;
                } else {
                    viewGroup = null;
                }
                if (!(viewGroup == null || (childAt = viewGroup.getChildAt(0)) == null)) {
                    Intrinsics.checkNotNull(childAt);
                    viewGroup2.removeView(childAt);
                    f(childAt);
                }
            }
            FrameLayout frameLayout = this.i;
            if (frameLayout != null) {
                frameLayout.setAlpha(1.0f);
            }
            this.h = this.i;
            this.i = null;
            SyncStateInfo syncStateInfo = this.f;
            if (syncStateInfo != null) {
                kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, q.INSTANCE);
                k(syncStateInfo);
            }
        }
    }

    public final void s(int i2) {
        int i3;
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            int i4 = this.j;
            if (bi8.X()) {
                kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new r(i4, this, i2, viewGroup));
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                Intrinsics.checkNotNull(layoutParams);
                boolean z2 = true;
                if (i2 >= 1 && i4 > 0 && (i3 = layoutParams.height) > 0 && i3 <= i4) {
                    int coerceAtLeast = RangesKt.coerceAtLeast(i3 - i2, 0);
                    layoutParams.height = coerceAtLeast;
                    int coerceAtMost = RangesKt.coerceAtMost(coerceAtLeast, i4);
                    layoutParams.height = coerceAtMost;
                    float f2 = ((float) coerceAtMost) / ((float) i4);
                    x.getClass();
                    float interpolation = z.getValue().getInterpolation(f2);
                    viewGroup.setAlpha(RangesKt.coerceIn(interpolation, 0.0f, 1.0f));
                    if (layoutParams.height >= i4) {
                        z2 = false;
                    }
                    viewGroup.setClipToOutline(z2);
                    if (bi8.X()) {
                        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new s(layoutParams, f2, interpolation, viewGroup));
                    }
                    v(this.j, getSyncContentView());
                    viewGroup.setLayoutParams(layoutParams);
                }
            }
        }
    }

    public final void setCloudShowOnTop(boolean z2) {
        this.u = z2;
    }

    public final void setEmptyPageMode(boolean z2) {
        this.v.setValue(this, y[0], Boolean.valueOf(z2));
    }

    public final void setNewSyncViewHeight(int i2) {
        this.j = i2;
    }

    public final void setOnSyncViewChangeListener(d dVar) {
        this.m = dVar;
    }

    public final void setShowCloudGuide(boolean z2) {
        this.o = z2;
    }

    public final void setSkipMeasureAndLayout(boolean z2) {
        getSkipMeasureLayoutHelper().b(z2);
    }

    public final void t(int i2) {
        FrameLayout frameLayout = this.i;
        if (frameLayout != null) {
            if (this.j == 0) {
                this.j = o(frameLayout);
            }
            kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new v(this, i2));
            v(this.j, getSyncContentView());
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams == null) {
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, i2));
            } else if (layoutParams.height != i2) {
                layoutParams.height = i2;
                frameLayout.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u() {
        /*
        // Method dump skipped, instructions count: 543
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.u():void");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimeLineHeaderCloudSyncTipsContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimeLineHeaderCloudSyncTipsContainer(Context context, AttributeSet attributeSet, @AttrRes int i2) {
        this(context, attributeSet, i2, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TimeLineHeaderCloudSyncTipsContainer(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
            com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$l r3 = new com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$l
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.q = r3
            com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$k r3 = new com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$k
            r3.<init>(r2)
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r3)
            r1.r = r2
            kotlin.properties.Delegates r2 = kotlin.properties.Delegates.INSTANCE
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$u r3 = new com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$u
            r3.<init>(r2, r1)
            r1.v = r3
            com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$t r2 = new com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer$t
            r2.<init>(r1)
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2)
            r1.w = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
