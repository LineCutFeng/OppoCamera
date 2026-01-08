package com.oplus.gallery.timelinepage.childview;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.oplus.aiunit.vision.hbm;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.w2n;
import com.oplus.aiunit.vision.zln;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$integer;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.timelinepage.R$id;
import com.oplus.gallery.timelinepage.R$layout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.apache.commons.codec.language.Soundex;

/* compiled from: TimelineEmptyView.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010$\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8FX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001d\u0010\u001e¨\u0006'"}, d2 = {"Lcom/oplus/gallery/timelinepage/childview/TimelineEmptyView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "visibility", "", "setVisibility", "Landroid/view/ViewGroup;", "e", "Lkotlin/Lazy;", "getMediaProviderUpgradeContainer", "()Landroid/view/ViewGroup;", "mediaProviderUpgradeContainer", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "f", "getMediaUpgradeProgressBar", "()Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "mediaUpgradeProgressBar", "Landroid/widget/FrameLayout;", "g", "getFragmentContainer", "()Landroid/widget/FrameLayout;", "fragmentContainer", "Landroid/widget/TextView;", "h", "getEmptyTextView", "()Landroid/widget/TextView;", "emptyTextView", "Lcom/coui/appcompat/emptyview/COUIEmptyStateView;", "i", "getEmptyPageView", "()Lcom/coui/appcompat/emptyview/COUIEmptyStateView;", "emptyPageView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineEmptyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineEmptyView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineEmptyView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,472:1\n315#2:473\n329#2,4:474\n316#2:478\n302#2:487\n51#3,8:479\n*S KotlinDebug\n*F\n+ 1 TimelineEmptyView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineEmptyView\n*L\n266#1:473\n266#1:474,4\n266#1:478\n394#1:487\n336#1:479,8\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineEmptyView extends ConstraintLayout {
    public static final Uri t = Uri.parse("content://media/external/upgrade_status");

    /* renamed from: a  reason: collision with root package name */
    public boolean f15589a;
    public int b;
    public int c;
    public final PreferenceViewTipFragment d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public boolean j;
    public String k;
    public String l;
    public SyncStateInfo m;
    public boolean n;
    public int o;
    public float p;
    public final g q;
    public final hbm r;
    public final j s;

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $bottom;
        final /* synthetic */ int $left;
        final /* synthetic */ int $oldBottom;
        final /* synthetic */ int $oldLeft;
        final /* synthetic */ int $oldRight;
        final /* synthetic */ int $oldTop;
        final /* synthetic */ int $right;
        final /* synthetic */ int $top;
        final /* synthetic */ TimelineEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, TimelineEmptyView timelineEmptyView) {
            super(0);
            this.$oldLeft = i;
            this.$oldTop = i2;
            this.$oldRight = i3;
            this.$oldBottom = i4;
            this.$left = i5;
            this.$top = i6;
            this.$right = i7;
            this.$bottom = i8;
            this.this$0 = timelineEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "adjustPaddingListener old:(" + this.$oldLeft + ", " + this.$oldTop + Soundex.SILENT_MARKER + this.$oldRight + ", " + this.$oldBottom + ") new:(" + this.$left + ", " + this.$top + Soundex.SILENT_MARKER + this.$right + ", " + this.$bottom + ") lastWidth:" + this.this$0.o;
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ SyncStateInfo $stateInfo;
        final /* synthetic */ TimelineEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SyncStateInfo syncStateInfo, TimelineEmptyView timelineEmptyView) {
            super(0);
            this.$stateInfo = syncStateInfo;
            this.this$0 = timelineEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[applySyncStateInfo] isSyncing: " + this.$stateInfo.e() + " shouldShowCloudSyncLoading: " + this.this$0.j;
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    @DebugMetadata(c = "com.oplus.gallery.timelinepage.childview.TimelineEmptyView$checkStatus$1", f = "TimelineEmptyView.kt", i = {1, 2, 2}, l = {EventType.SCENE_MODE_FILE_UPLOAD, 226, 227}, m = "invokeSuspend", n = {"upgradeStatus", "upgradeStatus", "showCloudItem"}, s = {"I$0", "I$0", "Z$0"})
    @SourceDebugExtension({"SMAP\nTimelineEmptyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineEmptyView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineEmptyView$checkStatus$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,472:1\n1#2:473\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        boolean Z$0;
        int label;
        final /* synthetic */ TimelineEmptyView this$0;

        /* compiled from: TimelineEmptyView.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $upgradeStatus;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$upgradeStatus = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "checkStatus. upgradeStatus=" + this.$upgradeStatus;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TimelineEmptyView timelineEmptyView, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = timelineEmptyView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:42:0x0138 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x0139  */
        /* JADX WARNING: Removed duplicated region for block: B:60:0x0176  */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x01ab  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
            // Method dump skipped, instructions count: 446
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.childview.TimelineEmptyView.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<COUIEmptyStateView> {
        final /* synthetic */ TimelineEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TimelineEmptyView timelineEmptyView) {
            super(0);
            this.this$0 = timelineEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIEmptyStateView invoke() {
            return (COUIEmptyStateView) this.this$0.findViewById(R$id.empty_view);
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<TextView> {
        final /* synthetic */ TimelineEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TimelineEmptyView timelineEmptyView) {
            super(0);
            this.this$0 = timelineEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(com.oplus.gallery.basebiz.R$id.empty_view_title);
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<FrameLayout> {
        final /* synthetic */ TimelineEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimelineEmptyView timelineEmptyView) {
            super(0);
            this.this$0 = timelineEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.fragment_function_container);
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineEmptyView f15590a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TimelineEmptyView timelineEmptyView, Looper looper) {
            super(looper);
            this.f15590a = timelineEmptyView;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
            if (r4 == true) goto L_0x002a;
         */
        @Override // android.os.Handler
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void handleMessage(android.os.Message r6) {
            /*
                r5 = this;
                java.lang.String r0 = "msg"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                int r6 = r6.what
                r0 = 3
                r1 = 100
                if (r6 != r1) goto L_0x0036
                com.oplus.gallery.timelinepage.childview.TimelineEmptyView r6 = r5.f15590a
                int r2 = r6.c
                r3 = 1
                int r2 = r2 + r3
                r6.c = r2
                r6.f()
                r2 = 0
                com.oplus.gallery.timelinepage.childview.PreferenceViewTipFragment r4 = r6.d
                if (r4 == 0) goto L_0x0029
                com.coui.appcompat.preference.COUIPreference r4 = r4.d
                if (r4 == 0) goto L_0x0025
                boolean r4 = r4.isVisible()
                goto L_0x0026
            L_0x0025:
                r4 = r2
            L_0x0026:
                if (r4 != r3) goto L_0x0029
                goto L_0x002a
            L_0x0029:
                r3 = r2
            L_0x002a:
                if (r3 == 0) goto L_0x003e
                int r6 = r6.c
                if (r6 >= r0) goto L_0x003e
                r2 = 200(0xc8, double:9.9E-322)
                r5.sendEmptyMessageDelayed(r1, r2)
                goto L_0x003e
            L_0x0036:
                r5 = 0
                java.lang.String r6 = "TimelineEmptyView"
                java.lang.String r1 = "invalid msg"
                com.oplus.aiunit.vision.kg8.l(r6, r0, r1, r5)
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.childview.TimelineEmptyView.g.handleMessage(android.os.Message):void");
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ TimelineEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(TimelineEmptyView timelineEmptyView) {
            super(0);
            this.this$0 = timelineEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            return (ViewGroup) this.this$0.findViewById(R$id.media_provider_upgrade_container);
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<COUIHorizontalProgressBar> {
        final /* synthetic */ TimelineEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TimelineEmptyView timelineEmptyView) {
            super(0);
            this.this$0 = timelineEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIHorizontalProgressBar invoke() {
            return (COUIHorizontalProgressBar) this.this$0.findViewById(R$id.media_upgrade_progress_bar);
        }
    }

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineEmptyView f15591a;

        public j(TimelineEmptyView timelineEmptyView) {
            this.f15591a = timelineEmptyView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TimelineEmptyView timelineEmptyView = this.f15591a;
            float f = timelineEmptyView.p;
            if (f < 99.0f) {
                timelineEmptyView.p = kw5.a((float) 100, f, 0.01f, f);
                timelineEmptyView.getMediaUpgradeProgressBar().setProgress((int) timelineEmptyView.p);
                timelineEmptyView.postDelayed(this, 200);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineEmptyView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final TextView getEmptyTextView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* access modifiers changed from: private */
    public final FrameLayout getFragmentContainer() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    /* access modifiers changed from: private */
    public final ViewGroup getMediaProviderUpgradeContainer() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    /* access modifiers changed from: private */
    public final COUIHorizontalProgressBar getMediaUpgradeProgressBar() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIHorizontalProgressBar) value;
    }

    public final void d(int i2) {
        int i3;
        int i4;
        if (i2 <= 0) {
            i2 = getContext().getResources().getDisplayMetrics().widthPixels;
        }
        float f2 = (float) i2;
        float dimension = getResources().getDimension(R$dimen.main_timeline_grid_model_edge);
        float dimension2 = getResources().getDimension(R$dimen.main_timeline_grid_model_gap);
        Resources resources = getContext().getResources();
        int i5 = com.oplus.gallery.timelinepage.R$dimen.common_middle_screen_width;
        if (i2 < resources.getDimensionPixelSize(i5)) {
            i3 = getResources().getInteger(R$integer.main_timeline_grid_model_col_count);
        } else if (i2 < getContext().getResources().getDimensionPixelSize(com.oplus.gallery.timelinepage.R$dimen.common_large_screen_width)) {
            i3 = getResources().getInteger(R$integer.main_timeline_grid_model_col_count_fold);
        } else {
            i3 = getResources().getInteger(R$integer.main_timeline_grid_model_col_count_tablet);
        }
        if (i2 < getContext().getResources().getDimensionPixelSize(i5)) {
            i4 = getResources().getInteger(R$integer.main_timeline_grid_model_empty_view_require_col_count);
        } else if (i2 < getContext().getResources().getDimensionPixelSize(com.oplus.gallery.timelinepage.R$dimen.common_large_screen_width)) {
            i4 = getResources().getInteger(R$integer.main_timeline_grid_model_empty_view_require_col_count_fold);
        } else {
            i4 = getResources().getInteger(R$integer.main_timeline_grid_model_empty_view_require_col_count_tablet);
        }
        int b2 = (int) w2n.b(f2, dimension, dimension2, i3, i4);
        FrameLayout fragmentContainer = getFragmentContainer();
        ViewGroup.LayoutParams layoutParams = fragmentContainer.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = b2;
            fragmentContainer.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r0 == true) goto L_0x0038;
     */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.gallery.business_lib.cloudsync.SyncStateInfo r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return
        L_0x0003:
            boolean r0 = r5.n
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0015
            boolean r0 = r5.f15589a
            if (r0 != 0) goto L_0x0015
            int r0 = r5.getVisibility()
            if (r0 != 0) goto L_0x0015
            r0 = r1
            goto L_0x0016
        L_0x0015:
            r0 = r2
        L_0x0016:
            if (r0 == 0) goto L_0x0079
            r0 = 0
            r5.m = r0
            com.oplus.gallery.timelinepage.childview.TimelineEmptyView$b r0 = new com.oplus.gallery.timelinepage.childview.TimelineEmptyView$b
            r0.<init>(r6, r5)
            java.lang.String r3 = "TimelineEmptyView"
            r4 = 5
            com.oplus.aiunit.vision.kg8.c(r3, r4, r0)
            com.oplus.gallery.timelinepage.childview.PreferenceViewTipFragment r0 = r5.d
            if (r0 == 0) goto L_0x0037
            com.coui.appcompat.preference.COUIPreference r0 = r0.d
            if (r0 == 0) goto L_0x0033
            boolean r0 = r0.isVisible()
            goto L_0x0034
        L_0x0033:
            r0 = r2
        L_0x0034:
            if (r0 != r1) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r1 = r2
        L_0x0038:
            if (r1 == 0) goto L_0x003d
            r5.f()
        L_0x003d:
            boolean r0 = r6.e()
            boolean r1 = r5.j
            if (r0 == r1) goto L_0x007b
            com.oplus.gallery.business_lib.api.ICloudSyncProxyDM r0 = com.oplus.aiunit.vision.e01.c()
            java.lang.Boolean r0 = r0.E0()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L_0x0058
            java.lang.String r0 = r6.f13551a
            goto L_0x0062
        L_0x0058:
            android.content.Context r0 = r5.getContext()
            int r1 = com.oplus.gallery.basebiz.R$string.base_syncing_from_cloud
            java.lang.String r0 = r0.getString(r1)
        L_0x0062:
            r5.k = r0
            boolean r6 = r6.e()
            r5.j = r6
            r5.c = r2
            com.oplus.gallery.timelinepage.childview.TimelineEmptyView$g r5 = r5.q
            r6 = 100
            r5.removeMessages(r6)
            r0 = 200(0xc8, double:9.9E-322)
            r5.sendEmptyMessageDelayed(r6, r0)
            goto L_0x007b
        L_0x0079:
            r5.m = r6
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.childview.TimelineEmptyView.e(com.oplus.gallery.business_lib.cloudsync.SyncStateInfo):void");
    }

    public final void f() {
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, tfj.f10336a, null, new c(this, null), 2, null);
        }
    }

    public final void g(int i2) {
        boolean z;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.main_timeline_empty_view_function_container_bottom_margin) + i2;
        boolean z2 = true;
        if (getFragmentContainer().getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (getMediaProviderUpgradeContainer().getVisibility() != 8) {
                z2 = false;
            }
            if (z2) {
                zln.p(getEmptyPageView(), 0, 0, 0, dimensionPixelSize, 7);
                return;
            }
        }
        zln.p(getFragmentContainer(), 0, 0, 0, dimensionPixelSize, 7);
    }

    public final COUIEmptyStateView getEmptyPageView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIEmptyStateView) value;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x003b
            com.oplus.gallery.timelinepage.childview.PreferenceViewTipFragment r1 = r5.d     // Catch: all -> 0x003b
            if (r1 == 0) goto L_0x0035
            android.content.Context r2 = r5.getContext()     // Catch: all -> 0x003b
            boolean r3 = r2 instanceof androidx.appcompat.app.AppCompatActivity     // Catch: all -> 0x003b
            if (r3 == 0) goto L_0x0015
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2     // Catch: all -> 0x003b
            goto L_0x0016
        L_0x0015:
            r2 = r0
        L_0x0016:
            if (r2 == 0) goto L_0x0035
            androidx.fragment.app.FragmentManager r2 = r2.getSupportFragmentManager()     // Catch: all -> 0x003b
            if (r2 == 0) goto L_0x0035
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: all -> 0x003b
            androidx.fragment.app.FragmentTransaction r2 = r2.beginTransaction()     // Catch: all -> 0x003b
            java.lang.String r3 = "beginTransaction()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: all -> 0x003b
            int r3 = com.oplus.gallery.timelinepage.R$id.fragment_function_container     // Catch: all -> 0x003b
            r2.replace(r3, r1)     // Catch: all -> 0x003b
            r2.commitNowAllowingStateLoss()     // Catch: all -> 0x003b
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x003b
            goto L_0x0036
        L_0x0035:
            r1 = r0
        L_0x0036:
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x003b
            goto L_0x0046
        L_0x003b:
            r1 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x0046:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x0054
            java.lang.String r2 = "onLayout replace error"
            java.lang.String r3 = "TimelineEmptyView"
            r4 = 3
            com.oplus.aiunit.vision.kg8.l(r3, r4, r2, r1)
        L_0x0054:
            android.view.ViewParent r1 = r5.getParent()
            boolean r2 = r1 instanceof android.view.View
            if (r2 == 0) goto L_0x005f
            r0 = r1
            android.view.View r0 = (android.view.View) r0
        L_0x005f:
            if (r0 == 0) goto L_0x0066
            com.oplus.aiunit.vision.hbm r1 = r5.r
            r0.addOnLayoutChangeListener(r1)
        L_0x0066:
            boolean r0 = r5.f15589a
            if (r0 == 0) goto L_0x0072
            r0 = 0
            r5.f15589a = r0
            com.oplus.gallery.business_lib.cloudsync.SyncStateInfo r0 = r5.m
            r5.e(r0)
        L_0x0072:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.childview.TimelineEmptyView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View view;
        super.onDetachedFromWindow();
        ViewParent parent = getParent();
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (view != null) {
            view.removeOnLayoutChangeListener(this.r);
        }
        this.f15589a = true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        Intrinsics.checkNotNullParameter(view, "changedView");
        super.onVisibilityChanged(view, i2);
        if (Intrinsics.areEqual(view, this)) {
            e(this.m);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            this.c = 0;
            g gVar = this.q;
            gVar.removeMessages(100);
            gVar.sendEmptyMessageDelayed(100, 200);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (getVisibility() == 8 && i2 == 0) {
            getEmptyPageView().playAnimation();
        }
        if (getVisibility() == 0 && i2 == 8) {
            this.j = false;
        }
        super.setVisibility(i2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TimelineEmptyView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineEmptyView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.e = LazyKt.lazy(new h(this));
        this.f = LazyKt.lazy(new i(this));
        this.g = LazyKt.lazy(new f(this));
        this.h = LazyKt.lazy(new e(this));
        this.i = LazyKt.lazy(new d(this));
        this.l = "NONE";
        this.p = r8j.c(context, "pref_component", "upgrade_progress", 0.0f);
        this.q = new g(this, Looper.getMainLooper());
        this.r = new hbm(this);
        LayoutInflater.from(context).inflate(R$layout.timeline_empty_view_layout, (ViewGroup) this, true);
        this.d = new PreferenceViewTipFragment();
        d(0);
        getEmptyTextView().setTextDirection(2);
        this.s = new j(this);
    }
}
