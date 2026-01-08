package com.oplus.gallery.timelinepage;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.bda;
import com.oplus.aiunit.vision.eao;
import com.oplus.aiunit.vision.efm;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.idm;
import com.oplus.aiunit.vision.jem;
import com.oplus.aiunit.vision.kem;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mfm;
import com.oplus.aiunit.vision.okl;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.basebiz.sidepane.ForegroundViewsVisibilityAdjuster;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import com.oplus.gallery.timelinepage.header.TimelineHeaderLayout;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ TimelineTabFragment this$0;

    /* compiled from: TimelineTabFragment.kt */
    /* renamed from: com.oplus.gallery.timelinepage.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C1023a implements okl {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineTabFragment f15587a;

        public C1023a(TimelineTabFragment timelineTabFragment) {
            this.f15587a = timelineTabFragment;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0041, code lost:
            if (r0 == false) goto L_0x0043;
         */
        @Override // com.oplus.aiunit.vision.okl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(java.lang.String r7, java.lang.String r8) {
            /*
                r6 = this;
                java.lang.String r0 = "fromType"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                java.lang.String r1 = "toType"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
                boolean r2 = com.oplus.aiunit.vision.idm.q(r7, r8)
                r3 = 0
                com.oplus.gallery.timelinepage.TimelineTabFragment r6 = r6.f15587a
                if (r2 == 0) goto L_0x0043
                com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r2 = r6.Q3()
                r2.getClass()
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
                kotlin.Lazy r0 = com.oplus.aiunit.vision.bbm.f2297a
                java.lang.String r0 = "MONTH"
                java.lang.String r1 = "YEAR"
                java.lang.String r2 = "DAY_LESS_COL"
                java.lang.String r4 = "DAY"
                java.lang.String r5 = "DAY_MORE_COL"
                java.lang.String[] r0 = new java.lang.String[]{r2, r4, r5, r0, r1}
                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                int r1 = r0.indexOf(r7)
                int r0 = r0.indexOf(r8)
                if (r1 >= r0) goto L_0x0040
                r0 = 1
                goto L_0x0041
            L_0x0040:
                r0 = r3
            L_0x0041:
                if (r0 != 0) goto L_0x0049
            L_0x0043:
                boolean r7 = com.oplus.aiunit.vision.idm.q(r7, r8)
                if (r7 != 0) goto L_0x004d
            L_0x0049:
                r7 = 7
                com.oplus.gallery.timelinepage.TimelineTabFragment.E4(r6, r3, r7)
            L_0x004d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.a.C1023a.a(java.lang.String, java.lang.String):void");
        }

        /* JADX WARNING: Removed duplicated region for block: B:29:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x007a  */
        @Override // com.oplus.aiunit.vision.okl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(java.lang.String r8, java.lang.String r9) {
            /*
            // Method dump skipped, instructions count: 257
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.a.C1023a.b(java.lang.String, java.lang.String):void");
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<String, String, Unit> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TimelineTabFragment timelineTabFragment) {
            super(2);
            this.this$0 = timelineTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke(str, str2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "oldType");
            Intrinsics.checkNotNullParameter(str2, "newType");
            TimelineTabFragment timelineTabFragment = this.this$0;
            int i = TimelineTabFragment.W1;
            if (timelineTabFragment.R4()) {
                this.this$0.O4();
            }
            if (ArraysKt.contains((String[]) this.this$0.c1.getValue(), str2)) {
                this.this$0.J1 = str2;
            }
            this.this$0.getClass();
            String M4 = TimelineTabFragment.M4(str);
            this.this$0.getClass();
            if (!Intrinsics.areEqual(M4, TimelineTabFragment.M4(str2))) {
                this.this$0.N1.a();
            }
            this.this$0.N1.b(TimelineTabFragment.M4(str2));
            if (Intrinsics.areEqual(str, "PICKED_DAY") || Intrinsics.areEqual(str2, "PICKED_DAY")) {
                this.this$0.H = false;
            }
            if (this.this$0.P4()) {
                TimelineTabFragment timelineTabFragment2 = this.this$0;
                TimelineFrameLayout timelineFrameLayout = timelineTabFragment2.i1;
                if (timelineFrameLayout != null) {
                    timelineFrameLayout.removeCallbacks(timelineTabFragment2.K1);
                }
                this.this$0.K1.run();
            } else {
                TimelineTabFragment timelineTabFragment3 = this.this$0;
                TimelineFrameLayout timelineFrameLayout2 = timelineTabFragment3.i1;
                if (timelineFrameLayout2 != null) {
                    timelineFrameLayout2.removeCallbacks(timelineTabFragment3.K1);
                }
                TimelineTabFragment timelineTabFragment4 = this.this$0;
                TimelineFrameLayout timelineFrameLayout3 = timelineTabFragment4.i1;
                if (timelineFrameLayout3 != null) {
                    TimelineFrameLayout.w(timelineFrameLayout3, true, true, 4);
                    timelineTabFragment4.F4();
                }
                this.this$0.J4().a();
                this.this$0.K4().a();
            }
            this.this$0.t4();
            if (!idm.q(str, str2)) {
                TimelineTabFragment.E4(this.this$0, false, 1);
            }
            this.this$0.a5();
            TimelineTabFragment timelineTabFragment5 = this.this$0;
            timelineTabFragment5.Y4(timelineTabFragment5.f3());
            TimelineViewModel Q3 = this.this$0.Q3();
            TimelineTabViewModel timelineTabViewModel = Q3 instanceof TimelineTabViewModel ? (TimelineTabViewModel) Q3 : null;
            if (timelineTabViewModel != null) {
                Intrinsics.checkNotNullParameter(str2, "type");
                if (!idm.p(str2)) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(timelineTabViewModel), Dispatchers.getIO(), null, new mfm(timelineTabViewModel, str2, null), 2, null);
                }
            }
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            TimelineTabFragment timelineTabFragment = this.this$0;
            int i = TimelineTabFragment.W1;
            timelineTabFragment.Y4(timelineTabFragment.H0);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<eao, Unit> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TimelineTabFragment timelineTabFragment) {
            super(1);
            this.this$0 = timelineTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(eao eao) {
            invoke(eao);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x00a9, code lost:
            if (r1.equals("DAY_LESS_COL") == false) goto L_0x011c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x00e0, code lost:
            if (r1.equals("DAY") != false) goto L_0x00ec;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e9, code lost:
            if (r1.equals("DAY_MORE_COL") == false) goto L_0x011c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ec, code lost:
            if (r4 == false) goto L_0x011c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ee, code lost:
            r1 = new java.util.ArrayList();
            r4 = r5.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00fd, code lost:
            if (r4.hasNext() == false) goto L_0x011b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ff, code lost:
            r5 = r4.next();
            r6 = (java.lang.String) r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x010a, code lost:
            if (kotlin.jvm.internal.Intrinsics.areEqual(r6, "YEAR") != false) goto L_0x0114;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x0110, code lost:
            if (kotlin.jvm.internal.Intrinsics.areEqual(r6, "MONTH") != false) goto L_0x0114;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x0112, code lost:
            r6 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x0114, code lost:
            r6 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x0115, code lost:
            if (r6 == false) goto L_0x00f9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x0117, code lost:
            r1.add(r5);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.eao r11) {
            /*
            // Method dump skipped, instructions count: 414
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.a.e.invoke(com.oplus.aiunit.vision.eao):void");
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.J1;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(TimelineTabFragment timelineTabFragment, View view) {
        super(0);
        this.this$0 = timelineTabFragment;
        this.$view = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        TimelineTabFragment timelineTabFragment = this.this$0;
        int i = TimelineTabFragment.W1;
        timelineTabFragment.getClass();
        FastScrollerButtonView fastScrollerButtonView = null;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new b(timelineTabFragment, null), 2, null);
        this.this$0.j1 = (TimelineHeaderLayout) this.$view.findViewById(R$id.timeline_header);
        this.this$0.i1 = (TimelineFrameLayout) this.$view.findViewById(R$id.timeline_frame_layout);
        TimelineTabFragment timelineTabFragment2 = this.this$0;
        TimelineHeaderLayout timelineHeaderLayout = timelineTabFragment2.j1;
        fma Z2 = timelineTabFragment2.Z2();
        if (Z2 != null) {
            if (!timelineTabFragment2.g3()) {
                Z2 = null;
            }
            if (Z2 != null) {
                ForegroundViewsVisibilityAdjuster foregroundViewsVisibilityAdjuster = new ForegroundViewsVisibilityAdjuster(timelineTabFragment2, Z2, jem.INSTANCE, new kem(timelineHeaderLayout, timelineTabFragment2));
                if (timelineHeaderLayout != null) {
                    foregroundViewsVisibilityAdjuster.v(timelineHeaderLayout);
                }
            }
        }
        if (this.this$0.P4()) {
            TimelineTabFragment timelineTabFragment3 = this.this$0;
            TimelineFrameLayout timelineFrameLayout = timelineTabFragment3.i1;
            if (timelineFrameLayout != null) {
                timelineFrameLayout.removeCallbacks(timelineTabFragment3.K1);
            }
            this.this$0.K1.run();
        } else {
            TimelineTabFragment timelineTabFragment4 = this.this$0;
            TimelineHeaderLayout timelineHeaderLayout2 = timelineTabFragment4.j1;
            if (timelineHeaderLayout2 != null) {
                FragmentActivity activity = timelineTabFragment4.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                boolean z = baseActivity != null ? baseActivity.c : false;
                TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = timelineHeaderLayout2.f15597a;
                if (timeLineHeaderCloudSyncTipsContainer != null) {
                    timeLineHeaderCloudSyncTipsContainer.setShowCloudGuide(z);
                }
                SyncStateInfo syncStateInfo = timelineTabFragment4.P1;
                TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer2 = timelineHeaderLayout2.f15597a;
                if (timeLineHeaderCloudSyncTipsContainer2 != null) {
                    timeLineHeaderCloudSyncTipsContainer2.k(syncStateInfo);
                }
            }
        }
        TimelineTabFragment timelineTabFragment5 = this.this$0;
        TimelineFrameLayout timelineFrameLayout2 = timelineTabFragment5.i1;
        if (timelineFrameLayout2 != null) {
            fastScrollerButtonView = (FastScrollerButtonView) timelineFrameLayout2.findViewById(R$id.timeline_fast_scroller);
        }
        timelineTabFragment5.j0 = fastScrollerButtonView;
        TimelineTabFragment timelineTabFragment6 = this.this$0;
        TimelineFrameLayout timelineFrameLayout3 = timelineTabFragment6.i1;
        if (timelineFrameLayout3 != null) {
            timelineFrameLayout3.setOnScrollerStateChangeListener(timelineTabFragment6.S1);
        }
        TimelineTabFragment timelineTabFragment7 = this.this$0;
        boolean f3 = timelineTabFragment7.f3();
        if (timelineTabFragment7.P4()) {
            kg8.b("TimelineTabFragment", 3, "switchOrder. Picked presentation no need header skip.");
        } else {
            timelineTabFragment7.Y4(f3);
            timelineTabFragment7.F4();
        }
        this.this$0.P3().i(new C1023a(this.this$0));
        this.this$0.P3().setSwitchCallback(new b(this.this$0));
        this.this$0.P3().setOnElementClickListener(this.this$0);
        this.this$0.P3().g(new c(this.this$0));
        this.this$0.P3().setLayoutCompleteListener(new d(this.this$0));
        this.this$0.P3().setZoomConfigUpdater(new e(this.this$0));
        this.this$0.P3().setSyncScrollStrategy(new efm(this.this$0.Q3(), new f(this.this$0)));
        if (!this.this$0.f3()) {
            this.this$0.P3().I(0);
        }
        this.this$0.Q3().F.observeForever(this.this$0.M1);
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c implements TimelineView.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineTabFragment f15588a;

        public c(TimelineTabFragment timelineTabFragment) {
            this.f15588a = timelineTabFragment;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void b(int i) {
            boolean z;
            bda I4;
            int i2 = TimelineTabFragment.W1;
            TimelineTabFragment timelineTabFragment = this.f15588a;
            fma Z2 = timelineTabFragment.Z2();
            if (Z2 == null || Z2.h()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                timelineTabFragment.H = true;
            }
            if (!timelineTabFragment.P3().u() && (I4 = timelineTabFragment.I4()) != null) {
                I4.Z0(false);
            }
            if (!timelineTabFragment.P3().y() && !timelineTabFragment.P3().x()) {
                TimelineTabFragment.E4(timelineTabFragment, false, 7);
            }
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void c(int i, int i2) {
        }
    }
}
