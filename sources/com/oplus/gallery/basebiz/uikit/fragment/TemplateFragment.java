package com.oplus.gallery.basebiz.uikit.fragment;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.bottomnavigation.COUINavigationItemView;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.avl;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bvl;
import com.oplus.aiunit.vision.c6a;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.cvl;
import com.oplus.aiunit.vision.dk5;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.evl;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.gma;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.lg8;
import com.oplus.aiunit.vision.mg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.ui7;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.wj5;
import com.oplus.aiunit.vision.wul;
import com.oplus.aiunit.vision.yul;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zul;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.ToolBarMarginAdjust;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController;
import com.oplus.gallery.foundation.ui.systembar.MockNavigationBar;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.support.toolbar.R$dimen;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TemplateFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Lcom/oplus/aiunit/vision/c6a;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "LifecycleNavigationCallbackWrapper", "b", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTemplateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateFragment.kt\ncom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,842:1\n36#2:843\n36#2:848\n55#2,4:849\n329#3,4:844\n262#3,2:855\n262#3,2:857\n1855#4,2:853\n1855#4,2:859\n1855#4,2:861\n1855#4,2:863\n1855#4,2:866\n1#5:865\n*S KotlinDebug\n*F\n+ 1 TemplateFragment.kt\ncom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment\n*L\n270#1:843\n312#1:848\n324#1:849,4\n307#1:844,4\n438#1:855,2\n441#1:857,2\n380#1:853,2\n513#1:859,2\n528#1:861,2\n544#1:863,2\n669#1:866,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class TemplateFragment extends BaseFragment implements c6a {
    public static final /* synthetic */ int c0;
    public int C;
    public COUIEmptyStateView D;
    public BottomNavigationView E;
    public COUIToolbar F;
    public int G;
    public boolean H;
    public boolean O;
    public boolean P;
    public avl Q;
    public ViewTreeObserver.OnWindowFocusChangeListener R;
    public boolean S;
    public a T;
    public ToolBarMarginAdjust Z;
    public com.oplus.gallery.basebiz.sidepane.a a0;
    public final Lazy U = LazyKt.lazy(new i(this));
    public final Lazy V = LazyKt.lazy(g.INSTANCE);
    public final Lazy W = LazyKt.lazy(d.INSTANCE);
    public final ArrayList X = new ArrayList();
    public final wul Y = new wul(this, 0);
    public final Lazy b0 = LazyKt.lazy(f.INSTANCE);

    /* compiled from: TemplateFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment$LifecycleNavigationCallbackWrapper;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class LifecycleNavigationCallbackWrapper implements DefaultLifecycleObserver {

        /* renamed from: a */
        public Function0<Unit> f13494a;

        public LifecycleNavigationCallbackWrapper(Lifecycle lifecycle, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            this.f13494a = function0;
            lifecycle.addObserver(this);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onDestroy(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
            this.f13494a = null;
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }

    /* compiled from: TemplateFragment.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void E1(int i, View view);

        void L0();

        void V(int i);

        void f1(boolean z);

        void h(boolean z);

        void setSubtitle(CharSequence charSequence);

        void setTitle(CharSequence charSequence);

        void x(boolean z);
    }

    /* compiled from: TemplateFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createBottomMenuIfNeed] set mIsShowPressShadow error";
        }
    }

    /* compiled from: TemplateFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<wj5> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final wj5 invoke() {
            return new wj5();
        }
    }

    /* compiled from: TemplateFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment$exitCurrentFragment$1", f = "TemplateFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ TemplateFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TemplateFragment templateFragment, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = templateFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                StringBuilder b = kj1.b(obj, "exitCurrentFragment, ");
                b.append(this.this$0);
                b.append(" isResumed=");
                b.append(this.this$0.isResumed());
                BaseActivity baseActivity = null;
                kg8.e("TemplateFragment", b.toString(), null);
                this.this$0.o3();
                if (this.this$0.isResumed()) {
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity instanceof BaseActivity) {
                        baseActivity = (BaseActivity) activity;
                    }
                    if (baseActivity != null) {
                        baseActivity.onBackPressed();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TemplateFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: TemplateFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<gnb> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gnb invoke() {
            return new gnb();
        }
    }

    /* compiled from: TemplateFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showEmptyPageView. getEmptyPageIconResType error.";
        }
    }

    /* compiled from: TemplateFragment.kt */
    @SourceDebugExtension({"SMAP\nTemplateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateFragment.kt\ncom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment$toolbarFadeAnimator$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,842:1\n1#2:843\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<uim> {
        final /* synthetic */ TemplateFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TemplateFragment templateFragment) {
            super(0);
            this.this$0 = templateFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final uim invoke() {
            COUIToolbar cOUIToolbar = this.this$0.F;
            if (cOUIToolbar != null) {
                return new uim(cOUIToolbar);
            }
            return null;
        }
    }

    public static void G2(TemplateFragment templateFragment) {
        AppCompatActivity appCompatActivity;
        yul yul = new yul(templateFragment);
        templateFragment.setHasOptionsMenu(true);
        FragmentActivity activity = templateFragment.getActivity();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(templateFragment.F);
        }
        LifecycleNavigationCallbackWrapper lifecycleNavigationCallbackWrapper = new LifecycleNavigationCallbackWrapper(templateFragment.getViewLifecycleOwner().getLifecycle(), yul);
        COUIToolbar cOUIToolbar = templateFragment.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.gallery.basebiz.uikit.fragment.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = TemplateFragment.c0;
                    TemplateFragment.LifecycleNavigationCallbackWrapper lifecycleNavigationCallbackWrapper2 = TemplateFragment.LifecycleNavigationCallbackWrapper.this;
                    Intrinsics.checkNotNullParameter(lifecycleNavigationCallbackWrapper2, "$callbackWrapper");
                    Function0<Unit> function0 = lifecycleNavigationCallbackWrapper2.f13494a;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            ToolBarMarginAdjust toolBarMarginAdjust = templateFragment.Z;
            if (toolBarMarginAdjust != null) {
                toolBarMarginAdjust.v(cOUIToolbar);
            }
        }
    }

    public static /* synthetic */ void I2(TemplateFragment templateFragment, int i2, boolean z, boolean z2, int i3) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        templateFragment.H2(i2, z, z2, false);
    }

    public static void M2(ViewGroup viewGroup, ArrayList arrayList) {
        Object obj;
        Intrinsics.checkNotNullParameter(arrayList, "list");
        qi8.d("TemplateFragment - disableAccessibility");
        arrayList.clear();
        try {
            Result.Companion companion = Result.Companion;
            O2(viewGroup, arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setImportantForAccessibility(2);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.P("TemplateFragment", null, new zul(r2), 2);
        }
        qi8.g();
    }

    public static void O2(ViewGroup viewGroup, ArrayList arrayList) {
        ViewGroup viewGroup2;
        ArrayList<View> arrayList2 = new ArrayList<>();
        if (viewGroup != null) {
            viewGroup.addChildrenForAccessibility(arrayList2);
        }
        Iterator<View> it = arrayList2.iterator();
        while (it.hasNext()) {
            View next = it.next();
            arrayList.add(next);
            if (next instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) next;
            } else {
                viewGroup2 = null;
            }
            if (viewGroup2 != null) {
                O2(viewGroup2, arrayList);
            }
        }
        arrayList2.clear();
    }

    public static void r3(ArrayList arrayList) {
        Object obj;
        Intrinsics.checkNotNullParameter(arrayList, "list");
        qi8.d("TemplateFragment - restoreAccessibility");
        try {
            Result.Companion companion = Result.Companion;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setImportantForAccessibility(1);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.P("TemplateFragment", null, new bvl(r3), 2);
        }
        qi8.g();
    }

    public static /* synthetic */ void t3(TemplateFragment templateFragment, boolean z) {
        templateFragment.s3(new cvl(templateFragment), z);
    }

    public final void A3() {
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setPaddingRelative(cOUIToolbar.getPaddingStart(), cOUIToolbar.getPaddingTop(), cOUIToolbar.getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_menu_padding_right), cOUIToolbar.getPaddingBottom());
        }
    }

    public final void H2(int i2, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        Context context;
        boolean z6;
        if (isResumed() || z3) {
            boolean L2 = L2();
            if (this.P != L2) {
                p3();
            }
            if (this.P != L2 || z) {
                this.P = L2;
                if (!this.H || !z2) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                Lazy lazy = this.V;
                ((gnb) lazy.getValue()).c();
                Lazy lazy2 = this.W;
                ((wj5) lazy2.getValue()).c();
                ArrayList arrayList = this.X;
                m3((gnb) lazy.getValue(), (wj5) lazy2.getValue(), arrayList);
                kg8.c("TemplateFragment", 5, new evl(L2, z4, this));
                if (bi8.f2380a) {
                    z5 = ((Boolean) ci8.u2.getValue()).booleanValue();
                } else {
                    z5 = false;
                }
                if (z5) {
                    Intrinsics.checkNotNullParameter("TemplateFragment", TriggerEvent.NOTIFICATION_TAG);
                    Intrinsics.checkNotNullParameter("", "message");
                    if (bi8.f2380a) {
                        z6 = ((Boolean) ci8.z1.getValue()).booleanValue();
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        kg8.H("TemplateFragment", 3, new lg8(""));
                    } else {
                        kg8.H("TemplateFragment", 3, new mg8(""));
                    }
                }
                if (arrayList.size() > 0 && (context = getContext()) != null) {
                    gnb gnb = (gnb) lazy.getValue();
                    boolean z7 = !L2;
                    gnb.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (COUIDarkModeUtil.isNightMode(context)) {
                        gnb.g(false, false);
                    } else {
                        gnb.g(z7, z4);
                    }
                    ((wj5) lazy2.getValue()).g(z7, z4);
                }
            }
            if (i2 > 0) {
                this.H = true;
            }
        }
    }

    public final void J2(ViewGroup viewGroup) {
        Object obj;
        if (P2() != 0 && Q2() == null) {
            BottomNavigationView bottomNavigationView = new BottomNavigationView(getContext());
            bottomNavigationView.setId(R$id.base_bottom_navigation_view);
            if (viewGroup != null) {
                viewGroup.addView(bottomNavigationView);
                viewGroup.setVisibility(8);
            } else {
                View view = getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).addView(bottomNavigationView);
                bottomNavigationView.setVisibility(8);
            }
            Intrinsics.checkNotNullParameter(bottomNavigationView, "navigationView");
            bottomNavigationView.inflateMenu(P2());
            bottomNavigationView.setOnNavigationItemSelectedListener(new ui7(this));
            bottomNavigationView.addOnLayoutChangeListener(new View.OnLayoutChangeListener(bottomNavigationView) { // from class: com.oplus.aiunit.vision.vul
                public final /* synthetic */ BottomNavigationView b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    int i10;
                    int i11 = TemplateFragment.c0;
                    TemplateFragment templateFragment = TemplateFragment.this;
                    Intrinsics.checkNotNullParameter(templateFragment, "this$0");
                    BottomNavigationView bottomNavigationView2 = this.b;
                    Intrinsics.checkNotNullParameter(bottomNavigationView2, "$this_apply");
                    if (!(i2 == i6 && i3 == i7 && i4 == i8 && i5 == i9)) {
                        templateFragment.l3();
                        BottomNavigationView Q2 = templateFragment.Q2();
                        if (Q2 != null) {
                            Context context = Q2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            int width = Q2.getWidth();
                            Rect rect = ogj.f8043a;
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (width >= context.getResources().getDimensionPixelSize(com.oplus.gallery.foundation.util.R$dimen.common_middle_screen_width)) {
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            Q2.setItemLayoutType(i10 ^ 1);
                        }
                    }
                    if (bottomNavigationView2.getHeight() != i9 - i7) {
                        kg8.e("TemplateFragment", "onBottomMenuHeightChanged. height=" + bottomNavigationView2.getHeight(), null);
                        templateFragment.k3(bottomNavigationView2.getHeight());
                    }
                }
            });
            if (((Boolean) this.b0.getValue()).booleanValue()) {
                View findViewById = bottomNavigationView.findViewById(R$id.action_share);
                try {
                    Result.Companion companion = Result.Companion;
                    Field declaredField = COUINavigationItemView.class.getDeclaredField("mIsShowPressShadow");
                    Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                    declaredField.setAccessible(true);
                    declaredField.set(findViewById, Boolean.FALSE);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj);
                if (r5 != null) {
                    kg8.m("TemplateFragment", 3, r5, c.INSTANCE);
                }
            }
            this.E = bottomNavigationView;
            kg8.e("TemplateFragment", "createBottomMenuIfNeed.", null);
        }
    }

    public com.oplus.gallery.basebiz.sidepane.a K2() {
        return null;
    }

    public boolean L2() {
        return this.P;
    }

    public final void N2() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new e(this, null), 2, null);
    }

    public int P2() {
        return 0;
    }

    public final BottomNavigationView Q2() {
        int P2;
        BottomNavigationView bottomNavigationView = this.E;
        if (bottomNavigationView == null) {
            return null;
        }
        if (bottomNavigationView.getVisibility() != 8 || bottomNavigationView.d == (P2 = P2())) {
            return bottomNavigationView;
        }
        bottomNavigationView.inflateMenu(P2);
        return bottomNavigationView;
    }

    public final int R2() {
        int i2;
        Resources resources;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            return Q2.getHeight();
        }
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null) {
            i2 = 0;
        } else {
            i2 = resources.getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.common_bottom_navigation_menu_height);
        }
        return T2() + i2;
    }

    public int S2() {
        int i2;
        fma Z2;
        if (!g3() || (Z2 = Z2()) == null || !hma.h(Z2) || !hma.i(Z2)) {
            i2 = 0;
        } else {
            i2 = hma.f(Z2);
        }
        return k().f14055a.f14056a.intValue() - i2;
    }

    public final int T2() {
        if (W()) {
            return 0;
        }
        return i1(true);
    }

    @StringRes
    public int U2() {
        return -1;
    }

    public int V2() {
        return R$raw.base_empty_view_normal;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0044, code lost:
        if (r6.getBoolean("hide_internal_toolbar") == true) goto L_0x0048;
     */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void W1(android.view.View r5, android.os.Bundle r6) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.W1(r5, r6)
            r6 = 2
            r5.setImportantForAccessibility(r6)
            int r6 = com.oplus.gallery.basebiz.R$id.toolbar
            android.view.View r6 = r5.findViewById(r6)
            com.coui.appcompat.toolbar.COUIToolbar r6 = (com.coui.appcompat.toolbar.COUIToolbar) r6
            if (r6 == 0) goto L_0x0019
            r4.F = r6
        L_0x0019:
            android.os.Bundle r6 = r4.getArguments()
            r0 = 0
            r1 = 0
            if (r6 == 0) goto L_0x0037
            java.lang.String r2 = "from_search_activity"
            boolean r6 = r6.getBoolean(r2, r1)
            r4.S = r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "doViewCreated: isOpenedFromSearchActivity is "
            r6.<init>(r2)
            boolean r2 = r4.S
            java.lang.String r3 = "TemplateFragment"
            com.oplus.aiunit.vision.k3c.a(r6, r2, r3, r0)
        L_0x0037:
            android.os.Bundle r6 = r4.getArguments()
            if (r6 == 0) goto L_0x0047
            java.lang.String r2 = "hide_internal_toolbar"
            boolean r6 = r6.getBoolean(r2)
            r2 = 1
            if (r6 != r2) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r2 = r1
        L_0x0048:
            if (r2 == 0) goto L_0x0054
            com.coui.appcompat.toolbar.COUIToolbar r6 = r4.F
            if (r6 != 0) goto L_0x004f
            goto L_0x0054
        L_0x004f:
            r2 = 8
            r6.setVisibility(r2)
        L_0x0054:
            android.view.ViewTreeObserver r5 = r5.getViewTreeObserver()
            java.lang.String r6 = "getViewTreeObserver(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            com.oplus.aiunit.vision.xul r6 = new com.oplus.aiunit.vision.xul
            r6.<init>()
            r4.R = r6
            r5.addOnWindowFocusChangeListener(r6)
            com.oplus.aiunit.vision.avl r6 = new com.oplus.aiunit.vision.avl
            r6.<init>(r5, r4)
            r4.Q = r6
            boolean r5 = r4.g3()
            if (r5 == 0) goto L_0x0099
            com.oplus.aiunit.vision.fma r5 = r4.Z2()
            if (r5 == 0) goto L_0x0099
            com.oplus.gallery.basebiz.sidepane.a r6 = r4.K2()
            if (r6 == 0) goto L_0x0087
            r5.b(r6)
            r5.i(r6)
            r0 = r6
        L_0x0087:
            r4.a0 = r0
            androidx.fragment.app.FragmentActivity r6 = r4.getActivity()
            if (r6 == 0) goto L_0x0099
            com.oplus.gallery.basebiz.sidepane.ToolBarMarginAdjust r0 = new com.oplus.gallery.basebiz.sidepane.ToolBarMarginAdjust
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r0.<init>(r6, r4, r5)
            r4.Z = r0
        L_0x0099:
            com.coui.appcompat.toolbar.COUIToolbar r5 = r4.F
            if (r5 == 0) goto L_0x00a3
            r5.setUseResponsivePadding(r1)
            r4.A3()
        L_0x00a3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.W1(android.view.View, android.os.Bundle):void");
    }

    public String W2() {
        return "lottie";
    }

    @StringRes
    public int X2() {
        return -1;
    }

    @StringRes
    public int Y2() {
        return R$string.base_no_photo_or_video_tips;
    }

    public final fma Z2() {
        gma gma;
        FragmentActivity activity = getActivity();
        if (activity instanceof gma) {
            gma = (gma) activity;
        } else {
            gma = null;
        }
        if (gma != null) {
            return gma.e();
        }
        return null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (bVar.b()) {
            BottomNavigationView Q2 = Q2();
            boolean z = false;
            if (Q2 != null && Q2.getVisibility() == 0) {
                z = true;
            }
            if (z) {
                k3(R2());
            }
        }
        if (bVar.f14055a.b()) {
            A3();
        }
    }

    public final uim a3() {
        return (uim) this.U.getValue();
    }

    public void b3() {
        int i2;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            Q2.hide();
        }
        if (W()) {
            Context context = getContext();
            if (context != null) {
                i2 = context.getColor(R$color.mock_navibar_bg_color);
            } else {
                i2 = 0;
            }
            FragmentSystemBarController fragmentSystemBarController = this.d;
            MockNavigationBar mockNavigationBar = fragmentSystemBarController.f;
            if (mockNavigationBar != null) {
                fragmentSystemBarController.y(0);
                mockNavigationBar.setBackgroundColorSmooth(i2);
                return;
            }
            return;
        }
        N1(0);
    }

    public void c3() {
        COUIEmptyStateView cOUIEmptyStateView;
        ViewGroup viewGroup;
        if (i3() && (cOUIEmptyStateView = this.D) != null) {
            View view = this.v;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(cOUIEmptyStateView);
            }
        }
    }

    public final boolean d3() {
        if (W() || M1(true) == 0) {
            return false;
        }
        return true;
    }

    public final boolean e3() {
        if (W() || M1(true) != 0) {
            return false;
        }
        return true;
    }

    public final boolean f3() {
        return e01.j().e();
    }

    public boolean g3() {
        return false;
    }

    public final boolean h3() {
        boolean z;
        Context context = getContext();
        if (context != null) {
            z = COUIDarkModeUtil.isNightMode(context);
        } else {
            z = false;
        }
        if (L2() || z) {
            return false;
        }
        return true;
    }

    public boolean i3() {
        return this instanceof MainTabAlbumSetFragment;
    }

    public void j3(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
    }

    public void m3(gnb gnb, wj5 wj5, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(gnb, "lightNightDriver");
        Intrinsics.checkNotNullParameter(wj5, "directionAnimDriver");
        Intrinsics.checkNotNullParameter(arrayList, "elementList");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((dk5) it.next()).g();
        }
        arrayList.clear();
    }

    public void n3(COUIEmptyStateView cOUIEmptyStateView) {
        ViewGroup viewGroup;
        int i2;
        Intrinsics.checkNotNullParameter(cOUIEmptyStateView, "emptyView");
        View view = this.v;
        AppBarLayout appBarLayout = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        int i3 = 0;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof AppBarLayout) {
                    appBarLayout = childAt;
                }
            }
        }
        int i5 = this.C;
        if (i5 != 0) {
            i2 = i5;
        } else {
            AppBarLayout appBarLayout2 = appBarLayout;
            if (appBarLayout2 != null) {
                i3 = appBarLayout2.getHeight();
            }
            i2 = i3;
        }
        zln.p(cOUIEmptyStateView, 0, i2, 0, 0, 13);
        AppBarLayout appBarLayout3 = appBarLayout;
        if (appBarLayout3 != null) {
            appBarLayout3.addOnLayoutChangeListener(this.Y);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        fma Z2;
        super.onDestroy();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            AnimatorSet animatorSet = a3.c;
            animatorSet.removeAllListeners();
            ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
            Intrinsics.checkNotNullExpressionValue(childAnimations, "getChildAnimations(...)");
            for (Animator animator : childAnimations) {
                if (animator instanceof ValueAnimator) {
                    ((ValueAnimator) animator).removeAllUpdateListeners();
                    animator.removeAllListeners();
                }
            }
        }
        ArrayList arrayList = this.X;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((dk5) it.next()).g();
        }
        arrayList.clear();
        Lazy lazy = this.V;
        ((gnb) lazy.getValue()).d();
        ((gnb) lazy.getValue()).c();
        Lazy lazy2 = this.W;
        ((wj5) lazy2.getValue()).d();
        ((wj5) lazy2.getValue()).c();
        if (g3() && (Z2 = Z2()) != null) {
            com.oplus.gallery.basebiz.sidepane.a aVar = this.a0;
            if (aVar != null) {
                Z2.j(aVar);
                Z2.g(aVar);
            }
            this.a0 = null;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        avl avl = this.Q;
        if (avl != null) {
            avl.invoke();
        }
        this.Q = null;
    }

    public final void s3(Function0 function0, boolean z) {
        boolean z2;
        AppCompatActivity appCompatActivity;
        ActionBar supportActionBar;
        if (!isAdded() || isDetached() || getView() == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            FragmentActivity activity = getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            } else {
                appCompatActivity = null;
            }
            if (!(appCompatActivity == null || (supportActionBar = appCompatActivity.getSupportActionBar()) == null)) {
                supportActionBar.setDisplayHomeAsUpEnabled(z);
            }
            LifecycleNavigationCallbackWrapper lifecycleNavigationCallbackWrapper = new LifecycleNavigationCallbackWrapper(getViewLifecycleOwner().getLifecycle(), function0);
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.gallery.basebiz.uikit.fragment.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2 = TemplateFragment.c0;
                        TemplateFragment.LifecycleNavigationCallbackWrapper lifecycleNavigationCallbackWrapper2 = TemplateFragment.LifecycleNavigationCallbackWrapper.this;
                        Intrinsics.checkNotNullParameter(lifecycleNavigationCallbackWrapper2, "$callbackWrapper");
                        Function0<Unit> function02 = lifecycleNavigationCallbackWrapper2.f13494a;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
            }
        }
    }

    @Override // com.oplus.aiunit.vision.taa
    public boolean u() {
        return L2();
    }

    public final void u3(int i2) {
        boolean z;
        this.C = i2;
        COUIEmptyStateView cOUIEmptyStateView = this.D;
        if (cOUIEmptyStateView != null) {
            ViewGroup.LayoutParams layoutParams = cOUIEmptyStateView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = i2;
                cOUIEmptyStateView.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        COUIEmptyStateView cOUIEmptyStateView2 = this.D;
        if (cOUIEmptyStateView2 != null) {
            View view = this.v;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup != null) {
                if (viewGroup.indexOfChild(cOUIEmptyStateView2) != -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    c3();
                }
                viewGroup.addView(cOUIEmptyStateView2, new ViewGroup.LayoutParams(-1, -1));
                n3(cOUIEmptyStateView2);
            }
        }
        COUIEmptyStateView cOUIEmptyStateView3 = this.D;
        if (cOUIEmptyStateView3 != null) {
            cOUIEmptyStateView3.requestLayout();
        }
    }

    public final void v3(COUIToolbar cOUIToolbar, Function0<Unit> function0) {
        boolean z;
        AppCompatActivity appCompatActivity;
        if (!isAdded() || isDetached() || getView() == null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            t3(this, true);
            FragmentActivity activity = getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null) {
                appCompatActivity.setSupportActionBar(cOUIToolbar);
            }
            LifecycleNavigationCallbackWrapper lifecycleNavigationCallbackWrapper = new LifecycleNavigationCallbackWrapper(getViewLifecycleOwner().getLifecycle(), function0);
            if (cOUIToolbar != null) {
                cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.gallery.basebiz.uikit.fragment.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2 = TemplateFragment.c0;
                        TemplateFragment.LifecycleNavigationCallbackWrapper lifecycleNavigationCallbackWrapper2 = TemplateFragment.LifecycleNavigationCallbackWrapper.this;
                        Intrinsics.checkNotNullParameter(lifecycleNavigationCallbackWrapper2, "$callbackWrapper");
                        Function0<Unit> function02 = lifecycleNavigationCallbackWrapper2.f13494a;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
                ToolBarMarginAdjust toolBarMarginAdjust = this.Z;
                if (toolBarMarginAdjust != null) {
                    toolBarMarginAdjust.v(cOUIToolbar);
                }
            }
        }
    }

    public void x3() {
        int i2;
        J2(null);
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            zln.p(Q2, 0, 0, 0, T2(), 7);
            Q2.show();
            Context context = getContext();
            if (context != null) {
                i2 = context.getColor(com.support.appcompat.R$color.coui_color_bottom_bar);
            } else {
                i2 = 0;
            }
            N1(i2);
        }
    }

    public void y3(boolean z) {
        String str;
        String str2;
        boolean z2;
        ViewGroup viewGroup = null;
        if (!i3() || isDetached() || getContext() == null) {
            kg8.e("TemplateFragment", "showEmptyPageView. <" + X1() + ">, skip, support=" + i3() + ", detached=" + isDetached() + ", context=" + getContext(), null);
            return;
        }
        if (z) {
            c3();
            this.D = null;
        }
        if (this.D == null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            this.D = new COUIEmptyStateView(requireContext, null, 0, 0, 14, null);
        }
        COUIEmptyStateView cOUIEmptyStateView = this.D;
        if (cOUIEmptyStateView != null) {
            String str3 = "";
            if (Y2() == -1) {
                str = str3;
            } else {
                str = getString(Y2());
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            cOUIEmptyStateView.setTitleText(str);
            if (X2() == -1) {
                str2 = str3;
            } else {
                str2 = getString(X2());
                Intrinsics.checkNotNullExpressionValue(str2, "getString(...)");
            }
            cOUIEmptyStateView.setSubtitleText(str2);
            if (U2() != -1) {
                str3 = getString(U2());
                Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
            }
            cOUIEmptyStateView.setActionText(str3);
            ((TextView) cOUIEmptyStateView.findViewById(com.support.emptyview.R$id.empty_view_subtitle)).setMaxLines(9);
            View view = this.v;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            }
            if (viewGroup != null) {
                if (viewGroup.indexOfChild(cOUIEmptyStateView) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    n3(cOUIEmptyStateView);
                    return;
                }
                String W2 = W2();
                if (Intrinsics.areEqual(W2, "lottie")) {
                    cOUIEmptyStateView.setAnimRes(V2());
                    viewGroup.addView(cOUIEmptyStateView, 0, new ViewGroup.LayoutParams(-1, -1));
                    n3(cOUIEmptyStateView);
                    cOUIEmptyStateView.playAnimation();
                } else if (Intrinsics.areEqual(W2, "drawable")) {
                    cOUIEmptyStateView.setImageRes(V2());
                    viewGroup.addView(cOUIEmptyStateView, 0, new ViewGroup.LayoutParams(-1, -1));
                    n3(cOUIEmptyStateView);
                } else {
                    kg8.H("TemplateFragment", 3, h.INSTANCE);
                }
            }
        }
    }

    public boolean z3() {
        return !(this instanceof SharedAlbumTimelineFragment);
    }

    /* compiled from: TemplateFragment.kt */
    /* loaded from: classes8.dex */
    public static class b implements a {
        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public void E1(int i, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public void L0() {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public void V(int i) {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public void f1(boolean z) {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public void h(boolean z) {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public void setSubtitle(CharSequence charSequence) {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public void setTitle(CharSequence charSequence) {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public void x(boolean z) {
        }
    }

    public void l3() {
    }

    @Override // com.oplus.aiunit.vision.c6a
    public void m0() {
    }

    public void o3() {
    }

    public void p3() {
    }

    public void k3(int i2) {
    }

    public void q3(boolean z) {
    }
}
