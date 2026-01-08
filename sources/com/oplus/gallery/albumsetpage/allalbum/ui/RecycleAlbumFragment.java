package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.bk3;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.ewk;
import com.oplus.aiunit.vision.fd3;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kh0;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nji;
import com.oplus.aiunit.vision.oji;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.sb2;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.tb2;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tji;
import com.oplus.aiunit.vision.tki;
import com.oplus.aiunit.vision.uji;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vki;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wb2;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yji;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zu9;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.RecycleAlbumViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.timeline.Level;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: RecycleAlbumFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/RecycleAlbumFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRecycleAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/RecycleAlbumFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n162#2,8:732\n36#3:740\n1#4:741\n*S KotlinDebug\n*F\n+ 1 RecycleAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/RecycleAlbumFragment\n*L\n178#1:732,8\n215#1:740\n*E\n"})
/* loaded from: classes8.dex */
public final class RecycleAlbumFragment extends BaseAlbumFragment {
    public static final PathInterpolator h2 = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public BottomNavigationView U1;
    public boolean X1;
    public boolean Y1;
    public sji Z1;
    public boolean a2;
    public boolean b2;
    public HeaderTipScrollBehavior g2;
    public final String S1 = "recycle_album_fragment";
    public final Bundle T1 = new Bundle();
    public int V1 = -1;
    public int W1 = -1;
    public final Lazy c2 = LazyKt.lazy(k.INSTANCE);
    public final c d2 = new c(this);
    public final Lazy e2 = LazyKt.lazy(new b(this));
    public final Lazy f2 = LazyKt.lazy(new a(this));

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<MenuItem> {
        final /* synthetic */ RecycleAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecycleAlbumFragment recycleAlbumFragment) {
            super(0);
            this.this$0 = recycleAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MenuItem invoke() {
            Menu menu;
            BottomNavigationView Q2 = this.this$0.Q2();
            if (Q2 == null || (menu = Q2.getMenu()) == null) {
                return null;
            }
            return menu.findItem(R$id.action_delete_recycled);
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<MenuItem> {
        final /* synthetic */ RecycleAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(RecycleAlbumFragment recycleAlbumFragment) {
            super(0);
            this.this$0 = recycleAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MenuItem invoke() {
            Menu menu;
            BottomNavigationView Q2 = this.this$0.Q2();
            if (Q2 == null || (menu = Q2.getMenu()) == null) {
                return null;
            }
            return menu.findItem(R$id.action_restore_recycled);
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RecycleAlbumFragment f13327a;

        public c(RecycleAlbumFragment recycleAlbumFragment) {
            this.f13327a = recycleAlbumFragment;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Intrinsics.checkNotNullParameter(view, "v");
            PathInterpolator pathInterpolator = RecycleAlbumFragment.h2;
            RecycleAlbumFragment recycleAlbumFragment = this.f13327a;
            recycleAlbumFragment.l5();
            ewk ewk = recycleAlbumFragment.N0;
            if (ewk != null) {
                ewk.r();
            }
            if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                recycleAlbumFragment.E4().k0();
            }
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ RecycleAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RecycleAlbumFragment recycleAlbumFragment) {
            super(0);
            this.this$0 = recycleAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            ewk ewk = this.this$0.N0;
            if (ewk != null) {
                ewk.s();
            }
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends BaseListFragment<qlc, vbb>.a {
        public final /* synthetic */ RecycleAlbumFragment d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(RecycleAlbumFragment recycleAlbumFragment) {
            super(true);
            this.d = recycleAlbumFragment;
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment.a, com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            boolean z2;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            super.b(windowInsetsCompat, z);
            boolean z3 = true;
            qol.d(windowInsetsCompat, true);
            RecycleAlbumFragment recycleAlbumFragment = this.d;
            int i = 0;
            recycleAlbumFragment.y(0);
            BottomNavigationView Q2 = recycleAlbumFragment.Q2();
            if (Q2 == null || !Q2.a()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                BottomNavigationView bottomNavigationView = recycleAlbumFragment.U1;
                if (bottomNavigationView == null || !bottomNavigationView.a()) {
                    z3 = false;
                }
                if (!z3) {
                    return;
                }
            }
            Context context = recycleAlbumFragment.getContext();
            if (context != null) {
                i = context.getColor(R$color.coui_color_bottom_bar);
            }
            recycleAlbumFragment.N1(i);
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment$onResume$2", f = "RecycleAlbumFragment.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ RecycleAlbumFragment this$0;

        /* compiled from: RecycleAlbumFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment$onResume$2$1", f = "RecycleAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $needVerify;
            final /* synthetic */ boolean $pwd;
            int label;
            final /* synthetic */ RecycleAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecycleAlbumFragment recycleAlbumFragment, boolean z, boolean z2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = recycleAlbumFragment;
                this.$pwd = z;
                this.$needVerify = z2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$pwd, this.$needVerify, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecycleAlbumFragment recycleAlbumFragment = this.this$0;
                    recycleAlbumFragment.a2 = this.$pwd;
                    recycleAlbumFragment.b2 = this.$needVerify;
                    if (!recycleAlbumFragment.n0) {
                        recycleAlbumFragment.j5();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(RecycleAlbumFragment recycleAlbumFragment, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = recycleAlbumFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean b = kh0.b(this.this$0.getContext());
                boolean d = kh0.d(this.this$0.getContext());
                MainCoroutineDispatcher main = Dispatchers.getMain();
                a aVar = new a(this.this$0, b, d, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ RecycleAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(RecycleAlbumFragment recycleAlbumFragment) {
            super(0);
            this.this$0 = recycleAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            RecycleAlbumFragment recycleAlbumFragment = this.this$0;
            PathInterpolator pathInterpolator = RecycleAlbumFragment.h2;
            AppBarLayout appBarLayout = recycleAlbumFragment.r0;
            if (appBarLayout != null) {
                appBarLayout.removeOnLayoutChangeListener(recycleAlbumFragment.Y);
            }
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ RecycleAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(RecycleAlbumFragment recycleAlbumFragment) {
            super(0);
            this.this$0 = recycleAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            RecycleAlbumFragment recycleAlbumFragment = this.this$0;
            PathInterpolator pathInterpolator = RecycleAlbumFragment.h2;
            AppBarLayout appBarLayout = recycleAlbumFragment.r0;
            if (appBarLayout != null) {
                appBarLayout.addOnLayoutChangeListener(recycleAlbumFragment.Y);
            }
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment$onTotalCountChanged$1", f = "RecycleAlbumFragment.kt", i = {}, l = {403}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ RecycleAlbumFragment this$0;

        /* compiled from: RecycleAlbumFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment$onTotalCountChanged$1$1", f = "RecycleAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Bundle $bundle;
            int label;
            final /* synthetic */ RecycleAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecycleAlbumFragment recycleAlbumFragment, Bundle bundle, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = recycleAlbumFragment;
                this.$bundle = bundle;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$bundle, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.T1.clear();
                    this.this$0.T1.putAll(this.$bundle);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(RecycleAlbumFragment recycleAlbumFragment, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = recycleAlbumFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bundle bundle;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
                if (listViewModel != 0) {
                    bundle = listViewModel.getSpecifiedCount();
                } else {
                    bundle = null;
                }
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                a aVar = new a(this.this$0, bundle, null);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ RecycleAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(RecycleAlbumFragment recycleAlbumFragment) {
            super(0);
            this.this$0 = recycleAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showRedDot = " + this.this$0.X1 + ", showGuide = " + this.this$0.Y1 + ", hasPwd = " + this.this$0.a2 + ", needVerifyPassword = " + this.this$0.b2;
        }
    }

    /* compiled from: RecycleAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_recycle_album_passwd", false, 6));
        }
    }

    public static void i5(BottomNavigationView bottomNavigationView) {
        boolean z;
        if (bottomNavigationView != null) {
            if (bottomNavigationView.getAlpha() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ViewPropertyAnimator animate = bottomNavigationView.animate();
                animate.alpha(0.0f);
                animate.setDuration(200);
                animate.setInterpolator(h2);
                animate.setListener(new uji(bottomNavigationView));
                animate.start();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        COUIDefaultTopTips cOUIDefaultTopTips;
        boolean z;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        super.H(sidePaneState);
        HeaderTipScrollBehavior headerTipScrollBehavior = this.g2;
        if (headerTipScrollBehavior != null) {
            headerTipScrollBehavior.o = new g(this);
        }
        HeaderTipScrollBehavior headerTipScrollBehavior2 = this.g2;
        if (headerTipScrollBehavior2 != null) {
            headerTipScrollBehavior2.p = new h(this);
        }
        sji sji = this.Z1;
        if (sji != null) {
            HeaderTipScrollBehavior headerTipScrollBehavior3 = this.g2;
            tki tki = sji.c;
            if (tki != null && (cOUIDefaultTopTips = tki.d) != null) {
                COUIDefaultTopTips cOUIDefaultTopTips2 = new COUIDefaultTopTips(cOUIDefaultTopTips.getContext());
                cOUIDefaultTopTips2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                tki.b(cOUIDefaultTopTips2);
                cOUIDefaultTopTips2.setAlpha(0.0f);
                if (headerTipScrollBehavior3 != null) {
                    vki vki = new vki(tki, cOUIDefaultTopTips2);
                    Intrinsics.checkNotNullParameter(cOUIDefaultTopTips2, "newTipView");
                    Intrinsics.checkNotNullParameter(cOUIDefaultTopTips, "currentTipView");
                    ViewGroup viewGroup = headerTipScrollBehavior3.d;
                    if (viewGroup != null) {
                        if (viewGroup.getVisibility() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Integer num = null;
                        if (!z) {
                            viewGroup = null;
                        }
                        if (viewGroup != null) {
                            Function0<Unit> function0 = headerTipScrollBehavior3.o;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            ViewGroup viewGroup2 = headerTipScrollBehavior3.d;
                            if (viewGroup2 != null) {
                                num = Integer.valueOf(viewGroup2.getHeight());
                            }
                            viewGroup.addView(cOUIDefaultTopTips2);
                            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = -1;
                                layoutParams.height = -2;
                                viewGroup.setLayoutParams(layoutParams);
                                headerTipScrollBehavior3.j = true;
                                OneShotPreDrawListener.add(cOUIDefaultTopTips2, new zu9(cOUIDefaultTopTips2, headerTipScrollBehavior3, num, cOUIDefaultTopTips, cOUIDefaultTopTips2, viewGroup, vki));
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean K4() {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001a, code lost:
        if (r0 == false) goto L_0x001c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean L2() {
        /*
            r4 = this;
            int r0 = r4.c1
            int r1 = r4.G
            r2 = 1
            r3 = 0
            if (r0 <= r1) goto L_0x000a
            r0 = r2
            goto L_0x000b
        L_0x000a:
            r0 = r3
        L_0x000b:
            if (r0 != 0) goto L_0x001c
            androidx.recyclerview.widget.RecyclerView r0 = r4.j0
            if (r0 == 0) goto L_0x0019
            int r0 = r0.computeVerticalScrollOffset()
            if (r0 != 0) goto L_0x0019
            r0 = r2
            goto L_0x001a
        L_0x0019:
            r0 = r3
        L_0x001a:
            if (r0 != 0) goto L_0x0043
        L_0x001c:
            int r0 = r4.N4()
            if (r0 > 0) goto L_0x0023
            goto L_0x003f
        L_0x0023:
            androidx.recyclerview.widget.RecyclerView r4 = r4.j0
            if (r4 == 0) goto L_0x003a
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r4.findViewHolderForAdapterPosition(r3)
            if (r4 == 0) goto L_0x003a
            android.view.View r4 = r4.itemView
            if (r4 == 0) goto L_0x003a
            r1 = 2
            int[] r1 = new int[r1]
            r4.getLocationOnScreen(r1)
            r4 = r1[r2]
            goto L_0x003b
        L_0x003a:
            r4 = -1
        L_0x003b:
            if (r4 >= r0) goto L_0x003f
            r4 = r2
            goto L_0x0040
        L_0x003f:
            r4 = r3
        L_0x0040:
            if (r4 == 0) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r2 = r3
        L_0x0044:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment.L2():boolean");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int M3() {
        return RangesKt.coerceAtLeast(O3().L(), 0);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.main_selection_recycle_album_delete_and_restore;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        float dimension = context.getResources().getDimension(R$dimen.base_album_fragment_item_view_horizontal_gap);
        aVar.f(S2());
        aVar.d = (int) 0.0f;
        aVar.e((int) dimension);
        aVar.g(bbm.e(Level.DAY, aVar.c()));
        l99 a2 = aVar.a();
        a2.b = 1;
        a2.f5942a = 1;
        a2.g.top = context.getResources().getDimension(R$dimen.base_normal_album_fragment_item_padding_top);
        return a2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final void V4(List list, int i2, int i3, int i4, int i5) {
        int i6;
        Intrinsics.checkNotNullParameter(list, "oliveImageDurations");
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            i6 = listViewModel.getTotalSize();
        } else {
            i6 = 0;
        }
        boolean z = true;
        if (i2 == R$id.action_delete_recycled) {
            if (i6 == 0) {
                return;
            }
            if (i3 != 0 || i4 != 0) {
                ListViewModel<Data, TViewData> listViewModel2 = this.k0;
                if (listViewModel2 == 0 || !listViewModel2.isSelectAll()) {
                    z = false;
                }
                if (z) {
                    this.V1 = 0;
                }
                BottomMenuHelper E4 = E4();
                Bundle bundle = this.T1;
                TrackCallerEntry O4 = O4();
                Lifecycle lifecycle = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                BottomMenuHelper.D(E4, "action_delete_recycled", i6, bundle, O4, false, null, null, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.vji
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                        invoke((List<fue>) list2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list2, int i7) {
                        ((RecycleAlbumFragment) this.receiver).i4(i7, list2);
                    }
                }), 224);
            }
        } else if (i2 == R$id.action_restore_recycled) {
            ListViewModel<Data, TViewData> listViewModel3 = this.k0;
            if (listViewModel3 == 0 || !listViewModel3.isSelectAll()) {
                z = false;
            }
            if (z) {
                this.V1 = 0;
            }
            BottomMenuHelper E42 = E4();
            Bundle bundle2 = this.T1;
            TrackCallerEntry O42 = O4();
            Integer valueOf = Integer.valueOf(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimaryTextOnPopup));
            Lifecycle lifecycle2 = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
            BottomMenuHelper.D(E42, "action_restore", i6, bundle2, O42, false, null, valueOf, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle2, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.wji
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                    invoke((List<fue>) list2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(List<fue> list2, int i7) {
                    ((RecycleAlbumFragment) this.receiver).i4(i7, list2);
                }
            }), 96);
        } else if (i2 != R$id.action_delete_all_recycled) {
        } else {
            if (i6 == 0 || this.V1 == 0) {
                kg8.G(3, "RecycleAlbumFragment", "onBottomNavBarItemClicked delete_all_recycle return curOperationState: " + this.V1);
                return;
            }
            this.V1 = 0;
            BottomMenuHelper E43 = E4();
            Bundle bundle3 = this.T1;
            TrackCallerEntry O43 = O4();
            Lifecycle lifecycle3 = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle3, "<get-lifecycle>(...)");
            BottomMenuHelper.D(E43, "action_delete_all", i6, bundle3, O43, false, null, null, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle3, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.xji
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                    invoke((List<fue>) list2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(List<fue> list2, int i7) {
                    ((RecycleAlbumFragment) this.receiver).i4(i7, list2);
                }
            }), 224);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        CoordinatorLayout.Behavior behavior;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ewk ewk = this.N0;
        if (ewk != null) {
            ewk.g = true;
        }
        HeaderTipScrollBehavior headerTipScrollBehavior = null;
        if (this.U1 == null) {
            J2(null);
            BottomNavigationView bottomNavigationView = new BottomNavigationView(getContext());
            bottomNavigationView.setVisibility(8);
            View view2 = getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view2).addView(bottomNavigationView);
            bottomNavigationView.inflateMenu(R$menu.main_selection_recycle_album_delete_all);
            bottomNavigationView.setOnNavigationItemSelectedListener(new fd3(this, 1));
            bottomNavigationView.addOnLayoutChangeListener(this.d2);
            E4().k(bottomNavigationView);
            this.U1 = bottomNavigationView;
        }
        AppBarLayout appBarLayout = this.r0;
        if (appBarLayout != null) {
            layoutParams = appBarLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof HeaderTipScrollBehavior) {
            headerTipScrollBehavior = (HeaderTipScrollBehavior) behavior;
        }
        this.g2 = headerTipScrollBehavior;
        if (headerTipScrollBehavior != null) {
            headerTipScrollBehavior.n = new d(this);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.Y0(windowInsetsCompat);
        BottomNavigationView bottomNavigationView = this.U1;
        if (bottomNavigationView != null) {
            zln.p(bottomNavigationView, 0, 0, 0, T2(), 7);
        }
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            zln.p(Q2, 0, 0, 0, T2(), 7);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_recycle_album;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final void Z4(int i2) {
        super.Z4(i2);
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.post(new bl3(1, recyclerView, this));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        if (!this.n0 && (viewGroup = this.L1) != null) {
            viewGroup.post(new tji(this, 0));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        return this.S1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<qlc, vbb> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(RecycleAlbumViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        super.f4();
        sji sji = this.Z1;
        if (sji != null) {
            sji.b(false);
        }
        k5();
        E4().k(Q2());
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        if (Intrinsics.areEqual(str, "2006002")) {
            return "recycle_page";
        }
        return "";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        super.g4();
        if (this.V1 != 1) {
            k5();
        }
        j5();
        this.V1 = -1;
        E4().k(this.U1);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new e(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void i4(int i2, List list) {
        super.i4(i2, list);
        if (i2 == 3) {
            this.V1 = -1;
        } else if (this.V1 == 0 && i2 != 4 && i2 != 3 && i2 != 1) {
            this.V1 = 1;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0062, code lost:
        if (r0 == false) goto L_0x00b8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j5() {
        /*
        // Method dump skipped, instructions count: 399
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment.j5():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void k3(int i2) {
        super.k3(i2);
        l5();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        super.k4();
        m5();
    }

    public final void k5() {
        BottomNavigationView bottomNavigationView;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null && (bottomNavigationView = this.U1) != null) {
            Q2.setAlpha(1.0f);
            bottomNavigationView.setAlpha(1.0f);
            wb2 wb2 = new wb2(bottomNavigationView, Q2);
            if (this.n0) {
                m5();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(wb2.g, wb2.h, wb2.j);
                animatorSet.addListener(new sb2(wb2));
                animatorSet.start();
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(wb2.f, wb2.i, wb2.k);
            animatorSet2.addListener(new tb2(wb2));
            animatorSet2.start();
        }
    }

    public final void l5() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        BottomNavigationView bottomNavigationView = this.U1;
        if (!(bottomNavigationView == null || (recyclerView2 = this.j0) == null)) {
            recyclerView2.setPadding(recyclerView2.getPaddingLeft(), recyclerView2.getPaddingTop(), recyclerView2.getPaddingRight(), T2() + bottomNavigationView.getHeight());
        }
        if (this.Q0 && Z3() && (recyclerView = this.j0) != null) {
            recyclerView.post(new bk3(this, 2));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void m4(int i2) {
        super.m4(i2);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new i(this, null), 2, null);
        int i3 = this.W1;
        if (i3 != i2) {
            if (i3 > 0 && i2 == 0) {
                i5(this.U1);
                i5(Q2());
                N1(COUIThemeUtils.getThemeAttrColor(getContext(), com.oplus.gallery.foundation.ui.R$attr.gColorBackgroundWithCard));
            } else if (i3 <= 0 && i2 > 0) {
                BottomNavigationView bottomNavigationView = this.U1;
                int i4 = 0;
                if (bottomNavigationView != null) {
                    bottomNavigationView.setAlpha(1.0f);
                    bottomNavigationView.setVisibility(0);
                }
                Context context = getContext();
                if (context != null) {
                    i4 = context.getColor(R$color.coui_color_bottom_bar);
                }
                N1(i4);
            }
            this.W1 = i2;
        }
    }

    public final void m5() {
        int i2;
        boolean z;
        boolean z2;
        MenuItem menuItem;
        MenuItem menuItem2;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null && Q2.getMenu() != null) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            boolean z3 = false;
            if (listViewModel != 0) {
                i2 = listViewModel.getSelectedItemCount();
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            Lazy lazy = this.e2;
            MenuItem menuItem3 = (MenuItem) lazy.getValue();
            if (menuItem3 == null || menuItem3.isEnabled() != z) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && (menuItem2 = (MenuItem) lazy.getValue()) != null) {
                menuItem2.setEnabled(z);
            }
            Lazy lazy2 = this.f2;
            MenuItem menuItem4 = (MenuItem) lazy2.getValue();
            if (menuItem4 != null && menuItem4.isEnabled() == z) {
                z3 = true;
            }
            if (!z3 && (menuItem = (MenuItem) lazy2.getValue()) != null) {
                menuItem.setEnabled(z);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putInt("from_page", 5);
        }
        super.onCreate(bundle);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Resources resources;
        Resources resources2;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            String str = null;
            if (!this.b2) {
                MenuItem findItem = menu.findItem(R$id.action_privacy_password);
                if (findItem != null) {
                    Context context = getContext();
                    if (!(context == null || (resources2 = context.getResources()) == null)) {
                        str = resources2.getString(R$string.on_boarding_big_button);
                    }
                    findItem.setTitle(str);
                }
            } else {
                MenuItem findItem2 = menu.findItem(R$id.action_privacy_password);
                if (findItem2 != null) {
                    Context context2 = getContext();
                    if (!(context2 == null || (resources = context2.getResources()) == null)) {
                        str = resources.getString(R$string.base_recycle_password_menu);
                    }
                    findItem2.setTitle(str);
                }
            }
            MenuItem findItem3 = menu.findItem(R$id.action_privacy_password);
            if (findItem3 != null) {
                findItem3.setVisible(((Boolean) this.c2.getValue()).booleanValue());
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        AlbumViewModel albumViewModel;
        super.onDestroy();
        BottomNavigationView bottomNavigationView = this.U1;
        if (bottomNavigationView != null) {
            bottomNavigationView.removeOnLayoutChangeListener(this.d2);
        }
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof AlbumViewModel) {
            albumViewModel = (AlbumViewModel) androidViewModel;
        } else {
            albumViewModel = null;
        }
        if (albumViewModel != null) {
            AlbumViewModel.C(this.I0, this.s1, this.d0);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        COUIToolbar cOUIToolbar;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        int itemId = menuItem.getItemId();
        int i2 = R$id.action_privacy_password;
        if (itemId != i2) {
            return super.onOptionsItemSelected(menuItem);
        }
        sji sji = this.Z1;
        if (sji == null || (cOUIToolbar = this.F) == null) {
            return true;
        }
        kg8.c("RecycleAlbumEncryptBinding", 3, nji.INSTANCE);
        cOUIToolbar.setRedDot(i2, -1);
        Job unused = BuildersKt__Builders_commonKt.launch$default(sji.b, tfj.b(Dispatchers.INSTANCE), null, new oji(sji, null), 2, null);
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        e01.h().d();
        Context context = getContext();
        if (context != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new yji(context, null), 2, null);
        }
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new f(this, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void b3() {
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void x3() {
    }
}
