package com.oplus.gallery.business_lib.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.toolbar.COUIActionMenuView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cia;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.d59;
import com.oplus.aiunit.vision.dvl;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fxk;
import com.oplus.aiunit.vision.gza;
import com.oplus.aiunit.vision.h31;
import com.oplus.aiunit.vision.ha2;
import com.oplus.aiunit.vision.ham;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.iam;
import com.oplus.aiunit.vision.j58;
import com.oplus.aiunit.vision.jam;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kam;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.lz7;
import com.oplus.aiunit.vision.mam;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.rmj;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.umj;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wfm;
import com.oplus.aiunit.vision.wv5;
import com.oplus.aiunit.vision.x8j;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.R$layout;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimeNodeViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import com.oplus.gallery.business_lib.ui.menu.FilterMenuHelper;
import com.oplus.gallery.business_lib.util.draganddrop.DropAlbumManager;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$color;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TimeNodeFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/TimeNodeFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment;", "Lcom/oplus/aiunit/vision/uim$a;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimeNodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/TimeNodeFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,783:1\n1855#2,2:784\n350#3:786\n329#3,4:787\n1#4:791\n*S KotlinDebug\n*F\n+ 1 TimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/TimeNodeFragment\n*L\n321#1:784,2\n363#1:786\n364#1:787,4\n*E\n"})
/* loaded from: classes8.dex */
public class TimeNodeFragment extends BaseTimeNodeFragment implements uim.a {
    public static final /* synthetic */ int j1 = 0;
    public View V0;
    public boolean W0;
    public boolean X0;
    public AppBarLayout Y0;
    public AlbumViewData a1;
    public boolean c1;
    public boolean d1;
    public boolean h1;
    public final String S0 = "timeline_fragment";
    public final boolean T0 = true;
    public final boolean U0 = true;
    public boolean Z0 = true;
    public final Lazy b1 = LazyKt.lazy(new i(this));
    public String e1 = "";
    public int f1 = -1;
    public int g1 = -1;
    public final Lazy i1 = LazyKt.lazy(new d(this));

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13706a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            this.f13706a = TimeNodeFragment.this.P3().w();
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void E1(int i, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            kg8.e("TimeNodeFragment", "setListScrollStateIdle, scrollPosition = " + i, null);
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void L0() {
            int i = TimeNodeFragment.j1;
            TimeNodeFragment timeNodeFragment = TimeNodeFragment.this;
            timeNodeFragment.v3(timeNodeFragment.F, new dvl(timeNodeFragment));
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void V(int i) {
            boolean z;
            int i2 = TimeNodeFragment.j1;
            TimeNodeFragment timeNodeFragment = TimeNodeFragment.this;
            COUIPopupListWindow cOUIPopupListWindow = timeNodeFragment.E4().f;
            if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                timeNodeFragment.H = true;
                TemplateFragment.I2(timeNodeFragment, timeNodeFragment.P3().G(), false, false, 14);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void f1(boolean z) {
            int i = TimeNodeFragment.j1;
            COUIToolbar cOUIToolbar = TimeNodeFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(false);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            TimeNodeFragment timeNodeFragment = TimeNodeFragment.this;
            if (timeNodeFragment.isResumed()) {
                if (this.f13706a == z) {
                    timeNodeFragment.K4(z);
                } else {
                    int i = TimeNodeFragment.j1;
                    uim a3 = timeNodeFragment.a3();
                    if (a3 != null) {
                        a3.a();
                        Intrinsics.checkNotNullParameter(timeNodeFragment, "toolbarAnimationListener");
                        a3.f10829a = timeNodeFragment;
                        a3.b();
                    }
                }
                this.f13706a = z;
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setSubtitle(CharSequence charSequence) {
            boolean z = this.f13706a;
            TimeNodeFragment timeNodeFragment = TimeNodeFragment.this;
            if (z) {
                int i = TimeNodeFragment.j1;
                COUIToolbar cOUIToolbar = timeNodeFragment.F;
                if (cOUIToolbar != null) {
                    cOUIToolbar.setSubtitle("");
                    return;
                }
                return;
            }
            int i2 = TimeNodeFragment.j1;
            COUIToolbar cOUIToolbar2 = timeNodeFragment.F;
            if (cOUIToolbar2 != null) {
                cOUIToolbar2.setSubtitle(charSequence);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            int i = TimeNodeFragment.j1;
            COUIToolbar cOUIToolbar = TimeNodeFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(charSequence);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void x(boolean z) {
            View view = TimeNodeFragment.this.V0;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public class b extends n58 {
        public final /* synthetic */ TimeNodeFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TimeNodeFragment timeNodeFragment, Fragment fragment) {
            super(fragment);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.b = timeNodeFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            this.b.O1(true);
        }

        @Override // com.oplus.aiunit.vision.n58
        public void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            int i2;
            boolean z2;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            boolean z3 = true;
            TimeNodeFragment timeNodeFragment = this.b;
            if (z) {
                int i3 = TimeNodeFragment.j1;
                COUIPopupListWindow cOUIPopupListWindow = timeNodeFragment.E4().f;
                if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    timeNodeFragment.q(timeNodeFragment.h3());
                    hma.d(timeNodeFragment.Z2(), timeNodeFragment.getContext(), timeNodeFragment.L2());
                }
            }
            Insets d = qol.d(windowInsetsCompat, true);
            if (timeNodeFragment.W()) {
                i = d.bottom;
                BottomNavigationView Q2 = timeNodeFragment.Q2();
                if (Q2 == null || !Q2.a()) {
                    z3 = false;
                }
                if (z3) {
                    Context context = timeNodeFragment.getContext();
                    if (context != null) {
                        i2 = context.getColor(R$color.coui_color_bottom_bar);
                    } else {
                        i2 = 0;
                    }
                    timeNodeFragment.N1(i2);
                } else {
                    timeNodeFragment.N1(0);
                }
            } else {
                i = 0;
            }
            timeNodeFragment.I0(d.left, 0, d.right, i);
        }
    }

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ View $view;
        final /* synthetic */ TimeNodeFragment this$0;

        /* compiled from: TimeNodeFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<String, String, Unit> {
            final /* synthetic */ TimeNodeFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimeNodeFragment timeNodeFragment) {
                super(2);
                this.this$0 = timeNodeFragment;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                invoke(str, str2);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 1>");
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    activity.invalidateOptionsMenu();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TimeNodeFragment timeNodeFragment, View view) {
            super(0);
            this.this$0 = timeNodeFragment;
            this.$view = view;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Resources resources;
            this.this$0.F4(this.$view);
            this.this$0.I4();
            this.this$0.P3().setSwitchCallback(new a(this.this$0));
            Context context = this.this$0.getContext();
            if (!(context == null || (resources = context.getResources()) == null)) {
                TimeNodeFragment timeNodeFragment = this.this$0;
                timeNodeFragment.G = resources.getDimensionPixelSize(R$dimen.main_timeline_margin_top) + resources.getDimensionPixelSize(R$dimen.common_toolbar_padding_top) + timeNodeFragment.P3().getPaddingTop();
            }
            d3c.a(new StringBuilder("doViewCreated, scrollPositionToImmersive = "), this.this$0.G, "TimeNodeFragment", null);
        }
    }

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ TimeNodeFragment this$0;

        /* compiled from: TimeNodeFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends FilterMenuHelper {
            public final /* synthetic */ TimeNodeFragment m;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimeNodeFragment timeNodeFragment, FragmentActivity fragmentActivity, COUIActionMenuView cOUIActionMenuView, int i, TimelineViewModel timelineViewModel) {
                super(fragmentActivity, cOUIActionMenuView, i, !(timelineViewModel instanceof cia) ? null : timelineViewModel, null, null);
                this.m = timeNodeFragment;
            }

            @Override // com.oplus.gallery.business_lib.ui.menu.FilterMenuHelper
            public final void b() {
                boolean z;
                TimeNodeFragment timeNodeFragment = this.m;
                MenuItem menuItem = timeNodeFragment.J0;
                if (menuItem != null) {
                    if (!timeNodeFragment.X0 || BaseTimeNodeFragment.X3(timeNodeFragment)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    menuItem.setVisible(z);
                }
                TemplateFragment.I2(timeNodeFragment, timeNodeFragment.P3().G(), true, false, 8);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TimeNodeFragment timeNodeFragment) {
            super(0);
            this.this$0 = timeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            TimeNodeFragment timeNodeFragment = this.this$0;
            int i = TimeNodeFragment.j1;
            COUIToolbar cOUIToolbar = timeNodeFragment.F;
            COUIActionMenuView menuView = cOUIToolbar != null ? cOUIToolbar.getMenuView() : null;
            Lazy lazy = lz7.f6983a;
            return new a(this.this$0, activity, menuView, ((Number) lz7.c.getValue()).intValue(), this.this$0.Q3());
        }
    }

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ View $view;
        final /* synthetic */ TimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TimeNodeFragment timeNodeFragment, View view) {
            super(0);
            this.this$0 = timeNodeFragment;
            this.$view = view;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AppBarLayout appBarLayout;
            this.this$0.Y0 = (AppBarLayout) this.$view.findViewById(R$id.appbar_layout);
            this.this$0.V0 = this.$view.findViewById(R$id.divider);
            AppBarLayout appBarLayout2 = this.this$0.Y0;
            if (appBarLayout2 != null) {
                appBarLayout2.setVisibility(0);
            }
            TimeNodeFragment timeNodeFragment = this.this$0;
            if (timeNodeFragment.O && (appBarLayout = timeNodeFragment.Y0) != null) {
                appBarLayout.setBackground(ResourcesCompat.getDrawable(this.$view.getResources(), 17170445, this.$view.getContext().getTheme()));
            }
            TimeNodeFragment timeNodeFragment2 = this.this$0;
            yim.c(timeNodeFragment2, true, 4, timeNodeFragment2.P3(), true, null, 76);
            TimeNodeFragment timeNodeFragment3 = this.this$0;
            timeNodeFragment3.T = new a();
        }
    }

    /* compiled from: TimeNodeFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment$onDataReloadFinish$1", f = "TimeNodeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $type;
        int label;
        final /* synthetic */ TimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimeNodeFragment timeNodeFragment, String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = timeNodeFragment;
            this.$type = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, this.$type, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                TimeNodeFragment timeNodeFragment = this.this$0;
                String str = this.$type;
                int i = TimeNodeFragment.j1;
                timeNodeFragment.G4(str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshCurrentEmptyPage before refreshEmptyPage";
        }
    }

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $topPadding;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$topPadding = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshFastScrollViewMargin, top = " + this.$topPadding;
        }
    }

    /* compiled from: TimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TimeNodeFragment timeNodeFragment) {
            super(0);
            this.this$0 = timeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_timeline_view_padding_bottom));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (isResumed()) {
            hma.d(Z2(), getContext(), L2());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public void C4(int i2) {
        uim a3 = a3();
        if (a3 == null || !a3.b) {
            super.C4(i2);
        }
    }

    public final String D4(int i2) {
        Resources resources;
        if (i2 <= 0) {
            return "";
        }
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return null;
        }
        return resources.getQuantityString(R$plurals.common_item_count, i2, Integer.valueOf(i2));
    }

    public final FilterMenuHelper E4() {
        return (FilterMenuHelper) this.i1.getValue();
    }

    public void F4(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        qi8.b("TimeNodeFragment.initToolbar", new e(this, view));
    }

    public final void G4(String str) {
        if (Intrinsics.areEqual(str, P3().n.d.i.f4628a)) {
            kg8.c(this.e0, 5, g.INSTANCE);
            H4();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }
    }

    public void H4() {
        BaseActivity baseActivity;
        boolean z;
        if (V3()) {
            P3().setOverScrollEnable(false);
            if (!BaseTimeNodeFragment.X3(this)) {
                Ref.IntRef intRef = new Ref.IntRef();
                FragmentActivity activity = getActivity();
                List<StackEntry> list = null;
                if (activity instanceof BaseActivity) {
                    baseActivity = (BaseActivity) activity;
                } else {
                    baseActivity = null;
                }
                if (baseActivity != null) {
                    j58 j58 = baseActivity.d;
                    if (j58 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
                        j58 = null;
                    }
                    synchronized (j58) {
                        Object clone = j58.c.clone();
                        if (clone instanceof List) {
                            list = (List) clone;
                        }
                    }
                    if (list != null) {
                        for (StackEntry stackEntry : list) {
                            if (StringsKt__StringsKt.contains$default(stackEntry.getTag(), "com.oplus.gallery.photo_page.ui.PhotoFragment", false, 2, (Object) null)) {
                                intRef.element++;
                            }
                        }
                    }
                }
                kg8.i("TimeNodeFragment", new jam(intRef), 2);
                if (intRef.element <= 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    View view = getView();
                    if (view != null) {
                        view.post(new h31(this, 3));
                        return;
                    }
                    return;
                }
            }
            y3(false);
        } else {
            P3().setOverScrollEnable(true);
            c3();
        }
        TemplateFragment.I2(this, P3().G(), true, false, 8);
    }

    public void I4() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.main_timeline_margin_top) + B(true) + getResources().getDimensionPixelSize(com.support.toolbar.R$dimen.toolbar_min_height);
        FastScrollerButtonView fastScrollerButtonView = this.j0;
        if (fastScrollerButtonView != null) {
            kg8.c("TimeNodeFragment", 3, new h(dimensionPixelSize));
            ViewGroup.LayoutParams layoutParams = fastScrollerButtonView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i2 = marginLayoutParams.topMargin;
            } else {
                i2 = 0;
            }
            if (i2 != dimensionPixelSize) {
                ViewGroup.LayoutParams layoutParams2 = fastScrollerButtonView.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.topMargin = dimensionPixelSize;
                    fastScrollerButtonView.setLayoutParams(marginLayoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public int J3() {
        return com.oplus.gallery.business_lib.R$id.timeline_fast_scroller;
    }

    public void J4() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.L0();
        }
        TemplateFragment.a aVar2 = this.T;
        if (aVar2 != null) {
            aVar2.h(P3().w());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public com.oplus.gallery.framework.abilities.data.model.a K3(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return (com.oplus.gallery.framework.abilities.data.model.a) qi8.b("TimeNodeFragment.getModel", new iam(this, str, bundle));
    }

    public final void K4(boolean z) {
        TemplateFragment.a aVar;
        ActionBar supportActionBar;
        AppCompatActivity appCompatActivity;
        ActionBar supportActionBar2;
        AppCompatActivity appCompatActivity2;
        ActionBar supportActionBar3;
        String str;
        if (z) {
            C4(Integer.MIN_VALUE);
            TemplateFragment.a aVar2 = this.T;
            if (aVar2 != null) {
                aVar2.setSubtitle("");
            }
        } else {
            TemplateFragment.t3(this, true);
            TemplateFragment.a aVar3 = this.T;
            if (aVar3 != null) {
                aVar3.f1(false);
            }
            TemplateFragment.a aVar4 = this.T;
            AppCompatActivity appCompatActivity3 = null;
            if (aVar4 != null) {
                AlbumViewData albumViewData = this.a1;
                if (albumViewData != null) {
                    str = albumViewData.getTitle();
                } else {
                    str = null;
                }
                aVar4.setTitle(str);
            }
            if (L2()) {
                FragmentActivity activity = getActivity();
                if (activity instanceof AppCompatActivity) {
                    appCompatActivity2 = (AppCompatActivity) activity;
                } else {
                    appCompatActivity2 = null;
                }
                if (!(appCompatActivity2 == null || (supportActionBar3 = appCompatActivity2.getSupportActionBar()) == null)) {
                    supportActionBar3.setHomeAsUpIndicator(R$drawable.base_menu_ic_back_arrow_sliding_up);
                }
            } else {
                FragmentActivity activity2 = getActivity();
                if (activity2 instanceof AppCompatActivity) {
                    appCompatActivity = (AppCompatActivity) activity2;
                } else {
                    appCompatActivity = null;
                }
                if (!(appCompatActivity == null || (supportActionBar2 = appCompatActivity.getSupportActionBar()) == null)) {
                    supportActionBar2.setHomeAsUpIndicator(com.support.appcompat.R$drawable.coui_back_arrow);
                }
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 instanceof AppCompatActivity) {
                appCompatActivity3 = (AppCompatActivity) activity3;
            }
            if (!(appCompatActivity3 == null || (supportActionBar = appCompatActivity3.getSupportActionBar()) == null)) {
                supportActionBar.setHomeActionContentDescription(R$string.base_description_home_as_up);
            }
            String D4 = D4(P3().n.d.j);
            if ((true ^ (this instanceof SharedAlbumTimelineFragment)) && (aVar = this.T) != null) {
                aVar.setSubtitle(D4);
            }
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 != null) {
            activity4.invalidateOptionsMenu();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean L2() {
        boolean z;
        COUIPopupListWindow cOUIPopupListWindow = E4().f;
        if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Context context = getContext();
            if (context != null) {
                return COUIDarkModeUtil.isNightMode(context);
            }
        } else {
            if (RangesKt.coerceAtLeast(P3().getScrollY(), 0) + P3().G() > this.G) {
                return true;
            }
        }
        return false;
    }

    public void L4(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        kg8.e(this.e0, "setViewData. viewData=" + albumViewData, null);
        this.a1 = albumViewData;
    }

    @Override // com.oplus.aiunit.vision.uim.a
    public void M() {
        uim a3 = a3();
        if (a3 != null) {
            a3.b = !P3().w();
        }
        K4(P3().w());
    }

    public final void M4(int i2) {
        boolean z;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            boolean z2 = true;
            if (Q2.getVisibility() != 8) {
                z = true;
            } else {
                z = false;
            }
            TimelineView timelineView = null;
            if (!z) {
                Q2 = null;
            }
            if (Q2 != null) {
                int intValue = ((Number) this.b1.getValue()).intValue() + i2;
                TimelineView P3 = P3();
                if (intValue == P3.getPaddingBottom()) {
                    z2 = false;
                }
                if (z2) {
                    timelineView = P3;
                }
                if (timelineView != null) {
                    timelineView.setPadding(timelineView.getPaddingLeft(), timelineView.getPaddingTop(), timelineView.getPaddingRight(), intValue);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public boolean O3() {
        return this.T0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int P2() {
        if (this.d1) {
            return R$menu.base_selection_label_timeline_without_creation_append_to_split_tab;
        }
        return R$menu.base_selection_album_without_creation;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        boolean z;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        qi8.b("TimeNodeFragment.doViewCreated", new c(this, view));
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("selectionData.key")) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            P3().setCanShowZoomInMode(true);
        }
        TimelineView P3 = P3();
        P3.getClass();
        Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
        P3.getTimelineViewModel().q.observe(this, new TimelineView.w(new wfm(P3)));
        if (o2() && (view2 = this.v) != null) {
            new DropAlbumManager(this).f(view2, this.a1);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int Y2() {
        if (BaseTimeNodeFragment.X3(this)) {
            return R$string.main_filter_empty_result;
        }
        return R$string.base_no_photo_or_video_tips;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public int Z1() {
        return R$layout.main_fragment_timeline;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public boolean Z3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public boolean a4() {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void b3() {
        super.b3();
        TimelineView P3 = P3();
        P3.setPadding(P3.getPaddingLeft(), P3.getPaddingTop(), P3.getPaddingRight(), ((Number) this.b1.getValue()).intValue());
        if (P3().G() > P3().F()) {
            P3().L();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public boolean b4() {
        return this.U0;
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

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public String e2() {
        return this.S0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public void f4(List list, int i2, int i3, int i4, int i5) {
        Unit unit;
        Resources resources;
        nrj nrj;
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        Intrinsics.checkNotNullParameter(list, "oliveImageDurations");
        super.f4(list, i2, i3, i4, i5);
        TrackCallerEntry trackCallerEntry = new TrackCallerEntry(e2(), Q3().O(), d2(), null, null, 24, null);
        if (i2 == R$id.action_remove_from_label) {
            if (P3().getTimelineViewModel().K() != null) {
                BottomMenuHelper H3 = H3();
                int i6 = this.f1;
                String str = this.e1;
                H3.getClass();
                Intrinsics.checkNotNullParameter(str, "labelName");
                Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
                Ref.IntRef intRef = new Ref.IntRef();
                Ref.IntRef intRef2 = new Ref.IntRef();
                WeakReference<BaseActivity> weakReference = H3.f13559a;
                if (weakReference == null || (baseActivity2 = weakReference.get()) == null) {
                    resources = null;
                } else {
                    resources = baseActivity2.getResources();
                }
                if (resources == null) {
                    StringBuilder sb = new StringBuilder("doRemoveLabelFromSelectionAction: Activity get is ");
                    if (weakReference != null) {
                        baseActivity = weakReference.get();
                    } else {
                        baseActivity = null;
                    }
                    sb.append(baseActivity);
                    kg8.l("BottomMenuHelper", 3, sb.toString(), null);
                } else {
                    WeakReference<nrj> weakReference2 = H3.b;
                    if (!(weakReference2 == null || (nrj = weakReference2.get()) == null)) {
                        nrj.submitSelection(new ha2(H3, intRef, intRef2, resources, trackCallerEntry, i6));
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.u("TimeNodeFragment", null, kam.INSTANCE, 2);
            }
            rkb.b("26", d2(), i3, i4, null, 48);
            return;
        }
        int i7 = R$id.action_more_info;
        if (i2 == i7) {
            ArrayList arrayList = new ArrayList();
            if (this.d1) {
                arrayList.add(new cxc(R$string.base_trim_item, false, 6));
            }
            arrayList.add(new cxc(R$string.base_export_video, false, 6));
            arrayList.add(new cxc(R$string.base_move_to_gallery, false, 6));
            arrayList.add(new cxc(R$string.base_copy_to, false, 6));
            if (this.t0 == null) {
                this.t0 = Boolean.valueOf(d59.a());
            }
            if (Intrinsics.areEqual(this.t0, Boolean.TRUE)) {
                arrayList.add(new cxc(R$string.gif_synthesis_item_gif_composition, false, 6));
            }
            arrayList.add(new cxc(R$string.base_convert_photo_to_pdf_photopage, false, 6));
            if (bq4.e("feature_is_support_safe_box_album", false, 6)) {
                arrayList.add(new cxc(R$string.base_safe_encryption_nemu, false, 6));
            }
            BottomMenuHelper H32 = H3();
            BottomNavigationView Q2 = Q2();
            String g2 = g2(null);
            fue K = P3().getTimelineViewModel().K();
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            H32.v(this, Q2, g2, K, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.lam
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                    invoke((List<fue>) list2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(List<fue> list2, int i8) {
                    ((TimeNodeFragment) this.receiver).e4(i8);
                }
            }), trackCallerEntry, i7, arrayList);
            rkb.b("27", d2(), i3, i4, null, 48);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public String g2(String str) {
        if (this.c1) {
            return "location_album_page";
        }
        if (this.d1) {
            return null;
        }
        return "timeline_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public List<jt1<?>> g4() {
        ArrayList arrayList = new ArrayList();
        int S2 = S2();
        Context context = getContext();
        if (context != null) {
            if (!this.N0 || !this.M0) {
                Lazy lazy = bbm.f2297a;
                arrayList.add(new fxk(bbm.b(S2, context), LifecycleOwnerKt.getLifecycleScope(this)));
            } else {
                Lazy lazy2 = bbm.f2297a;
                arrayList.add(new gza(bbm.b(S2, context), LifecycleOwnerKt.getLifecycleScope(this)));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public ArrayList h4() {
        AppUiResponder.b k = k();
        Lazy lazy = bbm.f2297a;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        x8j c2 = bbm.c(requireContext, k.f14055a.f14056a.intValue(), k.b.f14056a.intValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.oplus.gallery.business_lib.timeline.viewmodel.f(c2, new mam(this), false));
        return arrayList;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public n58 i() {
        return new b(this, this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean i3() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public TimelineViewModel i4() {
        ViewModel viewModel = new ViewModelProvider(this).get(TimeNodeViewModel.class);
        ((TimeNodeViewModel) viewModel).O = b4();
        return (TimelineViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public void j4(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str, "type");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new f(this, str, null), 2, null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void k3(int i2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        M4(i2);
        FastScrollerButtonView fastScrollerButtonView = this.j0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (fastScrollerButtonView != null) {
            layoutParams = fastScrollerButtonView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            if (i2 != marginLayoutParams.bottomMargin) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                marginLayoutParams2 = marginLayoutParams;
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = i2;
                FastScrollerButtonView fastScrollerButtonView2 = this.j0;
                if (fastScrollerButtonView2 != null) {
                    fastScrollerButtonView2.setLayoutParams(marginLayoutParams2);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public void k4() {
        TemplateFragment.a aVar;
        super.k4();
        if (getContext() != null && (aVar = this.T) != null) {
            aVar.h(true);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public void l4() {
        TemplateFragment.a aVar;
        super.l4();
        if (getContext() != null && (aVar = this.T) != null) {
            aVar.h(false);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qi8.d("TimeNodeFragment.onCreate");
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("media-path");
            if (string != null) {
                Intrinsics.checkNotNull(string);
                L4(new AlbumViewData(string, 0, "/Local/TimelineAlbum", true, 0, 0, arguments.getString("album_title"), null, null, null, null, null, 0, 8064, null));
            }
            this.Z0 = arguments.getBoolean("show_map_title", true);
            this.f1 = arguments.getInt("key_label_id");
            String string2 = arguments.getString("key_label_name", getString(R$string.label_group_title));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.e1 = string2;
            String string3 = arguments.getString("ALBUM_NAVIGATION_TRACK_PAGE_ID");
            if (string3 != null) {
                x2(string3);
            }
            this.g1 = arguments.getInt("key_label_type", -1);
        }
        this.c1 = Intrinsics.areEqual(d2(), "local_album");
        this.d1 = Intrinsics.areEqual(d2(), "label_album");
        qi8.g();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Drawable drawable;
        MenuButton menuButton;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            menu.clear();
            if (P3().w()) {
                COUIToolbar cOUIToolbar = this.F;
                if (cOUIToolbar != null) {
                    cOUIToolbar.setIsTitleCenterStyle(true);
                }
                TemplateFragment.t3(this, false);
                menuInflater.inflate(R$menu.base_opt_album_button_cancel, menu);
                MenuItem findItem = menu.findItem(R$id.action_cancel);
                if (findItem != null) {
                    View actionView = findItem.getActionView();
                    if (actionView instanceof MenuButton) {
                        menuButton = (MenuButton) actionView;
                    } else {
                        menuButton = null;
                    }
                    this.K0 = menuButton;
                    if (menuButton != null) {
                        menuButton.setOnClickListener(new ham(0, this, findItem));
                    }
                }
            } else {
                menuInflater.inflate(R$menu.base_opt_album_unselection, menu);
                v4(menu.findItem(R$id.action_filter));
                MenuItem menuItem = this.L0;
                if (menuItem != null) {
                    if (BaseTimeNodeFragment.X3(this)) {
                        drawable = wv5.d(R$drawable.main_ic_filter_highlight, getContext());
                    } else {
                        drawable = wv5.d(R$drawable.main_ic_filter_unselect_dark, getContext());
                    }
                    menuItem.setIcon(drawable);
                }
                MenuItem findItem2 = menu.findItem(R$id.action_select);
                if (findItem2 != null) {
                    findItem2.setEnabled(!V3());
                }
            }
            TemplateFragment.I2(this, P3().G(), true, false, 8);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        COUIPopupListWindow cOUIPopupListWindow = E4().f;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed() || e8k.g()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R$id.action_cancel) {
            Q3().exitSelectionMode();
        } else if (itemId == R$id.action_select) {
            Q3().enterSelectionMode();
        } else if (itemId == 16908332) {
            Q3().exitSelectionMode();
        } else if (itemId == R$id.action_filter) {
            FilterMenuHelper E4 = E4();
            COUIPopupListWindow cOUIPopupListWindow = E4.f;
            if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                COUIPopupListWindow cOUIPopupListWindow2 = E4.f;
                if (cOUIPopupListWindow2 != null) {
                    cOUIPopupListWindow2.dismiss();
                }
            } else {
                E4.c(false, null);
            }
        } else {
            kim.h(menuItem.getTitle());
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        J4();
        H4();
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.V(P3().G());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        if (this.S && this.g1 == 128 && !this.h1) {
            umj.c("2006004007", new rmj(this.e1, umj.f10885a, 1));
        }
        return super.q2();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void r4(int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        if (P3().w() || !(!(this instanceof SharedAlbumTimelineFragment))) {
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setSubtitle("");
            }
        } else {
            COUIToolbar cOUIToolbar2 = this.F;
            if (cOUIToolbar2 != null) {
                cOUIToolbar2.setSubtitle(D4(i2));
            }
        }
        kg8.e(this.e0, "onTotalCountChanged, type:" + str + " totalCount=" + i2, null);
        G4(str);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public void s4(int i2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putInt("key_label_id", this.f1);
        bundle.putBoolean("key_from_label", this.d1);
        bundle.putString("key_label_name", this.e1);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void x3() {
        super.x3();
        M4(R2());
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void x4(int i2, boolean z) {
        super.x4(i2, z);
        if (this.S && this.g1 == 128) {
            this.h1 = true;
            umj.c("2006004007", new rmj(this.e1, umj.f10885a, 2));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public boolean z4() {
        return this.Z0;
    }
}
