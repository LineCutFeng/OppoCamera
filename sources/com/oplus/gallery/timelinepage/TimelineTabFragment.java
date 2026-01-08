package com.oplus.gallery.timelinepage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.icu.text.DateFormat;
import android.os.Bundle;
import android.text.format.DateUtils;
import android.util.LogPrinter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.coui.component.responsiveui.window.WindowHeightSizeClass;
import com.meicam.sdk.NvsCaptureSceneInfo;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.adm;
import com.oplus.aiunit.vision.afm;
import com.oplus.aiunit.vision.aza;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.bda;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bfm;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cem;
import com.oplus.aiunit.vision.cfm;
import com.oplus.aiunit.vision.cia;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.cph;
import com.oplus.aiunit.vision.cz2;
import com.oplus.aiunit.vision.dae;
import com.oplus.aiunit.vision.dem;
import com.oplus.aiunit.vision.e7c;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.ebm;
import com.oplus.aiunit.vision.eem;
import com.oplus.aiunit.vision.f6h;
import com.oplus.aiunit.vision.fbm;
import com.oplus.aiunit.vision.frl;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.gbm;
import com.oplus.aiunit.vision.glb;
import com.oplus.aiunit.vision.hem;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.idm;
import com.oplus.aiunit.vision.iem;
import com.oplus.aiunit.vision.ijl;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.ixj;
import com.oplus.aiunit.vision.jid;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kid;
import com.oplus.aiunit.vision.lem;
import com.oplus.aiunit.vision.lz7;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ncm;
import com.oplus.aiunit.vision.nda;
import com.oplus.aiunit.vision.nln;
import com.oplus.aiunit.vision.noa;
import com.oplus.aiunit.vision.o5h;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pfm;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.q31;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.r67;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.rcm;
import com.oplus.aiunit.vision.rfm;
import com.oplus.aiunit.vision.svk;
import com.oplus.aiunit.vision.sx1;
import com.oplus.aiunit.vision.tbi;
import com.oplus.aiunit.vision.tdm;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tj8;
import com.oplus.aiunit.vision.tpg;
import com.oplus.aiunit.vision.tri;
import com.oplus.aiunit.vision.u65;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.vdm;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wfm;
import com.oplus.aiunit.vision.x63;
import com.oplus.aiunit.vision.xdm;
import com.oplus.aiunit.vision.xem;
import com.oplus.aiunit.vision.xfm;
import com.oplus.aiunit.vision.xna;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ybm;
import com.oplus.aiunit.vision.yem;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.yt4;
import com.oplus.aiunit.vision.z6h;
import com.oplus.aiunit.vision.zcm;
import com.oplus.aiunit.vision.zem;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.uikit.toolbar.OverflowMenuItem;
import com.oplus.gallery.basebiz.widget.AnchorFrameLayout;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.basebiz.widget.MainTabToolbar;
import com.oplus.gallery.basebiz.widget.MultiLayerImageView;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.view.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import com.oplus.gallery.business_lib.ui.menu.FilterMenuHelper;
import com.oplus.gallery.business_lib.util.FastScrollerMessageFormater;
import com.oplus.gallery.business_lib.util.draganddrop.DropAlbumManager;
import com.oplus.gallery.foundation.ui.R$integer;
import com.oplus.gallery.foundation.uikit.lifecycle.LocalBroadcastRegister;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import com.oplus.gallery.timelinepage.childview.TimelineEmptyView;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import com.oplus.gallery.timelinepage.header.TimelineHeaderLayout;
import com.oplus.gallery.timelinepage.presentation.PickedDayPresentation;
import com.oplus.gallery.timelinepage.slotcarouse.SlotCarouselView;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TimelineTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\t\nB\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/timelinepage/TimelineTabFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment;", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$j;", "Lcom/oplus/aiunit/vision/xna;", "Lcom/oplus/aiunit/vision/nda;", "Lcom/oplus/aiunit/vision/noa;", "Lcom/oplus/aiunit/vision/dae;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineTabFragment.kt\ncom/oplus/gallery/timelinepage/TimelineTabFragment\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BlurButtonWrapperView.kt\ncom/oplus/gallery/basebiz/widget/BlurButtonWrapperView\n*L\n1#1,2363:1\n62#2,4:2364\n1855#3,2:2368\n1855#3,2:2370\n1855#3,2:2373\n1549#3:2378\n1620#3,3:2379\n1855#3,2:2382\n1549#3:2384\n1620#3,3:2385\n1#4:2372\n77#5,3:2375\n77#5,3:2388\n*S KotlinDebug\n*F\n+ 1 TimelineTabFragment.kt\ncom/oplus/gallery/timelinepage/TimelineTabFragment\n*L\n495#1:2364,4\n602#1:2368,2\n623#1:2370,2\n1022#1:2373,2\n1443#1:2378\n1443#1:2379,3\n1924#1:2382,2\n1936#1:2384\n1936#1:2385,3\n1370#1:2375,3\n2251#1:2388,3\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineTabFragment extends BaseTimeNodeFragment implements TimelineView.j, xna, nda, noa, dae {
    public static final /* synthetic */ int W1 = 0;
    public boolean B1;
    public volatile SyncStateInfo P1;
    public int h1;
    public TimelineFrameLayout i1;
    public TimelineHeaderLayout j1;
    public ViewStub k1;
    public TimelineEmptyView l1;
    public SlotCarouselView n1;
    public svk o1;
    public int x1;
    public COUIPopupListWindow y1;
    public final String S0 = "timeline_fragment";
    public final boolean T0 = true;
    public final boolean U0 = true;
    public final Lazy V0 = LazyKt.lazy(new p0(this));
    public final Lazy W0 = LazyKt.lazy(new f(this));
    public final Lazy X0 = LazyKt.lazy(new g(this));
    public final Lazy Y0 = LazyKt.lazy(new u(this));
    public final Lazy Z0 = LazyKt.lazy(new v(this));
    public final Lazy a1 = LazyKt.lazy(new c(this));
    public final Lazy b1 = LazyKt.lazy(j0.INSTANCE);
    public final Lazy c1 = LazyKt.lazy(x.INSTANCE);
    public final Lazy d1 = LazyKt.lazy(s0.INSTANCE);
    public final Lazy e1 = LazyKt.lazy(new l(this));
    public final Lazy f1 = LazyKt.lazy(new m(this));
    public final Lazy g1 = LazyKt.lazy(new i0(this));
    public final ArrayList m1 = new ArrayList();
    public final Lazy p1 = LazyKt.lazy(new d(this));
    public final Lazy q1 = LazyKt.lazy(new e(this));
    public final Lazy r1 = LazyKt.lazy(new w(this));
    public boolean s1 = true;
    public final Lazy t1 = LazyKt.lazy(new j(this));
    public final Lazy u1 = LazyKt.lazy(p.INSTANCE);
    public int v1 = -1;
    public int w1 = -1;
    public final Lazy z1 = LazyKt.lazy(r.INSTANCE);
    public final Lazy A1 = LazyKt.lazy(q.INSTANCE);
    public boolean C1 = true;
    public final Lazy D1 = LazyKt.lazy(c0.INSTANCE);
    public final Lazy E1 = LazyKt.lazy(new a0(this));
    public final Lazy F1 = LazyKt.lazy(new z(this));
    public final Lazy G1 = LazyKt.lazy(new y(this));
    public final Lazy H1 = LazyKt.lazy(new l0(this));
    public final Lazy I1 = LazyKt.lazy(new k0(this));
    public String J1 = "DAY";
    public final tri K1 = new tri(this, 9);
    public final b0 L1 = new b0(this);
    public final tpg M1 = new tpg(this, 2);
    public final a N1 = new a();
    public final Lazy O1 = LazyKt.lazy(new i(this));
    public final o0 Q1 = new o0(this);
    public final h R1 = new h(this);
    public final k S1 = new k(this);
    public final Lazy T1 = LazyKt.lazy(new t(this));
    public final Lazy U1 = LazyKt.lazy(new r0(this));
    public final Lazy V1 = LazyKt.lazy(new q0(this));

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public long b;
        public boolean e;

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashSet f15579a = new LinkedHashSet();
        public String c = "";
        public String d = "";

        public final void a() {
            boolean z;
            if (this.b != 0) {
                if (this.c.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    String str = this.c;
                    String str2 = this.d;
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    int size = this.f15579a.size();
                    Intrinsics.checkNotNullParameter(str, "page");
                    Intrinsics.checkNotNullParameter(str2, "fromPage");
                    kg8.e("TimelineTrackHelper", "trackPickedPage. " + str + ", " + currentTimeMillis + ", " + size, null);
                    if (currentTimeMillis != 0) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new pfm(str, currentTimeMillis, size, str2, null), 3, null);
                    }
                    this.d = this.c;
                    this.c = "";
                }
            }
        }

        public final void b(String str) {
            Intrinsics.checkNotNullParameter(str, "pageType");
            this.c = str;
            this.f15579a.clear();
            this.b = System.currentTimeMillis();
            if (this.e) {
                this.e = false;
                this.d = "photo_page";
            }
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends Lambda implements Function0<a> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* compiled from: TimelineTabFragment.kt */
        /* loaded from: classes10.dex */
        public static final class a implements kid {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TimelineTabFragment f15580a;

            public a(TimelineTabFragment timelineTabFragment) {
                this.f15580a = timelineTabFragment;
            }

            @Override // com.oplus.aiunit.vision.kid
            public final Boolean a() {
                boolean z;
                TimelineTabFragment timelineTabFragment = this.f15580a;
                if (timelineTabFragment.V3() || timelineTabFragment.P3().w() || !ArraysKt.contains((String[]) timelineTabFragment.D1.getValue(), timelineTabFragment.P3().n.d.i.f4628a)) {
                    z = false;
                } else {
                    z = true;
                }
                return Boxing.boxBoolean(z);
            }

            @Override // com.oplus.aiunit.vision.kid
            public final int b() {
                return TimelineTabFragment.D4(this.f15580a);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f15581a;
        public final List<String> b;
        public final List<String> c;

        public b() {
            this(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f15581a, bVar.f15581a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + ra3.a(this.b, this.f15581a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ZoomPresentationScope(myPhotoZoomList=");
            sb.append(this.f15581a);
            sb.append(", pickedPhotoZoomList=");
            sb.append(this.b);
            sb.append(", selectionMyPhotoZoomList=");
            return irl.a(sb, this.c, ')');
        }

        public b(Object obj) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Intrinsics.checkNotNullParameter(arrayList, "myPhotoZoomList");
            Intrinsics.checkNotNullParameter(arrayList2, "pickedPhotoZoomList");
            Intrinsics.checkNotNullParameter(arrayList3, "selectionMyPhotoZoomList");
            this.f15581a = arrayList;
            this.b = arrayList2;
            this.c = arrayList3;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b0 implements tj8 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineTabFragment f15582a;

        /* compiled from: TimelineTabFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.timelinepage.TimelineTabFragment$networkStateListener$1$onStateChanged$1", f = "TimelineTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TimelineTabFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelineTabFragment timelineTabFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = timelineTabFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getClass();
                    TimelineViewModel Q3 = this.this$0.Q3();
                    TimelineViewModel.b bVar = TimelineViewModel.U;
                    Q3.h0(null);
                    this.this$0.J4().a();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b0(TimelineTabFragment timelineTabFragment) {
            this.f15582a = timelineTabFragment;
        }

        @Override // com.oplus.aiunit.vision.tj8
        public final void a(int i) {
            TimelineTabFragment timelineTabFragment = this.f15582a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(timelineTabFragment), tfj.i(Dispatchers.INSTANCE), null, new a(timelineTabFragment, null), 2, null);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Long> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf((long) this.this$0.getResources().getInteger(R$integer.duration_switch_no_follow));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends Lambda implements Function0<String[]> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return new String[]{"PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"};
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<ConstraintLayout> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConstraintLayout invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (ConstraintLayout) view.findViewById(R$id.bottomMenuBarContainer);
            }
            return null;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onCreatePresentations MultiViewSupported:");
            TimelineTabFragment timelineTabFragment = this.this$0;
            int i = TimelineTabFragment.W1;
            sb.append(timelineTabFragment.T4());
            sb.append(" SeniorPickedSupported:");
            sb.append(this.this$0.R4());
            sb.append(" isTimelineImmersiveSwitchSupported=");
            sb.append(this.this$0.M0);
            return sb.toString();
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<View> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            TimelineTabFragment timelineTabFragment = this.this$0;
            int i = TimelineTabFragment.W1;
            ConstraintLayout constraintLayout = (ConstraintLayout) timelineTabFragment.p1.getValue();
            if (constraintLayout != null) {
                return constraintLayout.findViewById(R$id.bottomMenuBlurLayer);
            }
            return null;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.timelinepage.TimelineTabFragment$onDataReloadFinish$1", f = "TimelineTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $type;
        int label;
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(TimelineTabFragment timelineTabFragment, String str, Continuation<? super e0> continuation) {
            super(2, continuation);
            this.this$0 = timelineTabFragment;
            this.$type = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e0(this.this$0, this.$type, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean V3 = this.this$0.V3();
                boolean z2 = true;
                boolean z3 = false;
                if (this.this$0.P3().x() || this.this$0.P3().y()) {
                    z = true;
                } else {
                    z = false;
                }
                if (Intrinsics.areEqual(this.$type, this.this$0.P3().l()) && (V3 || !z)) {
                    FilterMenuHelper filterMenuHelper = (FilterMenuHelper) this.this$0.f1.getValue();
                    if (filterMenuHelper != null) {
                        COUIPopupListWindow cOUIPopupListWindow = filterMenuHelper.f;
                        if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
                            z2 = false;
                        }
                        z3 = z2;
                    }
                    bda I4 = this.this$0.I4();
                    if (I4 != null) {
                        I4.b0(V3, this.this$0.Q4(), z3);
                    }
                    this.this$0.a5();
                }
                if (V3) {
                    this.this$0.U4(this.$type);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.common_bottom_navigation_menu_height));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        public static final f0 INSTANCE = new f0();

        public f0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMenuFastDoubleClick. ignore and return.";
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_segment_padding_vertical));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g0 extends Lambda implements Function0<Job> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* compiled from: TimelineTabFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.timelinepage.TimelineTabFragment$onResume$1$1", f = "TimelineTabFragment.kt", i = {}, l = {1249}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TimelineTabFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelineTabFragment timelineTabFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = timelineTabFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(500, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (this.this$0.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    TimelineTabFragment timelineTabFragment = this.this$0;
                    int i2 = TimelineTabFragment.W1;
                    com.oplus.gallery.business_lib.timeline.view.a aVar = (com.oplus.gallery.business_lib.timeline.view.a) timelineTabFragment.O1.getValue();
                    if (aVar != null) {
                        aVar.a(this.this$0.Q1);
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Job invoke() {
            TimelineTabFragment timelineTabFragment = this.this$0;
            int i = TimelineTabFragment.W1;
            bda I4 = timelineTabFragment.I4();
            if (I4 != null) {
                I4.h(this.this$0.P3().w());
            }
            this.this$0.J4().a();
            this.this$0.W4();
            this.this$0.V4();
            this.this$0.K4().a();
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            b0 b0Var = this.this$0.L1;
            Intrinsics.checkNotNullParameter(b0Var, "listener");
            vid.f11277a.addIfAbsent(b0Var);
            TemplateFragment.r3(this.this$0.m1);
            svk svk = this.this$0.o1;
            if (svk != null) {
                svk.f(false);
            }
            TimelineTabFragment timelineTabFragment2 = this.this$0;
            timelineTabFragment2.N1.b(TimelineTabFragment.M4(timelineTabFragment2.P3().l()));
            TimelineHeaderLayout timelineHeaderLayout = this.this$0.j1;
            if (timelineHeaderLayout != null) {
                timelineHeaderLayout.setSkipMeasureAndLayout(false);
            }
            return BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class h implements OnCloudSwitchListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineTabFragment f15583a;

        public h(TimelineTabFragment timelineTabFragment) {
            this.f15583a = timelineTabFragment;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener
        public final void a(OnCloudSwitchListener.SwitchType switchType, boolean z) {
            TimelineEmptyView timelineEmptyView;
            Intrinsics.checkNotNullParameter(switchType, "switchType");
            if (switchType == OnCloudSwitchListener.SwitchType.ALBUM_SYNC && (timelineEmptyView = this.f15583a.l1) != null) {
                timelineEmptyView.j = z;
                timelineEmptyView.c = 0;
                TimelineEmptyView.g gVar = timelineEmptyView.q;
                gVar.removeMessages(100);
                gVar.sendEmptyMessageDelayed(100, 200);
            }
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class h0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            TimelineEmptyView timelineEmptyView = this.this$0.l1;
            if (timelineEmptyView != null && !timelineEmptyView.n) {
                timelineEmptyView.n = true;
                timelineEmptyView.e(timelineEmptyView.m);
            }
            TimelineFrameLayout timelineFrameLayout = this.this$0.i1;
            if (timelineFrameLayout == null) {
                return null;
            }
            timelineFrameLayout.t();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    @SourceDebugExtension({"SMAP\nTimelineTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineTabFragment.kt\ncom/oplus/gallery/timelinepage/TimelineTabFragment$cloudSyncStateHelper$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2363:1\n1#2:2364\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<com.oplus.gallery.business_lib.timeline.view.a> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.business_lib.timeline.view.a invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return new com.oplus.gallery.business_lib.timeline.view.a(activity, 1);
            }
            return null;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    @SourceDebugExtension({"SMAP\nTimelineTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineTabFragment.kt\ncom/oplus/gallery/timelinepage/TimelineTabFragment$pickedSegmentButton$2\n+ 2 BlurButtonWrapperView.kt\ncom/oplus/gallery/basebiz/widget/BlurButtonWrapperView\n*L\n1#1,2363:1\n77#2,3:2364\n*S KotlinDebug\n*F\n+ 1 TimelineTabFragment.kt\ncom/oplus/gallery/timelinepage/TimelineTabFragment$pickedSegmentButton$2\n*L\n259#1:2364,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class i0 extends Lambda implements Function0<COUISegmentButtonLayout> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISegmentButtonLayout invoke() {
            BlurButtonWrapperView blurButtonWrapperView;
            FragmentActivity activity = this.this$0.getActivity();
            if (activity == null || (blurButtonWrapperView = (BlurButtonWrapperView) activity.findViewById(R$id.picked_segment_wrapper_view)) == null || !(blurButtonWrapperView.getButtonView() instanceof COUISegmentButtonLayout)) {
                return null;
            }
            View buttonView = blurButtonWrapperView.getButtonView();
            if (buttonView != null) {
                return (COUISegmentButtonLayout) buttonView;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.coui.appcompat.segmentbutton.COUISegmentButtonLayout");
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_timeline_common_addition_padding_bottom));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class j0 extends Lambda implements Function0<String[]> {
        public static final j0 INSTANCE = new j0();

        public j0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return new String[]{"PICKED_DAY", "PICKED_MONTH", "PICKED_YEAR"};
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class k implements TimelineFrameLayout.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineTabFragment f15584a;

        public k(TimelineTabFragment timelineTabFragment) {
            this.f15584a = timelineTabFragment;
        }

        @Override // com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.d
        public final void a() {
            this.f15584a.m4();
        }

        @Override // com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.d
        public final void b() {
            this.f15584a.o4();
        }

        @Override // com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.d
        public final void c(boolean z, boolean z2) {
            this.f15584a.n4(z, z2);
        }

        @Override // com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.d
        public final void d() {
            this.f15584a.B1 = false;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class k0 extends Lambda implements Function0<zcm> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final zcm invoke() {
            TimelineTabFragment timelineTabFragment = this.this$0;
            return new zcm(timelineTabFragment, (l0.a) timelineTabFragment.H1.getValue());
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<BlurButtonWrapperView> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlurButtonWrapperView invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return (BlurButtonWrapperView) activity.findViewById(R$id.filter_button_wrapper_view);
            }
            return null;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class l0 extends Lambda implements Function0<a> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* compiled from: TimelineTabFragment.kt */
        /* loaded from: classes10.dex */
        public static final class a implements tbi {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TimelineTabFragment f15585a;

            public a(TimelineTabFragment timelineTabFragment) {
                this.f15585a = timelineTabFragment;
            }

            @Override // com.oplus.aiunit.vision.tbi
            public final boolean a() {
                TimelineTabFragment timelineTabFragment = this.f15585a;
                if (timelineTabFragment.V3() || timelineTabFragment.P3().w() || timelineTabFragment.P4()) {
                    return false;
                }
                return true;
            }

            @Override // com.oplus.aiunit.vision.tbi
            public final int b() {
                return TimelineTabFragment.D4(this.f15585a);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<FilterMenuHelper> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FilterMenuHelper invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity == null) {
                return null;
            }
            TimelineTabFragment timelineTabFragment = this.this$0;
            AnchorFrameLayout anchorFrameLayout = (AnchorFrameLayout) activity.findViewById(R$id.fl_tab_right);
            ImageView imageView = (ImageView) activity.findViewById(R$id.iv_segment_filter_highlight);
            FragmentActivity activity2 = timelineTabFragment.getActivity();
            Lazy lazy = lz7.f6983a;
            int intValue = ((Number) lz7.c.getValue()).intValue();
            TimelineViewModel Q3 = timelineTabFragment.Q3();
            return new FilterMenuHelper(activity2, anchorFrameLayout, intValue, Q3 instanceof cia ? Q3 : null, (BlurButtonWrapperView) timelineTabFragment.e1.getValue(), imageView);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class m0 extends Lambda implements Function0<String> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[refreshSwitchView] isSeniorPickedSupported = ");
            TimelineTabFragment timelineTabFragment = this.this$0;
            int i = TimelineTabFragment.W1;
            sb.append(timelineTabFragment.R4());
            sb.append(" ,  isSelectionMode = ");
            sb.append(this.this$0.P3().w());
            sb.append(" ,  isFastScrollerMessageVisible = ");
            FastScrollerButtonView fastScrollerButtonView = this.this$0.j0;
            sb.append(fastScrollerButtonView != null ? fastScrollerButtonView.e() : false);
            return sb.toString();
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class n extends n58 {
        public final /* synthetic */ TimelineTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(TimelineTabFragment timelineTabFragment) {
            super(timelineTabFragment);
            this.b = timelineTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            TimelineTabFragment timelineTabFragment = this.b;
            if (z) {
                timelineTabFragment.q(timelineTabFragment.h3());
                hma.d(timelineTabFragment.Z2(), timelineTabFragment.getContext(), timelineTabFragment.L2());
            }
            int i1 = timelineTabFragment.i1(true);
            if (i1 != timelineTabFragment.x1) {
                timelineTabFragment.x1 = i1;
                timelineTabFragment.K4().a();
                timelineTabFragment.J4().a();
            }
            Insets d = qol.d(windowInsetsCompat, true);
            BottomNavigationView Q2 = timelineTabFragment.Q2();
            if (Q2 != null) {
                if (timelineTabFragment.e3()) {
                    i = timelineTabFragment.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom);
                } else {
                    i = d.bottom;
                }
                zln.p(Q2, 0, 0, 0, i, 7);
            }
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class n0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $commonTimelineBottomPadding;
        final /* synthetic */ int $commonTimelineTopPadding;
        final /* synthetic */ int $pickedDayTopPadding;
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n0(int i, int i2, TimelineTabFragment timelineTabFragment, int i3) {
            super(0);
            this.$commonTimelineTopPadding = i;
            this.$commonTimelineBottomPadding = i2;
            this.this$0 = timelineTabFragment;
            this.$pickedDayTopPadding = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[refreshTimelineViewPadding]:commonTimelineTopPadding = ");
            sb.append(this.$commonTimelineTopPadding);
            sb.append(" ,commonTimelineBottomPadding = ");
            sb.append(this.$commonTimelineBottomPadding);
            sb.append(" ,commonAdditionPaddingBottom = ");
            TimelineTabFragment timelineTabFragment = this.this$0;
            int i = TimelineTabFragment.W1;
            x63.a((Number) timelineTabFragment.t1.getValue(), sb, " ,pickedDayTopPadding = ");
            sb.append(this.$pickedDayTopPadding);
            return sb.toString();
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getToolbarTitle. timelineView is not initialized";
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class o0 extends a.e {
        public final /* synthetic */ TimelineTabFragment b;

        public o0(TimelineTabFragment timelineTabFragment) {
            this.b = timelineTabFragment;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.a.e
        public final void a(SyncStateInfo syncStateInfo) {
            Intrinsics.checkNotNullParameter(syncStateInfo, "stateInfo");
            TimelineTabFragment timelineTabFragment = this.b;
            if ((syncStateInfo.c & 1) == 0) {
                syncStateInfo = new r67();
            }
            timelineTabFragment.P1 = syncStateInfo;
            View view = this.b.getView();
            if (view != null) {
                view.post(new cz2(this.b, 10));
            }
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<Boolean> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Locale locale = Locale.getDefault();
            uam.k kVar = uam.f10726a;
            return Boolean.valueOf(locale.getLanguage().equals("zh"));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class p0 extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_timeline_tab_margin_top));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<Boolean> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_senior_picked", false, 6));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class q0 extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            return Integer.valueOf(activity != null ? activity.getColor(R$color.base_toolbar_title_color) : ViewCompat.MEASURED_STATE_MASK);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<Boolean> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_timeline_page_multi_view_switch", false, 6));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class r0 extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r0(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            return Integer.valueOf(activity != null ? activity.getColor(R$color.base_toolbar_title_color_sliding_up) : -1);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ AppUiResponder.b $currentConfig;
        final /* synthetic */ Ref.BooleanRef $widthChange;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(Ref.BooleanRef booleanRef, AppUiResponder.b bVar) {
            super(0);
            this.$widthChange = booleanRef;
            this.$currentConfig = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isUiConfigChanged, widthChange=" + this.$widthChange.element + ", config=" + this.$currentConfig;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class s0 extends Lambda implements Function0<b> {
        public static final s0 INSTANCE = new s0();

        public s0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            return new b(null);
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<bda> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final bda invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            if (parentFragment instanceof bda) {
                return (bda) parentFragment;
            }
            return null;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom_extra));
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<MainTabToolbar> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MainTabToolbar invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            bda bda = parentFragment instanceof bda ? (bda) parentFragment : null;
            if (bda != null) {
                return bda.K0();
            }
            return null;
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function0<String[]> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"};
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function0<ncm> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ncm invoke() {
            TimelineTabFragment timelineTabFragment = this.this$0;
            return new ncm(timelineTabFragment, (kid) timelineTabFragment.E1.getValue(), (z.a) this.this$0.F1.getValue());
        }
    }

    /* compiled from: TimelineTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class z extends Lambda implements Function0<a> {
        final /* synthetic */ TimelineTabFragment this$0;

        /* compiled from: TimelineTabFragment.kt */
        /* loaded from: classes10.dex */
        public static final class a implements jid {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TimelineTabFragment f15586a;

            public a(TimelineTabFragment timelineTabFragment) {
                this.f15586a = timelineTabFragment;
            }

            @Override // com.oplus.aiunit.vision.jid
            public final void a(FloatingTipsView floatingTipsView, FrameLayout.LayoutParams layoutParams) {
                Intrinsics.checkNotNullParameter(floatingTipsView, "view");
                Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
                TimelineTabFragment timelineTabFragment = this.f15586a;
                TimelineFrameLayout timelineFrameLayout = timelineTabFragment.i1;
                if (timelineFrameLayout != null) {
                    timelineFrameLayout.post(new lem(timelineTabFragment, floatingTipsView, layoutParams));
                }
            }

            @Override // com.oplus.aiunit.vision.jid
            public final void b() {
                int i = TimelineTabFragment.W1;
                this.f15586a.K4().a();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(TimelineTabFragment timelineTabFragment) {
            super(0);
            this.this$0 = timelineTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    public static final int D4(TimelineTabFragment timelineTabFragment) {
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        AppUiResponder.b k2 = timelineTabFragment.k();
        boolean z4 = false;
        if (k2.e.f14056a.intValue() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (k2.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            z4 = true;
        }
        if (z4) {
            i3 = timelineTabFragment.getResources().getDimensionPixelSize(R$dimen.main_timeline_float_tips_view_margin_bottom_landspace_small);
            i2 = timelineTabFragment.i1(true);
        } else {
            i3 = timelineTabFragment.getResources().getDimensionPixelSize(R$dimen.main_timeline_float_tips_view_margin_bottom);
            i2 = timelineTabFragment.i1(true);
        }
        return i2 + i3;
    }

    public static void E4(TimelineTabFragment timelineTabFragment, boolean z2, int i2) {
        int i3;
        boolean z3 = false;
        if ((i2 & 1) != 0) {
            i3 = timelineTabFragment.P3().G();
        } else {
            i3 = 0;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            z3 = true;
        }
        bda I4 = timelineTabFragment.I4();
        if (I4 != null) {
            I4.g(i3, z2, z3);
        }
    }

    public static String M4(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -947784899) {
            if (hashCode != -279500319) {
                if (hashCode == 684067996 && str.equals("PICKED_YEAR")) {
                    return "picked_year_page";
                }
            } else if (str.equals("PICKED_MONTH")) {
                return "picked_month_page";
            }
        } else if (str.equals("PICKED_DAY")) {
            return "picked_day_page";
        }
        return "timeline_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        TimelineFrameLayout timelineFrameLayout;
        boolean z2;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        TimelineFrameLayout timelineFrameLayout2 = this.i1;
        boolean z3 = false;
        if (timelineFrameLayout2 != null) {
            if (!timelineFrameLayout2.s() || !timelineFrameLayout2.s) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                z3 = true;
            }
        }
        if (z3) {
            TimelineHeaderLayout timelineHeaderLayout = this.j1;
            if (timelineHeaderLayout != null) {
                timelineHeaderLayout.setSkipMeasureAndLayout(true);
            }
            if (this.H0 && (timelineFrameLayout = this.i1) != null) {
                timelineFrameLayout.r(true);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000b, code lost:
        if (r0.l() == true) goto L_0x000f;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C4(int r3) {
        /*
            r2 = this;
            com.oplus.aiunit.vision.bda r0 = r2.I4()
            if (r0 == 0) goto L_0x000e
            boolean r0 = r0.l()
            r1 = 1
            if (r0 != r1) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r1 = 0
        L_0x000f:
            if (r1 == 0) goto L_0x0012
            return
        L_0x0012:
            kotlin.Lazy r0 = r2.r1
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.basebiz.widget.MainTabToolbar r0 = (com.oplus.gallery.basebiz.widget.MainTabToolbar) r0
            if (r0 == 0) goto L_0x0027
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r2 = r2.R3(r3)
            com.oplus.gallery.basebiz.widget.MainTabToolbar.h(r0, r2)
        L_0x0027:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.TimelineTabFragment.C4(int):void");
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void D() {
        MainTabToolbar mainTabToolbar;
        BlurButtonWrapperView overflowButtonWrapperView;
        MultiLayerImageView multiLayerImageView;
        boolean z2;
        List<PopupListItem> list;
        boolean z3;
        Context context = getContext();
        if (context != null && (mainTabToolbar = (MainTabToolbar) this.r1.getValue()) != null && (overflowButtonWrapperView = mainTabToolbar.getOverflowButtonWrapperView()) != null) {
            COUIPopupListWindow cOUIPopupListWindow = null;
            if (overflowButtonWrapperView.getButtonView() instanceof MultiLayerImageView) {
                View buttonView = overflowButtonWrapperView.getButtonView();
                if (buttonView != null) {
                    multiLayerImageView = (MultiLayerImageView) buttonView;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                }
            } else {
                multiLayerImageView = null;
            }
            if (multiLayerImageView != null && !yt4.a(getActivity())) {
                bda I4 = I4();
                if (I4 == null || !I4.l()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    COUIPopupListWindow cOUIPopupListWindow2 = this.y1;
                    if (cOUIPopupListWindow2 != null) {
                        if (cOUIPopupListWindow2.isShowing()) {
                            cOUIPopupListWindow = cOUIPopupListWindow2;
                        }
                        if (cOUIPopupListWindow != null) {
                            cOUIPopupListWindow.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                Context context2 = getContext();
                if (context2 == null) {
                    list = CollectionsKt.emptyList();
                } else {
                    String str = P3().n.d.i.f4628a;
                    List mutableListOf = CollectionsKt.mutableListOf(OverflowMenuItem.ITEM_SETTING);
                    if (!V3()) {
                        Lazy lazy = idm.f5455a;
                        Intrinsics.checkNotNullParameter(str, "presentation");
                        Lazy lazy2 = bbm.f2297a;
                        if (bbm.i(str) || Intrinsics.areEqual(str, "PICKED_DAY")) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            mutableListOf.add(0, OverflowMenuItem.ITEM_SELECT);
                        }
                    }
                    if (rfm.i) {
                        mutableListOf.add(OverflowMenuItem.ITEM_DEBUG_ANIM_CONFIG);
                    }
                    List<OverflowMenuItem> list2 = mutableListOf;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (OverflowMenuItem overflowMenuItem : list2) {
                        arrayList.add(new PopupListItem.Builder().setId(overflowMenuItem.getId()).setTitle(context2.getString(overflowMenuItem.getTitleRes())).build());
                    }
                    list = arrayList;
                }
                COUIPopupListWindow cOUIPopupListWindow3 = this.y1;
                if (cOUIPopupListWindow3 == null) {
                    COUIPopupListWindow cOUIPopupListWindow4 = new COUIPopupListWindow(context);
                    cOUIPopupListWindow4.setItemList(list);
                    cOUIPopupListWindow4.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: com.oplus.aiunit.vision.fem
                        public final /* synthetic */ TimelineTabFragment b;

                        {
                            this.b = r2;
                        }

                        /* JADX WARNING: Code restructure failed: missing block: B:9:0x002a, code lost:
                            if (r10.hasSubMenu() == true) goto L_0x002e;
                         */
                        @Override // android.widget.AdapterView.OnItemClickListener
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final void onItemClick(android.widget.AdapterView r9, android.view.View r10, int r11, long r12) {
                            /*
                            // Method dump skipped, instructions count: 455
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fem.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
                        }
                    });
                    cOUIPopupListWindow4.setUseBackgroundBlur(true);
                    cOUIPopupListWindow4.show(multiLayerImageView);
                    Z4(multiLayerImageView, true);
                    cOUIPopupListWindow4.setOnDismissListener(new PopupWindow.OnDismissListener(multiLayerImageView) { // from class: com.oplus.aiunit.vision.gem
                        public final /* synthetic */ MultiLayerImageView b;

                        {
                            this.b = r2;
                        }

                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            int i2 = TimelineTabFragment.W1;
                            TimelineTabFragment timelineTabFragment = TimelineTabFragment.this;
                            Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                            MultiLayerImageView multiLayerImageView2 = this.b;
                            Intrinsics.checkNotNullParameter(multiLayerImageView2, "$overflowButtonNonNull");
                            timelineTabFragment.Z4(multiLayerImageView2, false);
                        }
                    });
                    this.y1 = cOUIPopupListWindow4;
                } else if (cOUIPopupListWindow3.isShowing()) {
                    cOUIPopupListWindow3.dismiss();
                } else {
                    cOUIPopupListWindow3.setItemList(list);
                    cOUIPopupListWindow3.show(multiLayerImageView);
                    Z4(multiLayerImageView, true);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final ViewGroup F1() {
        return (ConstraintLayout) this.p1.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x003c, code lost:
        if (r0 == true) goto L_0x0040;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F4() {
        /*
            r4 = this;
            com.oplus.gallery.timelinepage.header.TimelineHeaderLayout r0 = r4.j1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0024
            com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer r0 = r0.f15597a
            if (r0 == 0) goto L_0x001f
            boolean r3 = r0.s
            if (r3 == 0) goto L_0x001a
            boolean r3 = r0.p
            if (r3 == 0) goto L_0x001a
            boolean r0 = r0.isAttachedToWindow()
            if (r0 == 0) goto L_0x001a
            r0 = r1
            goto L_0x001b
        L_0x001a:
            r0 = r2
        L_0x001b:
            if (r0 != r1) goto L_0x001f
            r0 = r1
            goto L_0x0020
        L_0x001f:
            r0 = r2
        L_0x0020:
            if (r0 != r1) goto L_0x0024
            r0 = r1
            goto L_0x0025
        L_0x0024:
            r0 = r2
        L_0x0025:
            if (r0 != 0) goto L_0x0042
            com.oplus.gallery.timelinepage.childview.TimelineEmptyView r0 = r4.l1
            if (r0 == 0) goto L_0x003f
            boolean r3 = r0.n
            if (r3 == 0) goto L_0x003b
            boolean r3 = r0.f15589a
            if (r3 != 0) goto L_0x003b
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x003b
            r0 = r1
            goto L_0x003c
        L_0x003b:
            r0 = r2
        L_0x003c:
            if (r0 != r1) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r1 = r2
        L_0x0040:
            if (r1 == 0) goto L_0x0051
        L_0x0042:
            kotlin.Lazy r0 = r4.O1
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.business_lib.timeline.view.a r0 = (com.oplus.gallery.business_lib.timeline.view.a) r0
            if (r0 == 0) goto L_0x0051
            com.oplus.gallery.timelinepage.TimelineTabFragment$o0 r4 = r4.Q1
            r0.d(r4)
        L_0x0051:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.TimelineTabFragment.F4():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.y9e
    public final void G1(int i2, int i3, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "elementType");
        Intrinsics.checkNotNullParameter(bundle, "extra");
        int hashCode = str.hashCode();
        if (hashCode != -1207620134) {
            String str2 = "DAY";
            long j2 = 100;
            if (hashCode != -984321715) {
                if (hashCode == -583659332 && str.equals("elementTitle")) {
                    kg8.b("TimelineTabFragment", 3, "dispatchTitleClick. itemIndex=" + i3);
                    String l2 = P3().l();
                    int hashCode2 = l2.hashCode();
                    if (hashCode2 != -279500319) {
                        if (hashCode2 != 2719805) {
                            if (hashCode2 == 73542240 && l2.equals("MONTH")) {
                                TimelineView P3 = P3();
                                if (P3().s("DAY_MORE_COL") != null) {
                                    str2 = "DAY_MORE_COL";
                                }
                                TimelineView.O(P3, i3, str2, 900, new cfm.c(Q3()), 16);
                                return;
                            }
                            return;
                        } else if (l2.equals("YEAR")) {
                            TimelineView.O(P3(), i3, "MONTH", 900, new cfm.k(Q3()), 16);
                            return;
                        } else {
                            return;
                        }
                    } else if (l2.equals("PICKED_MONTH")) {
                        P3().postDelayed(new eem(i3, 0, this), 100);
                        return;
                    } else {
                        return;
                    }
                }
            } else if (str.equals("elementSlotItem")) {
                if (P3().w()) {
                    kg8.b("TimelineTabFragment", 3, "dispatchItemClick. Current is selection mode, skip.");
                    return;
                }
                boolean z2 = rfm.e;
                y41 y41 = y41.f12395a;
                if (z2) {
                    Lazy lazy = ebm.f3624a;
                    TimelineView P32 = P3();
                    iwh c2 = c2();
                    Intrinsics.checkNotNullParameter(P32, "timelineView");
                    Intrinsics.checkNotNullParameter(c2, "session");
                    vam e2 = P32.n.d.n().e(i3);
                    if (e2 != null) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new fbm(e2, c2, P32, null), 2, null);
                        return;
                    }
                    return;
                } else if (rfm.f) {
                    Lazy lazy2 = ebm.f3624a;
                    TimelineView P33 = P3();
                    Intrinsics.checkNotNullParameter(P33, "timelineView");
                    vam e3 = P33.n.d.n().e(i3);
                    if (e3 != null) {
                        Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new gbm(e3, P33, null), 2, null);
                        return;
                    }
                    return;
                } else {
                    StringBuilder a2 = be8.a("dispatchItemClick. itemIndex=", i3, ", currentPType=");
                    a2.append(P3().l());
                    kg8.b("TimelineTabFragment", 3, a2.toString());
                    if (rfm.f9454a) {
                        P3().getHandler().dump(new LogPrinter(2, "TimelineTabFragment"), "TIMELINE.");
                    }
                    String l3 = P3().l();
                    switch (l3.hashCode()) {
                        case -947784899:
                            if (!l3.equals("PICKED_DAY")) {
                                return;
                            }
                            break;
                        case -304379175:
                            if (!l3.equals("DAY_MORE_COL")) {
                                return;
                            }
                            break;
                        case -279500319:
                            if (l3.equals("PICKED_MONTH")) {
                                TimelineView P34 = P3();
                                dem dem = new Runnable(i3) { // from class: com.oplus.aiunit.vision.dem
                                    public final /* synthetic */ int b;

                                    {
                                        this.b = r2;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i4 = this.b;
                                        int i5 = TimelineTabFragment.W1;
                                        TimelineTabFragment timelineTabFragment = TimelineTabFragment.this;
                                        Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                                        TimelineView.O(timelineTabFragment.P3(), i4, "PICKED_DAY", timelineTabFragment.G4(), new cfm(timelineTabFragment.Q3()), 16);
                                        timelineTabFragment.a5();
                                    }
                                };
                                if (P3().x()) {
                                    j2 = 0;
                                }
                                P34.postDelayed(dem, j2);
                                return;
                            }
                            return;
                        case 67452:
                            if (!l3.equals(str2)) {
                                return;
                            }
                            break;
                        case 2719805:
                            if (l3.equals("YEAR")) {
                                TimelineView.O(P3(), i3, "MONTH", 0, new cfm(Q3()), 20);
                                return;
                            }
                            return;
                        case 73542240:
                            if (l3.equals("MONTH")) {
                                TimelineView P35 = P3();
                                if (P3().s("DAY_MORE_COL") != null) {
                                    str2 = "DAY_MORE_COL";
                                }
                                TimelineView.O(P35, i3, str2, 0, new cfm(Q3()), 20);
                                return;
                            }
                            return;
                        case 684067996:
                            if (l3.equals("PICKED_YEAR")) {
                                TimelineView P36 = P3();
                                cem cem = new Runnable(i3) { // from class: com.oplus.aiunit.vision.cem
                                    public final /* synthetic */ int b;

                                    {
                                        this.b = r2;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i4 = this.b;
                                        int i5 = TimelineTabFragment.W1;
                                        TimelineTabFragment timelineTabFragment = TimelineTabFragment.this;
                                        Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                                        TimelineView.O(timelineTabFragment.P3(), i4, "PICKED_MONTH", timelineTabFragment.G4(), new cfm(timelineTabFragment.Q3()), 16);
                                        timelineTabFragment.a5();
                                    }
                                };
                                if (P3().x()) {
                                    j2 = 0;
                                }
                                P36.postDelayed(cem, j2);
                                return;
                            }
                            return;
                        case 2004234013:
                            if (!l3.equals("DAY_LESS_COL")) {
                                return;
                            }
                            break;
                        default:
                            return;
                    }
                    if (!P3().x()) {
                        x4(i3, false);
                        return;
                    }
                    return;
                }
            }
        } else if (str.equals("elementRemainButton")) {
            TimelineView.O(P3(), i2, "DAY", G4(), new o5h(Q3()), 16);
            kg8.b("TimelineTabFragment", 3, "dispatchRemainButtonClick, switch to stateTimeline");
            return;
        }
        super.G1(i2, i3, str, bundle);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final String G3(long j2, String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        if (j2 == 0) {
            return "";
        }
        int hashCode = str.hashCode();
        Lazy lazy = this.k0;
        switch (hashCode) {
            case -947784899:
                if (!str.equals("PICKED_DAY")) {
                    return "";
                }
                return ((FastScrollerMessageFormater) lazy.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY_MM_DD);
            case -304379175:
                if (!str.equals("DAY_MORE_COL")) {
                    return "";
                }
                return ((FastScrollerMessageFormater) lazy.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY_MM_DD);
            case -279500319:
                if (!str.equals("PICKED_MONTH")) {
                    return "";
                }
                return ((FastScrollerMessageFormater) lazy.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY_MM);
            case 67452:
                if (!str.equals("DAY")) {
                    return "";
                }
                return ((FastScrollerMessageFormater) lazy.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY_MM_DD);
            case 2719805:
                if (!str.equals("YEAR")) {
                    return "";
                }
                return ((FastScrollerMessageFormater) lazy.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY);
            case 73542240:
                if (!str.equals("MONTH")) {
                    return "";
                }
                return ((FastScrollerMessageFormater) lazy.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY_MM);
            case 684067996:
                if (!str.equals("PICKED_YEAR")) {
                    return "";
                }
                return ((FastScrollerMessageFormater) lazy.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY);
            case 2004234013:
                if (!str.equals("DAY_LESS_COL")) {
                    return "";
                }
                return ((FastScrollerMessageFormater) lazy.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY_MM_DD);
            default:
                return "";
        }
    }

    public final long G4() {
        return ((Number) this.a1.getValue()).longValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        TimelineHeaderLayout timelineHeaderLayout;
        boolean z2;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        TimelineHeaderLayout timelineHeaderLayout2 = this.j1;
        boolean z3 = false;
        if (timelineHeaderLayout2 != null) {
            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = timelineHeaderLayout2.f15597a;
            if (timeLineHeaderCloudSyncTipsContainer != null) {
                z2 = timeLineHeaderCloudSyncTipsContainer.q();
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = true;
            }
        }
        if (z3 && (timelineHeaderLayout = this.j1) != null) {
            timelineHeaderLayout.postDelayed(new ijl(this, 4), 100);
        }
    }

    public final int H4() {
        Pair pair;
        boolean W = W();
        int i2 = 0;
        if (!W) {
            i2 = M1(true);
        }
        if (W) {
            pair = TuplesKt.to(0, Integer.valueOf(i1(true)));
        } else if (i2 > 0) {
            pair = TuplesKt.to(Integer.valueOf(((Number) this.Z0.getValue()).intValue()), Integer.valueOf(i1(true)));
        } else {
            pair = TuplesKt.to(0, Integer.valueOf(((Number) this.Y0.getValue()).intValue()));
        }
        int intValue = ((Number) pair.component1()).intValue();
        int intValue2 = ((Number) pair.component2()).intValue();
        return ((Number) this.X0.getValue()).intValue() + (((this.h1 - ((Number) this.W0.getValue()).intValue()) - intValue2) - intValue);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.taa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean I1() {
        /*
            r5 = this;
            boolean r0 = r5.S4()
            r1 = 0
            if (r0 == 0) goto L_0x0009
            goto L_0x007d
        L_0x0009:
            com.oplus.gallery.business_lib.timeline.view.TimelineView r0 = r5.P3()
            com.oplus.aiunit.vision.cph r0 = r0.n
            com.oplus.aiunit.vision.jt1<?> r0 = r0.d
            com.oplus.gallery.business_lib.timeline.view.TimelineView r2 = r5.P3()
            int r2 = r2.F()
            kotlin.Lazy r3 = com.oplus.aiunit.vision.bbm.f2297a
            com.oplus.aiunit.vision.glb r3 = r0.i
            java.lang.String r3 = r3.f4628a
            boolean r3 = com.oplus.aiunit.vision.bbm.i(r3)
            r4 = 1
            if (r3 == 0) goto L_0x0049
            if (r2 == 0) goto L_0x0049
            com.oplus.gallery.business_lib.timeline.view.TimelineView r0 = r5.P3()
            int r0 = r0.G()
            com.oplus.gallery.business_lib.timeline.view.TimelineView r3 = r5.P3()
            int r3 = r3.getScrollY()
            int r3 = r3 + r0
            int r2 = r2 - r3
            kotlin.Lazy r5 = r5.t1
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r2 <= r5) goto L_0x007d
            goto L_0x007c
        L_0x0049:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            boolean r3 = r5.H0
            if (r3 == 0) goto L_0x0061
            kotlin.Lazy r3 = com.oplus.aiunit.vision.idm.f5455a
            com.oplus.aiunit.vision.glb r3 = r0.i
            java.lang.String r3 = r3.f4628a
            boolean r3 = com.oplus.aiunit.vision.idm.p(r3)
            if (r3 == 0) goto L_0x005f
            goto L_0x0061
        L_0x005f:
            r3 = r1
            goto L_0x0064
        L_0x0061:
            int r3 = r0.j
            int r3 = r3 - r4
        L_0x0064:
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r0.i()
            r0.N(r4, r3, r2)
            int r0 = r5.H4()
            com.oplus.gallery.business_lib.timeline.view.TimelineView r5 = r5.P3()
            int r5 = r5.getScrollY()
            int r5 = r5 + r0
            int r0 = r2.bottom
            if (r0 <= r5) goto L_0x007d
        L_0x007c:
            r1 = r4
        L_0x007d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.TimelineTabFragment.I1():boolean");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final String I3() {
        Context context = getContext();
        if (context == null) {
            return "DAY";
        }
        String str = rcm.k.get();
        if (str == null && (str = bq4.i("default_timeline_day_type", null)) == null) {
            str = "DAY";
        }
        if (bbm.h(context) || !Intrinsics.areEqual(str, "DAY_MORE_COL")) {
            return str;
        }
        return "DAY";
    }

    public final bda I4() {
        return (bda) this.T1.getValue();
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void J() {
        bc3.a();
        Q3().exitSelectionMode();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final int J3() {
        return -1;
    }

    public final ncm J4() {
        return (ncm) this.G1.getValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final com.oplus.gallery.framework.abilities.data.model.a K3(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return (com.oplus.gallery.framework.abilities.data.model.a) qi8.b("getModel-" + str, new iem(str, bundle));
    }

    public final zcm K4() {
        return (zcm) this.I1.getValue();
    }

    @Override // com.oplus.aiunit.vision.nda
    public final void L1(int i2) {
        boolean z2;
        BlurButtonWrapperView blurButtonWrapperView;
        MultiLayerImageView multiLayerImageView;
        boolean z3;
        FilterMenuHelper.AlignRule alignRule;
        FilterMenuHelper filterMenuHelper;
        String str;
        if (e8k.g()) {
            kg8.c("TimelineTabFragment", 3, f0.INSTANCE);
            return;
        }
        boolean z4 = true;
        if (i2 == R$id.picked_button_wrapper_view) {
            COUISegmentButtonLayout cOUISegmentButtonLayout = (COUISegmentButtonLayout) this.g1.getValue();
            if (cOUISegmentButtonLayout != null) {
                int selectedSegmentPosition = cOUISegmentButtonLayout.getSelectedSegmentPosition();
                if (selectedSegmentPosition != 0) {
                    if (selectedSegmentPosition == 1) {
                        str = "PICKED_MONTH";
                    } else if (selectedSegmentPosition == 2) {
                        str = "PICKED_DAY";
                    }
                    X4(str, false);
                }
                str = "PICKED_YEAR";
                X4(str, false);
            }
        } else if (i2 == R$id.picked_exit_button_wrapper_view) {
            X4(this.J1, false);
        } else {
            if (i2 == R$id.filter_button_wrapper_view || i2 == R$id.iv_segment_filter_highlight) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && (blurButtonWrapperView = (BlurButtonWrapperView) this.e1.getValue()) != null) {
                FilterMenuHelper.AlignRule alignRule2 = null;
                if (blurButtonWrapperView.getButtonView() instanceof MultiLayerImageView) {
                    View buttonView = blurButtonWrapperView.getButtonView();
                    if (buttonView != null) {
                        multiLayerImageView = (MultiLayerImageView) buttonView;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                    }
                } else {
                    multiLayerImageView = null;
                }
                if (multiLayerImageView != null) {
                    Context context = getContext();
                    Lazy lazy = this.f1;
                    if (!(context == null || (filterMenuHelper = (FilterMenuHelper) lazy.getValue()) == null)) {
                        filterMenuHelper.l = new hem(this, multiLayerImageView);
                    }
                    FilterMenuHelper filterMenuHelper2 = (FilterMenuHelper) lazy.getValue();
                    if (filterMenuHelper2 != null) {
                        COUIPopupListWindow cOUIPopupListWindow = filterMenuHelper2.f;
                        if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            COUIPopupListWindow cOUIPopupListWindow2 = filterMenuHelper2.f;
                            if (cOUIPopupListWindow2 != null) {
                                cOUIPopupListWindow2.dismiss();
                                return;
                            }
                            return;
                        }
                        if (!hma.j(Z2()) || !hma.k(Z2())) {
                            z4 = false;
                        }
                        if (hma.j(Z2()) && hma.k(Z2())) {
                            if (ResourceUtils.e(getContext())) {
                                alignRule = FilterMenuHelper.AlignRule.ALIGN_ANCHOR_LEFT;
                            } else {
                                alignRule = FilterMenuHelper.AlignRule.ALIGN_ANCHOR_RIGHT;
                            }
                            alignRule2 = alignRule;
                        }
                        filterMenuHelper2.c(z4, alignRule2);
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean L2() {
        if (S4()) {
            return false;
        }
        if (!Intrinsics.areEqual(P3().n.d.i.f4628a, "PICKED_DAY")) {
            if (RangesKt.coerceAtLeast(P3().getScrollY(), 0) + P3().G() <= this.G) {
                return false;
            }
        }
        return true;
    }

    public final String L4(boolean z2) {
        int i2;
        IntRange intRange;
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar;
        ybm t2;
        gam m2;
        boolean z3;
        boolean z4;
        Pair pair;
        Context context = getContext();
        if (context == null) {
            return "";
        }
        TimelineView P3 = P3();
        MainTabToolbar mainTabToolbar = (MainTabToolbar) this.r1.getValue();
        boolean z5 = false;
        if (mainTabToolbar != null) {
            i2 = mainTabToolbar.getBottom();
        } else {
            i2 = 0;
        }
        Point point = new Point(0, i2);
        Point point2 = new Point(P3().getRight(), H4());
        boolean z6 = this.H0;
        P3.getClass();
        Intrinsics.checkNotNullParameter(point, "startPoint");
        Intrinsics.checkNotNullParameter(point2, "endPoint");
        IntRange intRange2 = P3.n.d.i().p;
        adm adm = null;
        if (w65.j(intRange2)) {
            intRange = null;
        } else {
            int o2 = P3.o(point.x, point.y);
            if (o2 == -1) {
                if (z6) {
                    o2 = intRange2.getLast();
                } else {
                    o2 = intRange2.getFirst();
                }
            }
            int o3 = P3.o(point2.x, point2.y);
            if (o3 == -1) {
                if (z6) {
                    o3 = intRange2.getFirst();
                } else {
                    o3 = intRange2.getLast();
                }
            }
            intRange = new IntRange(Math.min(o2, o3), Math.max(o2, o3));
        }
        if (intRange == null) {
            return "";
        }
        TimelineViewModel Q3 = Q3();
        int first = intRange.getFirst();
        int last = intRange.getLast();
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = Q3.p;
        if (!(eVar == null || (aVar = eVar.e) == null || (t2 = aVar.t()) == null || (m2 = t2.m(last)) == null)) {
            long j2 = m2.c;
            gam m3 = t2.m(first);
            if (m3 != null) {
                long time = cj0.b(new Date(m3.c)).getTime();
                if (j2 == time) {
                    Context context2 = Q3.getContext();
                    uam.k kVar = uam.f10726a;
                    String formatDateTime = DateUtils.formatDateTime(context2, j2, 20);
                    String formatDateRange = DateUtils.formatDateRange(Q3.getContext(), j2, time, 65556);
                    Intrinsics.checkNotNull(formatDateTime);
                    Intrinsics.checkNotNull(formatDateRange);
                    adm = new adm(formatDateTime, "", true, true, true, formatDateRange);
                } else {
                    boolean y2 = uam.y(Long.valueOf(j2), Long.valueOf(time));
                    if (uam.m(Long.valueOf(j2).longValue()) == uam.m(Long.valueOf(time).longValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uam.x(Long.valueOf(j2).longValue()) == uam.x(Long.valueOf(time).longValue())) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    String formatDateTime2 = DateUtils.formatDateTime(Q3.getContext(), j2, 20);
                    if (y2) {
                        pair = TuplesKt.to(formatDateTime2, "");
                    } else if (z3) {
                        pair = TuplesKt.to(formatDateTime2, DateFormat.getInstanceForSkeleton("d").format(new Date(time)));
                    } else if (z4) {
                        pair = TuplesKt.to(formatDateTime2, DateUtils.formatDateTime(Q3.getContext(), time, 16));
                    } else {
                        pair = TuplesKt.to(formatDateTime2, DateUtils.formatDateTime(Q3.getContext(), time, 20));
                    }
                    String formatDateRange2 = DateUtils.formatDateRange(Q3.getContext(), j2, time, 65556);
                    Object first2 = pair.getFirst();
                    Intrinsics.checkNotNullExpressionValue(first2, "<get-first>(...)");
                    Intrinsics.checkNotNull(formatDateRange2);
                    adm = new adm((String) first2, (String) pair.getSecond(), y2, z3, z4, formatDateRange2);
                }
            }
        }
        if (adm == null) {
            return "";
        }
        if (adm.c || adm.d) {
            z5 = true;
        }
        if (!((Boolean) this.u1.getValue()).booleanValue() && adm.e) {
            return adm.f;
        }
        String str = adm.b;
        boolean isBlank = StringsKt.isBlank(str);
        String str2 = adm.f1881a;
        if (isBlank) {
            return str2;
        }
        if (z5 || z2) {
            String string = context.getString(R$string.base_date_range_separator, str2, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R$string.base_date_range_separator, str2, "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2 + '\n' + str;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final String M3(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e7c.c(linkedHashMap, P3().q(str));
        return e7c.g(linkedHashMap);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final String N3(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e7c.c(linkedHashMap, String.valueOf(P3().r(str)));
        return e7c.g(linkedHashMap);
    }

    public final b N4() {
        return (b) this.d1.getValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean O3() {
        return this.T0;
    }

    public final void O4() {
        SlotCarouselView slotCarouselView;
        int i2;
        svk svk = this.o1;
        if (svk != null) {
            svk.d();
        }
        this.o1 = null;
        if (ArraysKt.contains((String[]) this.b1.getValue(), P3().l()) && (slotCarouselView = this.n1) != null) {
            svk svk2 = new svk(P3(), Q3(), slotCarouselView);
            bda I4 = I4();
            if (I4 != null) {
                i2 = I4.l1();
            } else {
                i2 = 0;
            }
            svk2.g = i2;
            svk2.h = H4();
            this.o1 = svk2;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.base_selection_album_without_creation;
    }

    public final boolean P4() {
        if (!c4() || !ArraysKt.contains((String[]) this.b1.getValue(), P3().n.d.i.f4628a)) {
            return false;
        }
        return true;
    }

    public final boolean Q4() {
        return W3(P3().l());
    }

    public final boolean R4() {
        return ((Boolean) this.A1.getValue()).booleanValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final Map<String, String> S3(int i2) {
        boolean z2;
        qwb qwb;
        String str;
        if (i2 == R$id.action_share || i2 == R$id.action_recycle) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return null;
        }
        if (!Intrinsics.areEqual(P3().l(), "PICKED_DAY")) {
            kg8.G(3, "TimelineTabFragment", "addPickedLabelAndScore must supportSelection, but now type:" + P3().l());
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (fue fue : P3().getTimelineViewModel().getSelectedItems()) {
            TimelineView P3 = P3();
            String fue2 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            e7c.c(linkedHashMap2, String.valueOf(P3.r(fue2)));
            TimelineView P32 = P3();
            String fue3 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue3, "toString(...)");
            e7c.c(linkedHashMap3, P32.q(fue3));
        }
        linkedHashMap.put("viewType", e7c.g(linkedHashMap2));
        linkedHashMap.put(NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP, e7c.g(linkedHashMap3));
        Set<fue> selectedItems = P3().getTimelineViewModel().getSelectedItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectedItems, 10));
        for (fue fue4 : selectedItems) {
            MediaObject f2 = fue4.f();
            if (f2 instanceof qwb) {
                qwb = (qwb) f2;
            } else {
                qwb = null;
            }
            if (qwb != null) {
                str = qwb.w();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            } else {
                Intrinsics.checkNotNull(str);
            }
            arrayList.add(str);
        }
        linkedHashMap.put("label", ixj.c(arrayList));
        linkedHashMap.put("score", ixj.f(arrayList));
        return linkedHashMap;
    }

    public final boolean S4() {
        TimelineFrameLayout timelineFrameLayout = this.i1;
        if (timelineFrameLayout == null || !timelineFrameLayout.b) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.j
    public final void T0(String str, IntRange intRange, IntRange intRange2, IntRange intRange3) {
        int first;
        int last;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        if (Intrinsics.areEqual(str, P3().l()) && (first = intRange3.getFirst()) <= (last = intRange3.getLast())) {
            while (true) {
                this.N1.f15579a.add(Integer.valueOf(first));
                if (first != last) {
                    first++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean T4() {
        return ((Boolean) this.z1.getValue()).booleanValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void U3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void U4(String str) {
        if (Intrinsics.areEqual(str, P3().l())) {
            V4();
            J4().a();
            K4().a();
            E4(this, true, 1);
        }
    }

    public final void V4() {
        Boolean bool;
        int i2;
        TimelineFrameLayout timelineFrameLayout = this.i1;
        Boolean bool2 = null;
        if (timelineFrameLayout != null) {
            bool = Boolean.valueOf(timelineFrameLayout.b);
        } else {
            bool = null;
        }
        if (V3()) {
            jt1<?> s2 = P3().s(this.J1);
            if (s2 != null) {
                i2 = s2.j;
            } else {
                i2 = 0;
            }
            if (i2 == 0) {
                y3(false);
            } else {
                c3();
            }
            a5();
        } else {
            c3();
        }
        TimelineFrameLayout timelineFrameLayout2 = this.i1;
        if (timelineFrameLayout2 != null) {
            bool2 = Boolean.valueOf(timelineFrameLayout2.b);
        }
        if (!Intrinsics.areEqual(bool, bool2)) {
            F4();
        }
    }

    @Override // com.oplus.aiunit.vision.noa
    public final void W0(int i2) {
        String str;
        if (i2 != 0) {
            if (i2 == 1) {
                str = "PICKED_MONTH";
            } else if (i2 == 2) {
                str = "PICKED_DAY";
            }
            X4(str, false);
        }
        str = "PICKED_YEAR";
        X4(str, false);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        boolean z2;
        ViewStub viewStub;
        SlotCarouselView slotCarouselView;
        View inflate;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        qi8.b("initTimelineView", new a(this, view));
        P3().setCanShowZoomInMode(true);
        this.G = getResources().getDimensionPixelSize(R$dimen.main_timeline_tab_margin_top);
        Context context = getContext();
        if (context == null) {
            kg8.b("TimelineTabFragment", 3, "registerCloudFuncChangeListener: context is null");
        } else {
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            Lifecycle.State state = Lifecycle.State.RESUMED;
            IntentFilter intentFilter = new IntentFilter("com.oplus.gallery.cloudsync.function.change");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(state, "atLeastState");
            Intrinsics.checkNotNullParameter(intentFilter, "filter");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            zem zem = new zem(this);
            Intrinsics.checkNotNullParameter("com.oplus.gallery.cloudsync.function.change", TrackHelper.KEY_ACTION_NAME);
            Intrinsics.checkNotNullParameter(zem, "func");
            linkedHashMap.put("com.oplus.gallery.cloudsync.function.change", zem);
            LocalBroadcastRegister localBroadcastRegister = new LocalBroadcastRegister(context, lifecycle, state, intentFilter, linkedHashMap);
            localBroadcastRegister.b.addObserver(localBroadcastRegister);
        }
        TimelineView P3 = P3();
        P3.getClass();
        Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
        P3.getTimelineViewModel().q.observe(this, new TimelineView.w(new wfm(P3)));
        P3().setVisibleChangeListener(this);
        if (getActivity() != null) {
            kg8.x("TimelineTabFragment", 3, new yem(this));
            FastScrollerButtonView fastScrollerButtonView = this.j0;
            if (fastScrollerButtonView != null) {
                z2 = fastScrollerButtonView.e();
            } else {
                z2 = false;
            }
            if (z2) {
                SlotCarouselView slotCarouselView2 = this.n1;
                if (slotCarouselView2 != null) {
                    slotCarouselView2.setVisibility(8);
                }
            } else if (R4() && this.n1 == null) {
                View view2 = getView();
                if (view2 != null) {
                    viewStub = (ViewStub) view2.findViewById(R$id.slot_carousel_view_stub);
                } else {
                    viewStub = null;
                }
                if (viewStub == null || (inflate = viewStub.inflate()) == null) {
                    slotCarouselView = null;
                } else {
                    slotCarouselView = (SlotCarouselView) inflate.findViewById(R$id.slotCarouselView);
                }
                this.n1 = slotCarouselView;
                if (slotCarouselView != null) {
                    slotCarouselView.setVisibility(8);
                }
                SlotCarouselView slotCarouselView3 = this.n1;
                if (slotCarouselView3 != null) {
                    slotCarouselView3.setLifecycleOwner(this);
                }
                O4();
            }
        }
        List<String> list = zu5.f13140a;
        View view3 = this.v;
        if (view3 != null) {
            new DropAlbumManager(this).f(view3, null);
        }
        MainTabToolbar mainTabToolbar = (MainTabToolbar) this.r1.getValue();
        if (mainTabToolbar != null) {
            MainTabToolbar.h(mainTabToolbar, l0(null));
        }
    }

    public final void W4() {
        if (getActivity() != null) {
            kg8.x("TimelineTabFragment", 3, new m0(this));
            if (R4()) {
                J4().a();
                K4().a();
                t4();
            }
        }
    }

    public final void X4(String str, boolean z2) {
        boolean z3;
        boolean z4;
        long j2;
        if (!Intrinsics.areEqual(P3().l(), str)) {
            if (!this.s1 || !Q3().isResumed()) {
                z3 = false;
            } else {
                z3 = true;
            }
            kg8.b("TimelineTabFragment", 3, "onTabSelected, type=" + str);
            TimelineView P3 = P3();
            P3.getClass();
            Intrinsics.checkNotNullParameter(str, "type");
            cph cph = P3.n;
            cph.getClass();
            Intrinsics.checkNotNullParameter(str, "type");
            jt1<?> d2 = cph.d(str);
            if (d2 == null || d2.i().b() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 || W3(str) || z2) {
                if (!P3().u()) {
                    TimelineView.l lVar = P3().h;
                    TimelineView timelineView = TimelineView.this;
                    timelineView.h.f13668a = false;
                    timelineView.removeCallbacks(lVar);
                    timelineView.getOverScroller().abortAnimation();
                }
                P3().setTouchEventEnabled(true);
                if (!Intrinsics.areEqual(P3().n.d.i.f4628a, str)) {
                    TimelineView P32 = P3();
                    int i2 = P3().n.d.A;
                    if (z3) {
                        j2 = G4();
                    } else {
                        j2 = 0;
                    }
                    P32.N(i2, str, j2, new cfm(Q3()), V3());
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        TimelineFrameLayout timelineFrameLayout = this.i1;
        if (timelineFrameLayout != null) {
            layoutParams = timelineFrameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            kg8.b("TimelineTabFragment", 3, "onSystemBarChanged timelineView err");
        } else {
            t4();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        if (Q4()) {
            return R$string.main_filter_empty_result;
        }
        return R$string.base_no_photo_or_video_tips;
    }

    public final void Y4(boolean z2) {
        boolean z3;
        if ((!z2 || P3().n.d.i().B()) && z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        TimelineFrameLayout timelineFrameLayout = this.i1;
        if (timelineFrameLayout != null) {
            timelineFrameLayout.C(z3);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.timeline_tab_fragment_layout;
    }

    public final void Z4(MultiLayerImageView multiLayerImageView, boolean z2) {
        if (!(multiLayerImageView instanceof MultiLayerImageView)) {
            kg8.H("TimelineTabFragment", 3, afm.INSTANCE);
        } else {
            multiLayerImageView.c(z2);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        svk svk;
        int i2;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        boolean b2 = bVar.f14055a.b();
        AppUiResponder.c<Integer> cVar = bVar.b;
        if (b2 || cVar.b() || bVar.g.b()) {
            if (R4() && (svk = this.o1) != null) {
                svk.d();
                SlotCarouselView slotCarouselView = this.n1;
                if (slotCarouselView != null) {
                    svk svk2 = new svk(P3(), Q3(), slotCarouselView);
                    bda I4 = I4();
                    if (I4 != null) {
                        i2 = I4.l1();
                    } else {
                        i2 = 0;
                    }
                    svk2.g = i2;
                    svk2.h = H4();
                    this.o1 = svk2;
                }
            }
            TimelineFrameLayout timelineFrameLayout = this.i1;
            if (timelineFrameLayout != null) {
                timelineFrameLayout.r(true);
            }
            J4().a();
            TimelineEmptyView timelineEmptyView = this.l1;
            if (timelineEmptyView != null) {
                timelineEmptyView.post(new q31(this, 7));
            }
            W4();
            E4(this, true, 1);
        }
        super.a(bVar);
        if (!d4(bVar) && cVar.b() && R4() && getContext() != null) {
            qi8.b("updatePresentationsWhenHeightChanged", new bfm(this));
        }
        TimelineHeaderLayout timelineHeaderLayout = this.j1;
        if (timelineHeaderLayout != null) {
            Intrinsics.checkNotNullParameter(bVar, "uiConfig");
            if (bVar.f14055a.b()) {
                int dimensionPixelSize = timelineHeaderLayout.getResources().getDimensionPixelSize(com.oplus.gallery.business_lib.R$dimen.base_timeline_cloudsync_tips_padding_horizontal);
                timelineHeaderLayout.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            }
        }
    }

    public final void a5() {
        bda I4 = I4();
        if (I4 != null) {
            I4.Z0(false);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void b3() {
        View view = (View) this.q1.getValue();
        if (view != null) {
            nln.e(view, 1.0f, false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean b4() {
        return this.U0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void c3() {
        super.c3();
        P3().setVisibility(0);
        TimelineEmptyView timelineEmptyView = this.l1;
        if (timelineEmptyView != null) {
            timelineEmptyView.setVisibility(8);
        }
        TimelineFrameLayout timelineFrameLayout = this.i1;
        if (timelineFrameLayout != null) {
            timelineFrameLayout.setTimelineEmptyPage(false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String d2() {
        return M4(P3().l());
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v10, types: [T, java.lang.Integer] */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean d4(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        boolean d4 = super.d4(bVar);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!d4 && P3().getHeight() > 0 && P3().getHeight() != bVar.b.f14056a.intValue()) {
            AppUiResponder.b k2 = k();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Intrinsics.checkNotNull(activity);
                Point f2 = ogj.f(activity);
                k2.f14055a.f14056a = Integer.valueOf(f2.x);
                k2.b.f14056a = Integer.valueOf(f2.y);
            }
            booleanRef.element = k2.f14055a.b();
            kg8.c("TimelineTabFragment", 3, new s(booleanRef, k2));
        }
        if (d4 || booleanRef.element) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "prefix");
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (c4()) {
            P3().n(printWriter);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        glb glb;
        ExtraMap extraMap;
        int i2;
        Context context;
        Resources resources;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
        jt1<?> s2 = P3().s("PICKED_DAY");
        if (s2 != null && (glb = s2.i) != null && (extraMap = glb.m) != null) {
            if (!hma.g(Z2()) || (context = getContext()) == null || (resources = context.getResources()) == null) {
                i2 = 0;
            } else {
                i2 = resources.getDimensionPixelSize(R$dimen.base_picked_day_floating_title_offset);
            }
            extraMap.put("floatingTitleOffset", Integer.valueOf(i2));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        return this.S0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        return "timeline_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final List<jt1<?>> g4() {
        int i2;
        Context context;
        Resources resources;
        kg8.c("TimelineTabFragment", 3, new d0(this));
        qi8.d("TimelineTabFragment.onCreatePresentations");
        b N4 = N4();
        N4.f15581a.clear();
        N4.b.clear();
        N4.c.clear();
        ArrayList arrayList = new ArrayList();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        AppUiResponder.b k2 = k();
        boolean h2 = bbm.h(requireContext);
        int S2 = S2();
        if (T4() && this.M0) {
            arrayList.add(new com.oplus.gallery.timelinepage.presentation.a(idm.h(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
            arrayList.add(new com.oplus.gallery.timelinepage.presentation.a(idm.g(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
            if (h2) {
                arrayList.add(new frl(idm.e(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
            }
            arrayList.add(new frl(idm.c(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
            arrayList.add(new frl(idm.d(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
        } else if (T4()) {
            arrayList.add(new com.oplus.gallery.timelinepage.presentation.a(idm.h(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
            arrayList.add(new com.oplus.gallery.timelinepage.presentation.a(idm.g(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
            if (h2) {
                arrayList.add(new u65(idm.e(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
            }
            arrayList.add(new u65(idm.b(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
            arrayList.add(new u65(idm.d(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
        } else if (this.M0) {
            arrayList.add(new frl(idm.c(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
        } else {
            arrayList.add(new u65(idm.b(S2, requireContext), LifecycleOwnerKt.getLifecycleScope(this)));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jt1 jt1 = (jt1) it.next();
            N4().f15581a.add(jt1.i.f4628a);
            if (jt1.L()) {
                N4().c.add(jt1.i.f4628a);
            }
        }
        if (R4()) {
            ArrayList arrayList2 = new ArrayList();
            Lazy lazy = idm.f5455a;
            Intrinsics.checkNotNullParameter(requireContext, "context");
            Intrinsics.checkNotNullParameter(k2, "appUiConfig");
            int intValue = k2.f14055a.f14056a.intValue();
            AppUiResponder.c<Integer> cVar = k2.b;
            int k3 = idm.k(requireContext, intValue, cVar.f14056a.intValue());
            TimeNodeType timeNodeType = TimeNodeType.PICKED_YEAR;
            glb glb = new glb("PICKED_YEAR", k3, 1, 18, timeNodeType);
            Lazy lazy2 = bbm.f2297a;
            bbm.f(requireContext, glb);
            Resources resources2 = requireContext.getResources();
            int i3 = R$dimen.base_timeline_layout_picked_year_month_item_gap;
            glb.f = resources2.getDimensionPixelSize(i3);
            glb.g = requireContext.getResources().getDimensionPixelSize(i3);
            glb.h = requireContext.getResources().getDimension(R$dimen.base_timeline_layout_picked_year_item_radius);
            glb.l = idm.l(requireContext, k2);
            Float valueOf = Float.valueOf(idm.m(k2));
            ExtraMap extraMap = glb.m;
            extraMap.put("slotRatio", valueOf);
            extraMap.put("constraintPadding", Integer.valueOf(requireContext.getResources().getDimensionPixelSize(R$dimen.base_timeline_layout_picked_year_constraint_padding)));
            extraMap.put("heightMinRatio", Float.valueOf(1.618f));
            kg8.c("TimelineTabConfig", 3, new xdm(glb));
            arrayList2.add(new z6h(glb, LifecycleOwnerKt.getLifecycleScope(this)));
            Intrinsics.checkNotNullParameter(requireContext, "context");
            Intrinsics.checkNotNullParameter(k2, "appUiConfig");
            AppUiResponder.c<Integer> cVar2 = k2.f14055a;
            glb glb2 = new glb("PICKED_MONTH", idm.j(requireContext, cVar2.f14056a.intValue(), cVar.f14056a.intValue()), 1, 18, timeNodeType);
            bbm.f(requireContext, glb2);
            glb2.f = requireContext.getResources().getDimensionPixelSize(i3);
            glb2.g = requireContext.getResources().getDimensionPixelSize(i3);
            glb2.l = idm.l(requireContext, k2);
            glb2.i = requireContext.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_month_node_title_region_height);
            glb2.h = requireContext.getResources().getDimension(R$dimen.base_timeline_layout_picked_month_radius);
            glb2.m.put("slotRatio", Float.valueOf(idm.m(k2)));
            glb2.k = requireContext.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_month_node_padding_title);
            kg8.c("TimelineTabConfig", 3, new vdm(glb2));
            arrayList2.add(new f6h(glb2, LifecycleOwnerKt.getLifecycleScope(this)));
            Intrinsics.checkNotNullParameter(requireContext, "context");
            Intrinsics.checkNotNullParameter(k2, "appUiConfig");
            float dimension = requireContext.getResources().getDimension(R$dimen.base_timeline_layout_day_gap);
            glb glb3 = new glb("PICKED_DAY", idm.i(requireContext, cVar2.f14056a.intValue(), cVar.f14056a.intValue()), 1, 18, TimeNodeType.PICKED_DAY);
            int i4 = (int) dimension;
            glb3.f = i4;
            glb3.g = i4;
            glb3.i = requireContext.getResources().getDimensionPixelSize(R$dimen.base_picked_day_title_region_height);
            glb3.k = i4;
            Float valueOf2 = Float.valueOf(idm.o(k2));
            ExtraMap extraMap2 = glb3.m;
            extraMap2.put("screenRatio", valueOf2);
            kg8.c("TimelineTabConfig", 3, new tdm(glb3));
            if (!hma.g(Z2()) || (context = getContext()) == null || (resources = context.getResources()) == null) {
                i2 = 0;
            } else {
                i2 = resources.getDimensionPixelSize(R$dimen.base_picked_day_floating_title_offset);
            }
            extraMap2.put("floatingTitleOffset", Integer.valueOf(i2));
            arrayList2.add(new PickedDayPresentation(glb3, LifecycleOwnerKt.getLifecycleScope(this)));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                N4().b.add(((jt1) it2.next()).i.f4628a);
            }
            arrayList.addAll(arrayList2);
        }
        qi8.g();
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0264  */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList h4() {
        /*
        // Method dump skipped, instructions count: 1289
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.TimelineTabFragment.h4():java.util.ArrayList");
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new n(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean i3() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final TimelineViewModel i4() {
        ViewModel viewModel = new ViewModelProvider(this).get(TimelineTabViewModel.class);
        ((TimelineTabViewModel) viewModel).O = this.U0;
        return (TimelineViewModel) viewModel;
    }

    @Override // com.oplus.aiunit.vision.dae
    public final void j0(View view, boolean z2) {
        aza aza;
        int i2;
        FilterMenuHelper filterMenuHelper;
        COUIPopupListWindow cOUIPopupListWindow;
        Intrinsics.checkNotNullParameter(view, "view");
        this.s1 = z2;
        TimelineFrameLayout timelineFrameLayout = this.i1;
        if (timelineFrameLayout != null) {
            timelineFrameLayout.setPageVisible(z2);
        }
        if (!(z2 || (filterMenuHelper = (FilterMenuHelper) this.f1.getValue()) == null || (cOUIPopupListWindow = filterMenuHelper.f) == null)) {
            cOUIPopupListWindow.dismiss();
        }
        if (z2) {
            TimelineView P3 = P3();
            BaseLayouter i3 = P3.n.d.i();
            if (i3 instanceof aza) {
                aza = (aza) i3;
            } else {
                aza = null;
            }
            boolean z3 = false;
            if (aza != null) {
                i2 = aza.X;
            } else {
                i2 = 0;
            }
            if (!(i2 == 0 || i2 == P3.D)) {
                z3 = true;
            }
            P3.D = i2;
            if (z3) {
                P3().n.c(xfm.INSTANCE);
                P3().B(0);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final boolean j1() {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean j2() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void j4(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str, "type");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new e0(this, str, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void k4() {
        super.k4();
        if (getContext() != null) {
            bda I4 = I4();
            if (I4 != null) {
                I4.h(true);
            }
            H3().k(Q2());
            W4();
            J4().a();
            K4().a();
            t4();
            svk svk = this.o1;
            if (svk != null) {
                svk.h(true);
            }
            TimelineFrameLayout timelineFrameLayout = this.i1;
            if (timelineFrameLayout != null) {
                timelineFrameLayout.B(true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final String l0(String str) {
        boolean z2;
        Context context = getContext();
        if (context == null) {
            return "";
        }
        if (!c4()) {
            kg8.c("TimelineTabFragment", 3, o.INSTANCE);
            return "";
        }
        if (str == null) {
            str = P3().l();
        }
        if (s()) {
            return R3(null);
        }
        if (idm.p(str)) {
            return "";
        }
        if (!bbm.i(str) || !this.M0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && !S4()) {
            return L4(false);
        }
        String string = context.getString(R$string.main_fragment_title_timeline);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void l4() {
        super.l4();
        if (getContext() != null) {
            bda I4 = I4();
            if (I4 != null) {
                I4.h(false);
            }
            W4();
            J4().a();
            K4().a();
            t4();
            svk svk = this.o1;
            if (svk != null) {
                svk.h(false);
            }
            TimelineFrameLayout timelineFrameLayout = this.i1;
            if (timelineFrameLayout != null) {
                timelineFrameLayout.B(false);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    public final void m0() {
        if (!c4()) {
            kg8.c("BaseTimeNodeFragment", 3, sx1.INSTANCE);
        } else if (f3()) {
            P3().L();
        } else {
            P3().I(300);
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final int m1(String str) {
        boolean z2;
        if (str == null) {
            str = P3().l();
        }
        if (!bbm.i(str) || !this.M0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || S4()) {
            return 0;
        }
        return 1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void m4() {
        this.B1 = false;
        super.m4();
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void n() {
        new a7l.a((Object) getContext(), yn.a("jump_source", "2"), new pkh("router://search/search_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.ria
    public final Rect n1(int i2, boolean z2) {
        TimelineFrameLayout timelineFrameLayout;
        Rect n1 = super.n1(i2, z2);
        if (i2 != -1 && !f3() && !P3().t() && (timelineFrameLayout = this.i1) != null) {
            Lazy<PathInterpolator> lazy = TimelineFrameLayout.z;
            timelineFrameLayout.r(false);
        }
        return n1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void n4(boolean z2, boolean z3) {
        super.n4(z2, z3);
        if (!this.B1) {
            this.B1 = true;
            bda I4 = I4();
            if (I4 != null) {
                I4.I(false);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        throw null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void o4() {
        this.B1 = false;
        super.o4();
        bda I4 = I4();
        if (I4 != null) {
            I4.I(true);
        }
        P3().setTouchEventEnabled(true);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new xem(null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        COUIPopupListWindow cOUIPopupListWindow;
        super.onDestroy();
        com.oplus.gallery.business_lib.timeline.view.a aVar = (com.oplus.gallery.business_lib.timeline.view.a) this.O1.getValue();
        if (aVar != null) {
            aVar.c.clear();
            aVar.b().removeMessages(1);
        }
        Q3().F.removeObserver(this.M1);
        svk svk = this.o1;
        if (svk != null) {
            svk.d();
        }
        this.o1 = null;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new c(this, null), 2, null);
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        b0 b0Var = this.L1;
        Intrinsics.checkNotNullParameter(b0Var, "listener");
        vid.f11277a.remove(b0Var);
        COUIPopupListWindow cOUIPopupListWindow2 = this.y1;
        if (cOUIPopupListWindow2 != null) {
            cOUIPopupListWindow2.dismiss();
        }
        FilterMenuHelper filterMenuHelper = (FilterMenuHelper) this.f1.getValue();
        if (filterMenuHelper != null && (cOUIPopupListWindow = filterMenuHelper.f) != null) {
            cOUIPopupListWindow.dismiss();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        ViewGroup viewGroup;
        super.onPause();
        TimelineEmptyView timelineEmptyView = this.l1;
        if (timelineEmptyView != null) {
            timelineEmptyView.removeCallbacks(timelineEmptyView.s);
            r8j.i(timelineEmptyView.getContext(), "pref_component", "upgrade_progress", timelineEmptyView.p);
        }
        svk svk = this.o1;
        if (svk != null) {
            svk.f(true);
        }
        this.N1.a();
        View view = getView();
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        TemplateFragment.M2(viewGroup, this.m1);
        com.oplus.gallery.business_lib.timeline.view.a aVar = (com.oplus.gallery.business_lib.timeline.view.a) this.O1.getValue();
        if (aVar != null) {
            aVar.c(this.Q1);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        qi8.b("TimelineTabFragment.onResume", new g0(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        qi8.b("TimelineTabFragment.onStart", new h0(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        TimelineEmptyView timelineEmptyView = this.l1;
        if (timelineEmptyView != null) {
            timelineEmptyView.n = false;
        }
        TimelineFrameLayout timelineFrameLayout = this.i1;
        if (timelineFrameLayout != null) {
            timelineFrameLayout.u();
        }
        com.oplus.gallery.business_lib.timeline.view.a aVar = (com.oplus.gallery.business_lib.timeline.view.a) this.O1.getValue();
        if (aVar != null) {
            aVar.c(this.Q1);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void p4() {
        bda I4;
        if (R4() && !P4() && (I4 = I4()) != null) {
            I4.v1(false, false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void q4(Bundle bundle, String str) {
        TimelineFrameLayout timelineFrameLayout;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.b("TimelineTabFragment", 3, "onSpecialCountChange. type=" + str + ", bundle=" + bundle);
        if (!ArraysKt.contains((String[]) this.b1.getValue(), str) && (timelineFrameLayout = this.i1) != null) {
            timelineFrameLayout.F(bundle);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009f, code lost:
        if (r8 == true) goto L_0x00a3;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r4(int r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "onTotalCountChanged"
            com.oplus.aiunit.vision.qi8.d(r0)
            boolean r0 = r6.c4()
            r1 = 3
            if (r0 == 0) goto L_0x00c0
            boolean r0 = r6.isResumed()
            if (r0 != 0) goto L_0x001a
            goto L_0x00c0
        L_0x001a:
            com.oplus.gallery.business_lib.timeline.view.TimelineView r0 = r6.P3()
            java.lang.String r0 = r0.l()
            com.oplus.aiunit.vision.wem r2 = new com.oplus.aiunit.vision.wem
            r2.<init>(r8, r0, r7)
            java.lang.String r3 = r6.e0
            com.oplus.aiunit.vision.kg8.c(r3, r1, r2)
            r6.U4(r8)
            r2 = 0
            if (r7 <= 0) goto L_0x0055
            com.oplus.gallery.business_lib.timeline.view.TimelineView r3 = r6.P3()
            com.oplus.aiunit.vision.cph r3 = r3.n
            com.oplus.aiunit.vision.jt1<?> r3 = r3.d
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r3 = r3.i()
            kotlin.ranges.IntRange r3 = r3.p
            boolean r3 = com.oplus.aiunit.vision.w65.j(r3)
            if (r3 == 0) goto L_0x0055
            boolean r3 = r6.C1
            if (r3 == 0) goto L_0x0055
            com.oplus.gallery.business_lib.timeline.view.TimelineView r3 = r6.P3()
            r4 = 0
            r3.B(r4)
            r6.C1 = r2
        L_0x0055:
            com.oplus.gallery.business_lib.timeline.view.TimelineView r3 = r6.P3()
            r3.invalidate()
            java.lang.String r3 = "PICKED_DAY"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L_0x0077
            if (r7 != 0) goto L_0x0077
            com.oplus.gallery.business_lib.timeline.view.TimelineView r7 = r6.P3()
            com.oplus.aiunit.vision.krk r3 = new com.oplus.aiunit.vision.krk
            r4 = 6
            r3.<init>(r6, r4)
            long r4 = r6.G4()
            r7.postDelayed(r3, r4)
        L_0x0077:
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r7 == 0) goto L_0x00bc
            com.oplus.gallery.business_lib.timeline.view.TimelineView r7 = r6.P3()
            com.oplus.aiunit.vision.cph r7 = r7.n
            com.oplus.aiunit.vision.jt1<?> r7 = r7.d
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r7 = r7.i()
            boolean r7 = r7.B()
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout r8 = r6.i1
            if (r8 == 0) goto L_0x00a2
            boolean r0 = r8.s()
            r3 = 1
            if (r0 == 0) goto L_0x009e
            boolean r8 = r8.s
            if (r8 == 0) goto L_0x009e
            r8 = r3
            goto L_0x009f
        L_0x009e:
            r8 = r2
        L_0x009f:
            if (r8 != r3) goto L_0x00a2
            goto L_0x00a3
        L_0x00a2:
            r3 = r2
        L_0x00a3:
            boolean r8 = r6.f3()
            if (r8 == 0) goto L_0x00b5
            if (r7 != 0) goto L_0x00b5
            if (r3 == 0) goto L_0x00b5
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout r7 = r6.i1
            if (r7 == 0) goto L_0x00b5
            r8 = 0
            com.oplus.gallery.timelinepage.childview.TimelineFrameLayout.q(r7, r2, r8, r1)
        L_0x00b5:
            boolean r7 = r6.f3()
            r6.Y4(r7)
        L_0x00bc:
            com.oplus.aiunit.vision.qi8.g()
            return
        L_0x00c0:
            java.lang.String r6 = "TimelineTabFragment"
            com.oplus.aiunit.vision.vem r7 = com.oplus.aiunit.vision.vem.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r6, r1, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.TimelineTabFragment.r4(int, java.lang.String):void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void t4() {
        int i2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.h1 = ogj.f(activity).y;
            TimelineView P3 = P3();
            int B = B(true);
            int dimensionPixelSize = P3.getResources().getDimensionPixelSize(R$dimen.main_tab_toolbar_min_height);
            double floatValue = (double) k().f.f14056a.floatValue();
            if (floatValue >= 1.6d) {
                i2 = ogj.a(25);
            } else if (floatValue >= 1.35d) {
                i2 = ogj.a(12);
            } else {
                i2 = 0;
            }
            int intValue = ((Number) this.V0.getValue()).intValue() + i2;
            Rect rect = new Rect(P3.getLeft(), B, P3.getRight(), dimensionPixelSize + B);
            int i3 = rect.bottom + intValue;
            int intValue2 = ((Number) this.t1.getValue()).intValue() + (this.h1 - H4());
            kg8.c(this.e0, 3, new n0(i3, intValue2, this, 0));
            Intrinsics.checkNotNullParameter("PICKED_DAY", "presentationType");
            Intrinsics.checkNotNullParameter(rect, "rect");
            jt1<?> d2 = P3.n.d("PICKED_DAY");
            if (d2 != null) {
                Intrinsics.checkNotNullParameter(rect, "rect");
                d2.g.set(rect);
            }
            P3.K(0, intValue2, "PICKED_DAY");
            P3.K(i3, intValue2, "PICKED_YEAR");
            P3.K(i3, intValue2, "PICKED_MONTH");
            for (String str : CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"})) {
                P3.K(i3, intValue2, str);
            }
            if (!(this.v1 == i3 && this.w1 == intValue2)) {
                TimelineFrameLayout timelineFrameLayout = this.i1;
                if (timelineFrameLayout != null) {
                    timelineFrameLayout.x(i3, intValue2);
                }
                this.v1 = i3;
                this.w1 = intValue2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final int v() {
        return R$color.base_blur_button_color_bottom_tab;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void v2(CTAHelper.CTAUserOp cTAUserOp) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
        J4().a();
        K4().a();
    }

    @Override // com.oplus.aiunit.vision.noa
    public final boolean w() {
        return P4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.ria
    public final void w0(int i2) {
        TimelineFrameLayout timelineFrameLayout;
        super.w0(i2);
        if (i2 != -1 && !P3().t() && (timelineFrameLayout = this.i1) != null) {
            Lazy<PathInterpolator> lazy = TimelineFrameLayout.z;
            timelineFrameLayout.r(false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean w4(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        Context context = getContext();
        if (context == null) {
            return false;
        }
        Lazy lazy = bbm.f2297a;
        int intValue = bVar.f14055a.b.intValue();
        AppUiResponder.c<Integer> cVar = bVar.b;
        if (bbm.g(context, intValue, cVar.b.intValue()) != bbm.g(context, bVar.f14055a.f14056a.intValue(), cVar.f14056a.intValue())) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final String x0(String str) {
        boolean z2;
        if (str == null) {
            str = P3().l();
        }
        if (!bbm.i(str) || !this.M0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && s()) {
            return L4(true);
        }
        return "";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void x3() {
        J2((ConstraintLayout) this.p1.getValue());
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            Q2.setBackgroundColor(0);
        }
        View view = (View) this.q1.getValue();
        if (view != null) {
            nln.e(view, 1.0f, true);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void x4(int i2, boolean z2) {
        super.x4(i2, z2);
        svk svk = this.o1;
        if (svk != null) {
            svk.i();
        }
        this.N1.e = true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        boolean z2;
        glb glb;
        ExtraMap extraMap;
        Resources resources;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        jt1<?> s2 = P3().s("PICKED_DAY");
        if (s2 != null) {
            int i2 = 0;
            if (!isResumed() || !Intrinsics.areEqual(s2, P3().n.d)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                s2 = null;
            }
            if (s2 != null && (glb = s2.i) != null && (extraMap = glb.m) != null) {
                Context context = getContext();
                if (!(context == null || (resources = context.getResources()) == null)) {
                    i2 = resources.getDimensionPixelSize(R$dimen.base_picked_day_floating_title_offset);
                }
                extraMap.put("floatingTitleOffset", Integer.valueOf((int) ((((float) 1) - f2) * ((float) i2))));
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void y3(boolean z2) {
        int i2;
        ViewStub viewStub;
        View view;
        TimelineEmptyView timelineEmptyView;
        if (Q4()) {
            P3().setVisibility(8);
            TimelineEmptyView timelineEmptyView2 = this.l1;
            if (timelineEmptyView2 != null) {
                timelineEmptyView2.setVisibility(8);
            }
            super.y3(z2);
            Context context = getContext();
            if (context != null) {
                if (!ogj.m(context)) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (!Intrinsics.areEqual(WindowHeightSizeClass.Companion.fromHeight(context, context.getResources().getDisplayMetrics().heightPixels), WindowHeightSizeClass.Expanded)) {
                        COUIEmptyStateView cOUIEmptyStateView = this.D;
                        if (cOUIEmptyStateView != null) {
                            cOUIEmptyStateView.setEmptyViewSizeType(1);
                        }
                    }
                }
                COUIEmptyStateView cOUIEmptyStateView2 = this.D;
                if (cOUIEmptyStateView2 != null) {
                    cOUIEmptyStateView2.setEmptyViewSizeType(0);
                }
            }
            TimelineFrameLayout timelineFrameLayout = this.i1;
            if (timelineFrameLayout != null) {
                timelineFrameLayout.setTimelineEmptyPage(true);
                return;
            }
            return;
        }
        super.c3();
        Lazy lazy = idm.f5455a;
        if (idm.p(P3().l())) {
            X4(this.J1, true);
        }
        if (this.k1 == null) {
            View view2 = getView();
            TimelineEmptyView timelineEmptyView3 = null;
            if (view2 != null) {
                viewStub = (ViewStub) view2.findViewById(R$id.timeline_empty_view_stub);
            } else {
                viewStub = null;
            }
            this.k1 = viewStub;
            if (viewStub != null) {
                view = viewStub.inflate();
            } else {
                view = null;
            }
            if (view instanceof TimelineEmptyView) {
                timelineEmptyView3 = (TimelineEmptyView) view;
            }
            this.l1 = timelineEmptyView3;
            if (timelineEmptyView3 != null) {
                timelineEmptyView3.e(this.P1);
            }
            if (isResumed() && (timelineEmptyView = this.l1) != null && !timelineEmptyView.n) {
                timelineEmptyView.n = true;
                timelineEmptyView.e(timelineEmptyView.m);
            }
        }
        TimelineEmptyView timelineEmptyView4 = this.l1;
        if (timelineEmptyView4 != null) {
            timelineEmptyView4.setVisibility(0);
            timelineEmptyView4.f();
            zln.p(timelineEmptyView4.getEmptyPageView(), 0, B(true) + timelineEmptyView4.getResources().getDimensionPixelSize(com.support.toolbar.R$dimen.toolbar_min_height), 0, 0, 13);
            if (getActivity() != null) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.common_bottom_navigation_menu_height);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom_extra);
                if (d3()) {
                    i2 = i1(true) + dimensionPixelSize;
                } else if (e3()) {
                    i2 = dimensionPixelSize2 + dimensionPixelSize;
                } else {
                    i2 = (i1(true) + dimensionPixelSize) - dimensionPixelSize2;
                }
                timelineEmptyView4.g(i2);
            }
        }
        TimelineFrameLayout timelineFrameLayout2 = this.i1;
        if (timelineFrameLayout2 != null) {
            timelineFrameLayout2.setTimelineEmptyPage(true);
        }
    }
}
