package com.oplus.gallery.business_lib.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.AdapterView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.toolbar.COUIActionMenuView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.al1;
import com.oplus.aiunit.vision.am1;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.bm1;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cl1;
import com.oplus.aiunit.vision.cm1;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.d59;
import com.oplus.aiunit.vision.d9e;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.de0;
import com.oplus.aiunit.vision.dh0;
import com.oplus.aiunit.vision.dpe;
import com.oplus.aiunit.vision.dv5;
import com.oplus.aiunit.vision.dvm;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e65;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.el1;
import com.oplus.aiunit.vision.em1;
import com.oplus.aiunit.vision.ewk;
import com.oplus.aiunit.vision.f5m;
import com.oplus.aiunit.vision.fe0;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gh0;
import com.oplus.aiunit.vision.gl1;
import com.oplus.aiunit.vision.glg;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.ilk;
import com.oplus.aiunit.vision.im7;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.js4;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ku5;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.lu7;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mhc;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.nuj;
import com.oplus.aiunit.vision.om0;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qg0;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qu5;
import com.oplus.aiunit.vision.ria;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.rl1;
import com.oplus.aiunit.vision.sf0;
import com.oplus.aiunit.vision.sl1;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tl1;
import com.oplus.aiunit.vision.tlh;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.ul1;
import com.oplus.aiunit.vision.v9e;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vl1;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.wl1;
import com.oplus.aiunit.vision.wm0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.ws4;
import com.oplus.aiunit.vision.wv5;
import com.oplus.aiunit.vision.xl1;
import com.oplus.aiunit.vision.xuj;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yg0;
import com.oplus.aiunit.vision.yl1;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.yw4;
import com.oplus.aiunit.vision.zd0;
import com.oplus.aiunit.vision.zl1;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.PageLayoutDisabledAdjust;
import com.oplus.gallery.basebiz.sidepane.SidePaneDependencyAnimation;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller;
import com.oplus.gallery.business_lib.R$dimen;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.timeline.Level;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.util.FastScrollerMessageFormater;
import com.oplus.gallery.business_lib.util.draganddrop.DropAlbumManager;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListItemAnimator;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuCheckButton;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: BaseAlbumFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseListFragment;", "Lcom/oplus/aiunit/vision/qlc;", "Lcom/oplus/aiunit/vision/vbb;", "Lcom/oplus/aiunit/vision/ria;", "Lcom/oplus/aiunit/vision/v9e;", "", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,2964:1\n29#2:2965\n81#3:2966\n37#4,6:2967\n43#4,2:2974\n1#5:2973\n1#5:2976\n262#6,2:2977\n260#6:2979\n260#6:2980\n260#6:2981\n162#6,8:2982\n162#6,8:2990\n*S KotlinDebug\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment\n*L\n782#1:2965\n782#1:2966\n782#1:2967,6\n782#1:2974,2\n782#1:2973\n1136#1:2977,2\n1546#1:2979\n1774#1:2980\n1778#1:2981\n2422#1:2982,8\n2439#1:2990,8\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseAlbumFragment extends BaseListFragment<qlc, vbb> implements ria, v9e {
    public static final /* synthetic */ int R1 = 0;
    public COUIPopupListWindow E0;
    public OneTouchShareController E1;
    public View F1;
    public MenuItem G1;
    public MenuItem H1;
    public AlbumViewData I0;
    public MenuItem J1;
    public BottomMenuHelper K0;
    public ViewGroup L1;
    public AlbumViewData M0;
    public Boolean M1;
    public ewk N0;
    public boolean O0;
    public MenuItem O1;
    public boolean P0;
    public MenuCheckButton R0;
    public MenuButton S0;
    public boolean T0;
    public gh0 U0;
    public de0 V0;
    public boolean X0;
    public Boolean a1;
    public boolean b1;
    public int c1;
    public WeakReference<View> d1;
    public qu5 f1;
    public boolean g1;
    public boolean h1;
    public String j1;
    public boolean k1;
    public SidePaneWithAlbumAnimation p1;
    public ima q1;
    public boolean u1;
    public View w1;
    public PhotoClipBoundTransitionView x1;
    public f5m y1;
    public qlc z1;
    public final /* synthetic */ glg C0 = new glg();
    public final boolean D0 = true;
    public final String F0 = "album_fragment";
    public final int G0 = R$id.recycler_view;
    public final Lazy H0 = LazyKt.lazy(new s0(this));
    public Bundle J0 = BundleKt.bundleOf();
    public final Lazy L0 = LazyKt.lazy(new z0(this));
    public boolean Q0 = true;
    public final String W0 = String.valueOf(hashCode());
    public final ArrayList Y0 = new ArrayList();
    public int Z0 = -1;
    public boolean e1 = true;
    public boolean i1 = true;
    public final Lazy l1 = LazyKt.lazy(i.INSTANCE);
    public final boolean m1 = true;
    public final boolean n1 = true;
    public final BaseAlbumFragment$synergyItemTouchListener$1 o1 = new BaseAlbumFragment$synergyItemTouchListener$1(this);
    public final e0 r1 = new e0(this);
    public int s1 = -1;
    public final Lazy t1 = LazyKt.lazy(new t0(this));
    public final js4 v1 = new js4();
    public final g0 A1 = new g0(this);
    public final Lazy B1 = LazyKt.lazy(new a1(this));
    public final Lazy C1 = LazyKt.lazy(q.INSTANCE);
    public final ws4 D1 = new ws4(this, 2);
    public int I1 = 6;
    public final Lazy K1 = LazyKt.lazy(new j(this));
    public final Lazy N1 = LazyKt.lazy(b.INSTANCE);
    public final r P1 = new r(this);
    public final n Q1 = new n(this);

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13691a;

        /* compiled from: BaseAlbumFragment.kt */
        /* renamed from: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0690a implements uim.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ uim f13692a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ a c;
            public final /* synthetic */ BaseAlbumFragment d;

            public C0690a(uim uim, boolean z, a aVar, BaseAlbumFragment baseAlbumFragment) {
                this.f13692a = uim;
                this.b = z;
                this.c = aVar;
                this.d = baseAlbumFragment;
            }

            @Override // com.oplus.aiunit.vision.uim.a
            public final void M() {
                boolean z = this.b;
                this.f13692a.b = !z;
                this.c.a(z);
                int i = BaseAlbumFragment.R1;
                FragmentActivity activity = this.d.getActivity();
                if (activity != null) {
                    activity.invalidateOptionsMenu();
                }
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            this.f13691a = BaseAlbumFragment.this.n0;
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void L0() {
            int i = BaseAlbumFragment.R1;
            BaseAlbumFragment baseAlbumFragment = BaseAlbumFragment.this;
            TemplateFragment.w3(baseAlbumFragment, baseAlbumFragment.F);
            TemplateFragment.t3(baseAlbumFragment, baseAlbumFragment.R4());
        }

        public final void a(boolean z) {
            TemplateFragment.a aVar;
            ActionBar supportActionBar;
            int i;
            int i2 = 0;
            AppCompatActivity appCompatActivity = null;
            BaseAlbumFragment baseAlbumFragment = BaseAlbumFragment.this;
            if (z) {
                ListViewModel<Data, TViewData> listViewModel = baseAlbumFragment.k0;
                if (listViewModel != 0) {
                    i2 = listViewModel.getSelectedItemCount();
                }
                int i3 = BaseAlbumFragment.R1;
                TemplateFragment.a aVar2 = baseAlbumFragment.T;
                if (aVar2 != null) {
                    aVar2.setSubtitle("");
                }
                baseAlbumFragment.h5(i2);
                baseAlbumFragment.e5(null, i2);
                return;
            }
            int i4 = BaseAlbumFragment.R1;
            TemplateFragment.t3(baseAlbumFragment, baseAlbumFragment.R4());
            f1(false);
            FragmentActivity activity = baseAlbumFragment.getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            }
            if (!(appCompatActivity == null || (supportActionBar = appCompatActivity.getSupportActionBar()) == null)) {
                if (baseAlbumFragment.L2()) {
                    i = R$drawable.base_menu_ic_back_arrow_sliding_up;
                } else {
                    i = com.support.appcompat.R$drawable.coui_back_arrow;
                }
                supportActionBar.setHomeAsUpIndicator(i);
                if (baseAlbumFragment.R4()) {
                    i2 = R$string.base_description_home_as_up;
                }
                supportActionBar.setHomeActionContentDescription(i2);
            }
            String D4 = baseAlbumFragment.D4();
            COUIToolbar cOUIToolbar = baseAlbumFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(D4);
            }
            if (baseAlbumFragment.z3() && (aVar = baseAlbumFragment.T) != null) {
                aVar.setSubtitle(BaseAlbumFragment.z4(baseAlbumFragment));
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void f1(boolean z) {
            int i = BaseAlbumFragment.R1;
            COUIToolbar cOUIToolbar = BaseAlbumFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(false);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            BaseAlbumFragment baseAlbumFragment = BaseAlbumFragment.this;
            if (baseAlbumFragment.isResumed()) {
                if (this.f13691a == z) {
                    a(z);
                } else {
                    int i = BaseAlbumFragment.R1;
                    uim a3 = baseAlbumFragment.a3();
                    if (a3 != null) {
                        a3.a();
                        C0690a aVar = new C0690a(a3, z, this, baseAlbumFragment);
                        Intrinsics.checkNotNullParameter(aVar, "toolbarAnimationListener");
                        a3.f10829a = aVar;
                        a3.b();
                    }
                }
                this.f13691a = z;
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setSubtitle(CharSequence charSequence) {
            boolean z = this.f13691a;
            BaseAlbumFragment baseAlbumFragment = BaseAlbumFragment.this;
            if (z) {
                int i = BaseAlbumFragment.R1;
                COUIToolbar cOUIToolbar = baseAlbumFragment.F;
                if (cOUIToolbar != null) {
                    cOUIToolbar.setSubtitle("");
                    return;
                }
                return;
            }
            int i2 = BaseAlbumFragment.R1;
            COUIToolbar cOUIToolbar2 = baseAlbumFragment.F;
            if (cOUIToolbar2 != null) {
                cOUIToolbar2.setSubtitle(charSequence);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            int i = BaseAlbumFragment.R1;
            COUIToolbar cOUIToolbar = BaseAlbumFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(charSequence);
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDrop fragment isDetached";
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a1 extends Lambda implements Function0<PhotoPageTransitionManager> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a1(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PhotoPageTransitionManager invoke() {
            PhotoClipBoundTransitionView photoClipBoundTransitionView;
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            View view = baseAlbumFragment.w1;
            if (view == null || (photoClipBoundTransitionView = baseAlbumFragment.x1) == null || !dvm.a()) {
                return null;
            }
            BaseAlbumFragment baseAlbumFragment2 = this.this$0;
            g0 g0Var = baseAlbumFragment2.A1;
            Intrinsics.checkNotNullParameter(baseAlbumFragment2, "pageInstance");
            Intrinsics.checkNotNullParameter(photoClipBoundTransitionView, "preTransition");
            Intrinsics.checkNotNullParameter(view, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(g0Var, "transitionRegion");
            baseAlbumFragment2.C0.getClass();
            return glg.a(baseAlbumFragment2, photoClipBoundTransitionView, view, g0Var);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Map<Integer, AutoCloseable>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, AutoCloseable> invoke() {
            return new LinkedHashMap();
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ float $dragStartX;
        final /* synthetic */ float $dragStartY;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(float f, float f2) {
            super(0);
            this.$dragStartX = f;
            this.$dragStartY = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDrop.dragStartX= " + this.$dragStartX + ",dragStartY=" + this.$dragStartY;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b1 extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b1(int i, BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.$count = i;
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSelectionStateChange count:");
            sb.append(this.$count);
            sb.append("==");
            ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
            sb.append(listViewModel != 0 ? Integer.valueOf(listViewModel.getTotalSize()) : null);
            sb.append(", isSelectAll=");
            sb.append(this.this$0.a4());
            return sb.toString();
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchLongClick, Does not meet the drag sharing conditions!";
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            int i = BaseAlbumFragment.R1;
            baseAlbumFragment.getClass();
            this.this$0.B4();
            this.this$0.x3();
            int i2 = 0;
            if (!this.this$0.R3()) {
                uim a3 = this.this$0.a3();
                if (a3 != null) {
                    a3.b = false;
                }
                BaseAlbumFragment baseAlbumFragment2 = this.this$0;
                int i3 = R$string.base_title_select_image;
                int i4 = R$plurals.base_title_has_select;
                ListViewModel<Data, TViewData> listViewModel = baseAlbumFragment2.k0;
                baseAlbumFragment2.g5(i3, i4, listViewModel != 0 ? listViewModel.getSelectedItemCount() : 0);
            }
            TemplateFragment.a aVar = this.this$0.T;
            if (aVar != null) {
                aVar.h(true);
            }
            ListViewModel<Data, TViewData> listViewModel2 = this.this$0.k0;
            if (listViewModel2 != 0) {
                i2 = listViewModel2.getSelectedItemCount();
            }
            this.this$0.e5(null, i2);
            this.this$0.O3().X(true);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchLongClick, Exceeded the limit of number of shares!";
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            int i = BaseAlbumFragment.R1;
            baseAlbumFragment.getClass();
            this.this$0.e5(null, 0);
            this.this$0.b3();
            TemplateFragment.a aVar = this.this$0.T;
            if (aVar != null) {
                aVar.h(false);
            }
            this.this$0.O3().X(false);
            BaseAlbumFragment baseAlbumFragment2 = this.this$0;
            baseAlbumFragment2.T0 = false;
            OneTouchShareController oneTouchShareController = baseAlbumFragment2.E1;
            if (oneTouchShareController != null) {
                oneTouchShareController.b();
            }
            baseAlbumFragment2.E1 = null;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$dispatchLongClick$4", f = "BaseAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionEvent $downEvent;
        final /* synthetic */ int $position;
        int label;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* compiled from: BaseAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<List<? extends fue>, Unit> {
            final /* synthetic */ MotionEvent $downEvent;
            final /* synthetic */ ku5 $dragData;
            final /* synthetic */ BaseAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseAlbumFragment baseAlbumFragment, ku5 ku5, MotionEvent motionEvent) {
                super(1);
                this.this$0 = baseAlbumFragment;
                this.$dragData = ku5;
                this.$downEvent = motionEvent;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
                invoke((List<fue>) list);
                return Unit.INSTANCE;
            }

            public final void invoke(List<fue> list) {
                int i;
                Window window;
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(list, "it");
                Context context = this.this$0.getContext();
                if (context != null) {
                    BaseAlbumFragment baseAlbumFragment = this.this$0;
                    ku5 ku5 = this.$dragData;
                    MotionEvent motionEvent = this.$downEvent;
                    if (baseAlbumFragment.i2() || baseAlbumFragment.k().i.f14056a.booleanValue()) {
                        i = zu5.c(context);
                    } else {
                        i = baseAlbumFragment.K3().h;
                    }
                    dv5.f3434a = false;
                    boolean i2 = baseAlbumFragment.i2();
                    List<String> list2 = zu5.f13140a;
                    if ((!i2) && (activity = baseAlbumFragment.getActivity()) != null) {
                        Intrinsics.checkNotNull(activity);
                        qu5 qu5 = new qu5(activity, ku5, i, baseAlbumFragment.Q1);
                        baseAlbumFragment.f1 = qu5;
                        qu5.e = true;
                    }
                    FragmentActivity activity2 = baseAlbumFragment.getActivity();
                    if (activity2 != null && (window = activity2.getWindow()) != null) {
                        Intrinsics.checkNotNull(window);
                        dv5.a(window, baseAlbumFragment.i2(), ku5, i, motionEvent, baseAlbumFragment);
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseAlbumFragment baseAlbumFragment, int i, MotionEvent motionEvent, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = baseAlbumFragment;
            this.$position = i;
            this.$downEvent = motionEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, this.$position, this.$downEvent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AlbumViewModel albumViewModel;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ku5 ku5 = new ku5();
                BaseAlbumFragment baseAlbumFragment = this.this$0;
                int i = this.$position;
                AndroidViewModel androidViewModel = baseAlbumFragment.k0;
                if (androidViewModel instanceof AlbumViewModel) {
                    albumViewModel = (AlbumViewModel) androidViewModel;
                } else {
                    albumViewModel = null;
                }
                if (albumViewModel != null) {
                    List<fue> list = CollectionsKt.toList(albumViewModel.getSelectedItems());
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    ku5.f6473a = list;
                    ArrayList N = albumViewModel.N(i);
                    Intrinsics.checkNotNullParameter(N, "<set-?>");
                    ku5.b = N;
                }
                List<String> list2 = zu5.f13140a;
                FragmentActivity activity = this.this$0.getActivity();
                Lifecycle lifecycle = this.this$0.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                zu5.b(activity, lifecycle, ku5.f6473a, new a(this.this$0, ku5, this.$downEvent));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    @SourceDebugExtension({"SMAP\nBaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$onFooterViewCreated$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2964:1\n1#2:2965\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e0 extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* compiled from: BaseAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onFooterViewCreated: not support footer";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(BaseAlbumFragment baseAlbumFragment) {
            super(1);
            this.this$0 = baseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke(view);
            return Unit.INSTANCE;
        }

        public final void invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "footerView");
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            baseAlbumFragment.getClass();
            if (baseAlbumFragment instanceof RecycleAlbumFragment) {
                RecyclerView recyclerView = this.this$0.j0;
                SidePaneDependencyAnimation sidePaneDependencyAnimation = null;
                if (recyclerView != null) {
                    sidePaneDependencyAnimation = new SidePaneDependencyAnimation(view, recyclerView, null);
                }
                BaseAlbumFragment baseAlbumFragment2 = this.this$0;
                SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = baseAlbumFragment2.p1;
                if (sidePaneWithAlbumAnimation != null) {
                    sidePaneWithAlbumAnimation.g(baseAlbumFragment2.q1);
                }
                SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation2 = this.this$0.p1;
                if (!(sidePaneWithAlbumAnimation2 == null || sidePaneDependencyAnimation == null)) {
                    sidePaneWithAlbumAnimation2.e().add(sidePaneDependencyAnimation);
                }
                this.this$0.q1 = sidePaneDependencyAnimation;
                return;
            }
            kg8.H("AlbumFragment", 3, a.INSTANCE);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseAlbumFragment baseAlbumFragment) {
            super(1);
            this.this$0 = baseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            RecyclerView recyclerView;
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            Intrinsics.checkNotNull(bool);
            if (!bool.booleanValue()) {
                int i = BaseAlbumFragment.R1;
                RecyclerView recyclerView2 = baseAlbumFragment.j0;
                if (recyclerView2 != null) {
                    recyclerView2.scrollToPosition(0);
                }
            } else if (baseAlbumFragment.Q0 && (recyclerView = baseAlbumFragment.j0) != null) {
                recyclerView.scrollToPosition(baseAlbumFragment.O3().getItemCount() - 1);
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onTransitionEnd: ");
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            int i = BaseAlbumFragment.R1;
            sb.append(baseAlbumFragment.X1());
            return sb.toString();
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enableOneTouchShare] Failed : OneTouchShare is not supported!";
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g0 extends Lambda implements Function0<Rect> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Rect invoke() {
            FragmentActivity activity;
            Rect rect = new Rect();
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            f5m f5m = baseAlbumFragment.y1;
            if (!(f5m == null || (activity = baseAlbumFragment.getActivity()) == null)) {
                Intrinsics.checkNotNull(activity);
                qlc qlc = baseAlbumFragment.z1;
                if (qlc != null) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(f5m, "thumbnail");
                    Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                    baseAlbumFragment.C0.getClass();
                    rect.set(glg.c(activity, f5m, qlc));
                }
            }
            return rect;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[enableOneTouchShare] : selectedItems = ");
            ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
            sb.append(listViewModel != 0 ? listViewModel.getSelectedItems() : null);
            sb.append(' ');
            return sb.toString();
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ vbb $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(vbb vbb, int i) {
            super(0);
            this.$viewData = vbb;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onItemClick: viewData: " + this.$viewData + ", position:" + this.$position;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<FastScrollerMessageFormater> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final FastScrollerMessageFormater invoke() {
            return new FastScrollerMessageFormater();
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i0 extends Lambda implements Function0<String> {
        public static final i0 INSTANCE = new i0();

        public i0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onOptionsItemSelected: ID: action_create_memories";
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<a> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* compiled from: BaseAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends sf0 {
            public final /* synthetic */ BaseAlbumFragment k;

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public a(com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r1, androidx.fragment.app.FragmentActivity r2, com.coui.appcompat.toolbar.COUIActionMenuView r3, int r4, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.vbb> r5) {
                /*
                    r0 = this;
                    r0.k = r1
                    boolean r1 = r5 instanceof com.oplus.aiunit.vision.cia
                    if (r1 == 0) goto L_0x0009
                    com.oplus.aiunit.vision.cia r5 = (com.oplus.aiunit.vision.cia) r5
                    goto L_0x000a
                L_0x0009:
                    r5 = 0
                L_0x000a:
                    r0.<init>(r2, r3, r4, r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.j.a.<init>(com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, androidx.fragment.app.FragmentActivity, com.coui.appcompat.toolbar.COUIActionMenuView, int, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel):void");
            }

            @Override // com.oplus.aiunit.vision.sf0
            public final void b(int i) {
                int i2;
                BaseAlbumFragment baseAlbumFragment = this.k;
                baseAlbumFragment.I1 = i;
                baseAlbumFragment.X4();
                MenuItem menuItem = baseAlbumFragment.J1;
                if (menuItem != null) {
                    menuItem.setIcon(wv5.d(baseAlbumFragment.G4(baseAlbumFragment.S4()), baseAlbumFragment.getContext()));
                }
                RecyclerView recyclerView = baseAlbumFragment.j0;
                if (recyclerView != null) {
                    i2 = recyclerView.computeVerticalScrollOffset();
                } else {
                    i2 = 0;
                }
                TemplateFragment.I2(baseAlbumFragment, i2, true, false, 8);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
            if (r1.equals("/Local/RecycleAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x003b, code lost:
            if (r1.equals("/Local/PortraitBlurAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0045, code lost:
            if (r1.equals("/Local/EnhanceTextAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x004f, code lost:
            if (r1.equals("/Local/VideoAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0059, code lost:
            if (r1.equals("/Local/DolbyAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0063, code lost:
            if (r1.equals("/Local/FavoritesAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0067, code lost:
            r0 = ((java.lang.Number) com.oplus.aiunit.vision.lz7.d.getValue()).intValue();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x007b, code lost:
            if (r1.equals("/Local/LogVideoAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0085, code lost:
            if (r1.equals("/Local/CShotAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x008f, code lost:
            if (r1.equals("/Local/SlowMotionAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0099, code lost:
            if (r1.equals("/Local/GifAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00a3, code lost:
            if (r1.equals("/Local/PanoramaAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ad, code lost:
            if (r1.equals("/Local/WidgetDisplayListAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b7, code lost:
            if (r1.equals("/Local/RawAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x00f1, code lost:
            if (r1.equals("/Local/OliveAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f4, code lost:
            r0 = ((java.lang.Number) com.oplus.aiunit.vision.lz7.g.getValue()).intValue();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x0107, code lost:
            if (r1.equals("/Local/FastVideoAlbum") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0110, code lost:
            if (r1.equals("/Local/album/ext/doubleExposure") == false) goto L_0x0136;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0113, code lost:
            r0 = ((java.lang.Number) com.oplus.aiunit.vision.lz7.h.getValue()).intValue();
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.j.a invoke() {
            /*
            // Method dump skipped, instructions count: 412
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.j.invoke():com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$j$a");
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
            if (listViewModel != 0) {
                return listViewModel.getUniqueInstanceId();
            }
            return null;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            return Boolean.valueOf(baseAlbumFragment.Z3() ? baseAlbumFragment.O3().w : false);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l0 extends Lambda implements Function1<Boolean, Unit> {
        public static final l0 INSTANCE = new l0();

        public l0() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            int i;
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                i = R$string.base_album_modify_cover_succeed;
            } else {
                i = R$string.base_album_modify_cover_failed;
            }
            kim.g(i);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.A4());
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m0 extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(BaseAlbumFragment baseAlbumFragment) {
            super(1);
            this.this$0 = baseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            boolean z;
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            if (baseAlbumFragment.u1) {
                Intrinsics.checkNotNull(num);
                if (num.intValue() != 0 || !baseAlbumFragment.isResumed() || !baseAlbumFragment.N3()) {
                    z = false;
                } else {
                    baseAlbumFragment.N2();
                    z = true;
                }
                if (!z) {
                    this.this$0.o4(num.intValue());
                }
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function2<Context, List<? extends Integer>, ArrayList<Rect>> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(BaseAlbumFragment baseAlbumFragment) {
            super(2);
            this.this$0 = baseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ ArrayList<Rect> invoke(Context context, List<? extends Integer> list) {
            return invoke(context, (List<Integer>) list);
        }

        public final ArrayList<Rect> invoke(Context context, List<Integer> list) {
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(list, "indexList");
            ArrayList<Rect> arrayList = new ArrayList<>();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(this.this$0.n1(list.get(i).intValue(), false));
            }
            return arrayList;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class n0 extends Lambda implements Function1<Pair<? extends Boolean, ? extends Integer>, Unit> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n0(BaseAlbumFragment baseAlbumFragment) {
            super(1);
            this.this$0 = baseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends Integer> pair) {
            invoke((Pair<Boolean, Integer>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<Boolean, Integer> pair) {
            RecyclerViewFastScroller recyclerViewFastScroller = this.this$0.q0;
            FastScrollerButtonView fastScrollerButtonView = null;
            BaseFastScrollerView scrollThumbView = recyclerViewFastScroller != null ? recyclerViewFastScroller.getScrollThumbView() : null;
            if (scrollThumbView instanceof FastScrollerButtonView) {
                fastScrollerButtonView = (FastScrollerButtonView) scrollThumbView;
            }
            if (fastScrollerButtonView != null) {
                BaseAlbumFragment baseAlbumFragment = this.this$0;
                int i = BaseAlbumFragment.R1;
                fastScrollerButtonView.setScrollerWithMessageEnable(baseAlbumFragment.Q4());
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class o extends BaseListFragment<qlc, vbb>.a {
        public final /* synthetic */ BaseAlbumFragment d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(BaseAlbumFragment baseAlbumFragment) {
            super(true);
            this.d = baseAlbumFragment;
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment.a
        public final boolean c() {
            boolean z;
            boolean z2;
            BaseAlbumFragment baseAlbumFragment = this.d;
            COUIPopupListWindow cOUIPopupListWindow = baseAlbumFragment.F4().d;
            if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (baseAlbumFragment.c1 > baseAlbumFragment.G) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class o0 extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(BaseAlbumFragment baseAlbumFragment, SidePaneState sidePaneState) {
            super(0);
            this.this$0 = baseAlbumFragment;
            this.$newState = sidePaneState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: isResumed:");
            sb.append(this.this$0.isResumed());
            sb.append(" newState=");
            sb.append(this.$newState);
            sb.append(' ');
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            int i = BaseAlbumFragment.R1;
            sb.append(baseAlbumFragment.X1());
            return sb.toString();
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function1<Integer, Integer> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(BaseAlbumFragment baseAlbumFragment) {
            super(1);
            this.this$0 = baseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            if (baseAlbumFragment.M1 == null) {
                BaseViewModel baseViewModel = baseAlbumFragment.k0;
                baseAlbumFragment.M1 = baseViewModel != null ? Boolean.valueOf(baseViewModel.isPositiveOrderFromSetting()) : null;
            }
            return Integer.valueOf(Intrinsics.areEqual(this.this$0.M1, Boolean.TRUE) ? this.this$0.O3().L() - i : i + 1);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class p0 extends Lambda implements Function0<String> {
        public static final p0 INSTANCE = new p0();

        public p0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSystemBarChanged] isInMultiWindowMode.";
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<Handler> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class q0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $totalCount;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q0(BaseAlbumFragment baseAlbumFragment, int i) {
            super(0);
            this.this$0 = baseAlbumFragment;
            this.$totalCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onTotalCountChanged: totalCount:" + this.this$0.s1 + "->" + this.$totalCount;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    @SourceDebugExtension({"SMAP\nBaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$onAnimationListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2964:1\n1#2:2965\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class r implements d9e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseAlbumFragment f13694a;

        public r(BaseAlbumFragment baseAlbumFragment) {
            this.f13694a = baseAlbumFragment;
        }

        @Override // com.oplus.aiunit.vision.d9e
        public final void a() {
            int i;
            RecyclerView.LayoutManager layoutManager;
            BaseAlbumFragment baseAlbumFragment = this.f13694a;
            Boolean bool = baseAlbumFragment.a1;
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                RecyclerView recyclerView = baseAlbumFragment.j0;
                if (recyclerView != null) {
                    recyclerView.setClipToPadding(booleanValue);
                }
            }
            baseAlbumFragment.a1 = null;
            RecyclerView recyclerView2 = baseAlbumFragment.j0;
            int i2 = 0;
            if (recyclerView2 == null || (layoutManager = recyclerView2.getLayoutManager()) == null) {
                i = 0;
            } else {
                i = qmi.a(layoutManager);
            }
            if (i < 0) {
                ListViewModel<Data, TViewData> listViewModel = baseAlbumFragment.k0;
                if (listViewModel != 0) {
                    i2 = listViewModel.getTotalSize();
                }
                if (i2 > 0) {
                    MultiTypeListAdapter.S(baseAlbumFragment.O3(), null, true, 1);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.d9e
        public final void onAnimationStart() {
            RecyclerView recyclerView;
            BaseAlbumFragment baseAlbumFragment = this.f13694a;
            if (baseAlbumFragment.O3().L() == 0 && (recyclerView = baseAlbumFragment.j0) != null && !recyclerView.getClipToPadding() && baseAlbumFragment.a1 == null) {
                baseAlbumFragment.a1 = Boolean.valueOf(recyclerView.getClipToPadding());
                recyclerView.setClipToPadding(true);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class r0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $totalCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r0(int i) {
            super(0);
            this.$totalCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onTotalCountChanged. scroll to bottom, totalCount=" + this.$totalCount;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(BaseAlbumFragment baseAlbumFragment) {
            super(1);
            this.this$0 = baseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            int i2;
            if (this.this$0.isResumed()) {
                BaseAlbumFragment baseAlbumFragment = this.this$0;
                if (!baseAlbumFragment.n0) {
                    int i3 = BaseAlbumFragment.R1;
                    boolean R4 = baseAlbumFragment.R4();
                    TemplateFragment.t3(this.this$0, R4);
                    BaseAlbumFragment baseAlbumFragment2 = this.this$0;
                    COUIToolbar cOUIToolbar = baseAlbumFragment2.F;
                    if (cOUIToolbar != null) {
                        if (R4) {
                            i2 = R$dimen.appbar_show_back_arrow_title_margin_start;
                        } else {
                            i2 = R$dimen.appbar_title_margin_start;
                        }
                        cOUIToolbar.setTitleMarginStart(baseAlbumFragment2.getResources().getDimensionPixelSize(i2));
                    }
                }
            }
            BaseAlbumFragment baseAlbumFragment3 = this.this$0;
            if (baseAlbumFragment3.K0 != null) {
                baseAlbumFragment3.E4().k0();
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class s0 extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s0(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_album_recyclerview_padding_bottom));
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* compiled from: BaseAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<Bundle, Unit> {
            final /* synthetic */ MenuItem $menuItem;
            final /* synthetic */ BaseAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MenuItem menuItem, BaseAlbumFragment baseAlbumFragment) {
                super(1);
                this.$menuItem = menuItem;
                this.this$0 = baseAlbumFragment;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                invoke(bundle);
                return Unit.INSTANCE;
            }

            public final void invoke(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                int i = bundle.getInt("key_image_count", 0);
                int i2 = bundle.getInt("key_video_count", 0);
                int i3 = bundle.getInt("key_olive_image_count", 0);
                List integerArrayList = bundle.getIntegerArrayList("key_olive_image_duration");
                if (integerArrayList == null) {
                    integerArrayList = CollectionsKt.emptyList();
                }
                this.this$0.V4(integerArrayList, this.$menuItem.getItemId(), i, i2, i3);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(BaseAlbumFragment baseAlbumFragment, MenuItem menuItem) {
            super(1);
            this.this$0 = baseAlbumFragment;
            this.$menuItem = menuItem;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            Intrinsics.checkNotNullParameter(set, "it");
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            a aVar = new a(this.$menuItem, baseAlbumFragment);
            baseAlbumFragment.getClass();
            Intrinsics.checkNotNullParameter(aVar, "getSpecifiedCount");
            nrj nrj = baseAlbumFragment.k0;
            if (nrj != null) {
                nrj.a.a(nrj, aVar);
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class t0 extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t0(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.common_toolbar_category_top_padding));
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $height;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(BaseAlbumFragment baseAlbumFragment, int i) {
            super(0);
            this.this$0 = baseAlbumFragment;
            this.$height = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            int i = this.$height;
            int i2 = BaseAlbumFragment.R1;
            baseAlbumFragment.f5(i);
            BaseAlbumFragment baseAlbumFragment2 = this.this$0;
            int i3 = this.$height;
            RecyclerViewFastScroller recyclerViewFastScroller = baseAlbumFragment2.q0;
            if (recyclerViewFastScroller != null) {
                recyclerViewFastScroller.setTrackMarginBottom(i3);
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$onCreateOptionsMenu$3", f = "BaseAlbumFragment.kt", i = {}, l = {1692}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class v extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* compiled from: BaseAlbumFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$onCreateOptionsMenu$3$1", f = "BaseAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isAlbumHide;
            int label;
            final /* synthetic */ BaseAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseAlbumFragment baseAlbumFragment, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = baseAlbumFragment;
                this.$isAlbumHide = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$isAlbumHide, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    MenuItem menuItem = this.this$0.O1;
                    if (menuItem != null) {
                        menuItem.setChecked(this.$isAlbumHide);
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
        public v(BaseAlbumFragment baseAlbumFragment, Continuation<? super v> continuation) {
            super(2, continuation);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new v(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseAlbumFragment baseAlbumFragment = this.this$0;
                int i2 = BaseAlbumFragment.R1;
                AlbumViewData albumViewData = baseAlbumFragment.I0;
                if (albumViewData != null) {
                    z = yg0.a(albumViewData.getAlbumId());
                } else {
                    z = false;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                a aVar = new a(this.this$0, z, null);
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
            return ((v) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class v0 implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13696a;

        public v0(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13696a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13696a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13696a;
        }

        public final int hashCode() {
            return this.f13696a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13696a.invoke(obj);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            int i = BaseAlbumFragment.R1;
            Iterator it = ((Map) baseAlbumFragment.N1.getValue()).entrySet().iterator();
            while (it.hasNext()) {
                yfa.b((AutoCloseable) ((Map.Entry) it.next()).getValue());
                it.remove();
            }
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class w0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $mediaPathStr;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w0(String str) {
            super(0);
            this.$mediaPathStr = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setViewDataInOnCreate, mediaPath=" + this.$mediaPathStr;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<String> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDragLocation fragment isDetached";
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class x0 extends Lambda implements Function0<String> {
        final /* synthetic */ vbb $viewData;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x0(vbb vbb, BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.$viewData = vbb;
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startPhotoPage: viewData: " + this.$viewData + ", albumViewData: " + this.this$0.I0;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<String> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDragStart fragment isDetached";
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class y0 extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ Integer $requestCode;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y0(Bundle bundle, Integer num, BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.$bundle = bundle;
            this.$requestCode = num;
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startPicture: bundle: " + this.$bundle + ", resultCode: " + this.$requestCode + "， positionControllerKey: " + this.this$0.W0;
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$onDragStart$3$1", f = "BaseAlbumFragment.kt", i = {}, l = {2693}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$onDragStart$3$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2964:1\n1549#2:2965\n1620#2,3:2966\n*S KotlinDebug\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$onDragStart$3$1\n*L\n2690#1:2965\n2690#1:2966,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class z extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $dragStartX;
        final /* synthetic */ float $dragStartY;
        final /* synthetic */ qu5 $this_apply;
        int label;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* compiled from: BaseAlbumFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$onDragStart$3$1$1$1", f = "BaseAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ float $dragStartX;
            final /* synthetic */ float $dragStartY;
            final /* synthetic */ List<Pair<Integer, Pair<String, Bitmap>>> $selectAllBitmapList;
            final /* synthetic */ qu5 $this_apply;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(qu5 qu5, List<Pair<Integer, Pair<String, Bitmap>>> list, float f, float f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$this_apply = qu5;
                this.$selectAllBitmapList = list;
                this.$dragStartX = f;
                this.$dragStartY = f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$this_apply, this.$selectAllBitmapList, this.$dragStartX, this.$dragStartY, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    qu5 qu5 = this.$this_apply;
                    List<Pair<Integer, Pair<String, Bitmap>>> list = this.$selectAllBitmapList;
                    qu5.getClass();
                    Intrinsics.checkNotNullParameter(list, "dragAllSourceList");
                    qu5.k = list;
                    this.$this_apply.e(this.$dragStartX, this.$dragStartY);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(BaseAlbumFragment baseAlbumFragment, qu5 qu5, float f, float f2, Continuation<? super z> continuation) {
            super(2, continuation);
            this.this$0 = baseAlbumFragment;
            this.$this_apply = qu5;
            this.$dragStartX = f;
            this.$dragStartY = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new z(this.this$0, this.$this_apply, this.$dragStartX, this.$dragStartY, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmap;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidViewModel androidViewModel = this.this$0.k0;
                if (androidViewModel != null) {
                    qu5 qu5 = this.$this_apply;
                    float f = this.$dragStartX;
                    float f2 = this.$dragStartY;
                    AlbumViewModel albumViewModel = (AlbumViewModel) androidViewModel;
                    List<Pair<String, Bitmap>> list = qu5.b.b;
                    ArrayList a2 = k90.a(list, "selectPathAndBitmapList");
                    ArrayList arrayList = new ArrayList();
                    a2.addAll(list);
                    List<Pair<String, Bitmap>> list2 = list;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((String) ((Pair) it.next()).getFirst());
                    }
                    arrayList.addAll(arrayList2);
                    for (fue fue : albumViewModel.getSelectedItems()) {
                        vbb[] vbbArr = albumViewModel.getReloadInfo().b;
                        int length = vbbArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            vbb vbb = vbbArr[i2];
                            if (vbb != null && TextUtils.equals(vbb.getId(), fue.toString()) && !arrayList.contains(vbb.getId())) {
                                com.oplus.gallery.basebiz.task.a aVar = vbb.d;
                                if (!(aVar == null || (bitmap = aVar.f) == null)) {
                                    a2.add(new Pair(vbb.getId(), bitmap));
                                    arrayList.add(vbb.getId());
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(a2, 10));
                    Iterator it2 = a2.iterator();
                    while (it2.hasNext()) {
                        Pair pair = (Pair) it2.next();
                        arrayList3.add(new Pair(Boxing.boxInt(albumViewModel.I((String) pair.getFirst())), pair));
                    }
                    MainCoroutineDispatcher i3 = tfj.i(Dispatchers.INSTANCE);
                    a aVar2 = new a(qu5, arrayList3, f, f2, null);
                    this.label = 1;
                    if (BuildersKt.withContext(i3, aVar2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((z) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class z0 extends Lambda implements Function0<TrackCallerEntry> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z0(BaseAlbumFragment baseAlbumFragment) {
            super(0);
            this.this$0 = baseAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TrackCallerEntry invoke() {
            String e2 = this.this$0.e2();
            ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
            String trackPath = listViewModel != 0 ? listViewModel.getTrackPath() : null;
            String d2 = this.this$0.d2();
            AlbumViewData albumViewData = this.this$0.I0;
            return new TrackCallerEntry(e2, trackPath, d2, albumViewData != null ? albumViewData.getTitle() : null, this.this$0.g2("2006002"));
        }
    }

    public static final String z4(BaseAlbumFragment baseAlbumFragment) {
        int i2;
        Resources resources;
        Bundle specifiedCount;
        Bundle specifiedCount2;
        AlbumViewData albumViewData = baseAlbumFragment.M0;
        int i3 = 0;
        if (albumViewData == null || (specifiedCount2 = albumViewData.getSpecifiedCount()) == null) {
            i2 = 0;
        } else {
            i2 = specifiedCount2.getInt("key_image_count");
        }
        AlbumViewData albumViewData2 = baseAlbumFragment.M0;
        if (!(albumViewData2 == null || (specifiedCount = albumViewData2.getSpecifiedCount()) == null)) {
            i3 = specifiedCount.getInt("key_video_count");
        }
        if (i3 <= 0 && i2 <= 0) {
            return "";
        }
        Context context = baseAlbumFragment.getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return null;
        }
        int i4 = i2 + i3;
        return resources.getQuantityString(R$plurals.common_item_count, i4, Integer.valueOf(i4));
    }

    @Override // com.oplus.aiunit.vision.ria
    public final int A(fue fue) {
        return -1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        boolean z2;
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        int i2;
        RecyclerView.LayoutManager layoutManager2;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        kg8.c("AlbumFragment", 3, new o0(this, sidePaneState));
        if (isResumed() && sidePaneState.isFlat()) {
            fma Z2 = Z2();
            Context context = getContext();
            int i3 = 1;
            if (L2() || this.b1) {
                z2 = true;
            } else {
                z2 = false;
            }
            hma.d(Z2, context, z2);
            RecyclerView recyclerView = this.j0;
            GridLayoutManager gridLayoutManager2 = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            } else {
                gridLayoutManager = null;
            }
            if (gridLayoutManager != null) {
                i2 = gridLayoutManager.getSpanCount();
            } else {
                i2 = 1;
            }
            Context context2 = getContext();
            if (context2 != null) {
                p4(context2);
            }
            SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.p1;
            if (sidePaneWithAlbumAnimation != null) {
                RecyclerView recyclerView2 = this.j0;
                if (recyclerView2 != null) {
                    layoutManager2 = recyclerView2.getLayoutManager();
                } else {
                    layoutManager2 = null;
                }
                if (layoutManager2 instanceof GridLayoutManager) {
                    gridLayoutManager2 = (GridLayoutManager) layoutManager2;
                }
                if (gridLayoutManager2 != null) {
                    i3 = gridLayoutManager2.getSpanCount();
                }
                sidePaneWithAlbumAnimation.c(new ilk(i2, i3, H4(), K3().h, hma.f(Z2()), getResources().getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.base_album_fragment_item_view_horizontal_gap), sidePaneState));
            }
        }
    }

    public boolean A4() {
        if (!Z3() || O3().v) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ria
    public final void B1(int i2) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new cm1(this, i2, null), 2, null);
    }

    public final void B4() {
        OneTouchShareController oneTouchShareController;
        if (!J4() || !bq4.e("feature_is_support_one_touch_share", false, 6)) {
            kg8.H("AlbumFragment", 3, g.INSTANCE);
            return;
        }
        if (this.E1 == null) {
            OneTouchShareController oneTouchShareController2 = new OneTouchShareController(getActivity(), this, c2(), (OShareServiceManager) null, 24);
            this.E1 = oneTouchShareController2;
            oneTouchShareController2.d();
        }
        kg8.c("AlbumFragment", 3, new h(this));
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0 && (oneTouchShareController = this.E1) != null) {
            oneTouchShareController.j(listViewModel.getSelectedItems());
        }
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void C0(boolean z2) {
        boolean z3;
        boolean z4;
        Window window;
        qu5 qu5;
        if (!isDetached()) {
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isDestroyed()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                FragmentActivity activity2 = getActivity();
                if (activity2 == null || activity2.isFinishing()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    kg8.c("AlbumFragment", 3, new sl1(z2));
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null) {
                        window = activity3.getWindow();
                    } else {
                        window = null;
                    }
                    if (window != null) {
                        window.getDecorView().getRootView().setOnDragListener(null);
                    }
                    if (!this.g1 && !z2) {
                        kim.g(R$string.drag_currentpage_not_support);
                    }
                    dv5.f3434a = true;
                    boolean i2 = i2();
                    List<String> list = zu5.f13140a;
                    if ((!i2) && (qu5 = this.f1) != null) {
                        qu5.e = false;
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new tl1(new WeakReference(this.k0), z2, null), 3, null);
                    return;
                }
            }
        }
        kg8.H("AlbumFragment", 3, rl1.INSTANCE);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean C3(int i2, MotionEvent motionEvent) {
        String str;
        int i3;
        if (!this.n0) {
            return false;
        }
        if (this.o1.f13695a.b()) {
            return true;
        }
        AlbumViewData albumViewData = this.I0;
        if (albumViewData != null) {
            str = albumViewData.getId();
        } else {
            str = null;
        }
        if (!(!CollectionsKt.contains(zu5.f13140a, str)) || !X3(i2)) {
            kg8.c("AlbumFragment", 3, c.INSTANCE);
            return false;
        }
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            i3 = listViewModel.getSelectedItemCount();
        } else {
            i3 = 0;
        }
        if (!zu5.a(i3, getActivity())) {
            kg8.c("AlbumFragment", 3, d.INSTANCE);
            return true;
        }
        Context context = getContext();
        if (context != null) {
            VibratorUtils.d(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new e(this, i2, motionEvent, null), 2, null);
        return true;
    }

    public Pair<Integer, fue> C4() {
        Set<fue> set;
        AlbumViewModel albumViewModel;
        boolean z2;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        fue fue = null;
        if (listViewModel != 0) {
            set = listViewModel.getSelectedItems();
        } else {
            set = null;
        }
        int i2 = -1;
        if (set != null) {
            AndroidViewModel androidViewModel = this.k0;
            if (androidViewModel instanceof AlbumViewModel) {
                albumViewModel = (AlbumViewModel) androidViewModel;
            } else {
                albumViewModel = null;
            }
            if (albumViewModel != null) {
                boolean isPositiveOrderFromSetting = albumViewModel.isPositiveOrderFromSetting();
                int i3 = -1;
                for (fue fue2 : set) {
                    String fue3 = fue2.toString();
                    Intrinsics.checkNotNullExpressionValue(fue3, "toString(...)");
                    int I = albumViewModel.I(fue3);
                    boolean z3 = true;
                    if (!isPositiveOrderFromSetting || I <= i3) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (isPositiveOrderFromSetting || I >= i3) {
                        z3 = false;
                    }
                    if (i3 == -1 || z2 || z3) {
                        fue = fue2;
                        i3 = I;
                    }
                }
                i2 = i3;
            }
        }
        return new Pair<>(Integer.valueOf(i2), fue);
    }

    public String D4() {
        if (!TextUtils.isEmpty(this.j1)) {
            return this.j1;
        }
        AlbumViewData albumViewData = this.I0;
        if (albumViewData != null) {
            return albumViewData.getTitle();
        }
        return null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public TemplateFragment.b E3() {
        return new a();
    }

    public final BottomMenuHelper E4() {
        BottomMenuHelper bottomMenuHelper = this.K0;
        if (bottomMenuHelper != null) {
            return bottomMenuHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomMenuHelper");
        return null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public List<dbb<vbb>> F3() {
        int i2;
        SelectInputData selectInputData;
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            ina ina = this.k0;
            Function1<Integer, Integer> L4 = L4();
            cl1 cl1 = new cl1(this);
            js4 js4 = this.v1;
            k kVar = new k(this);
            l lVar = new l(this);
            m mVar = new m(this);
            Bundle arguments = getArguments();
            if (arguments == null || (selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key", SelectInputData.class)) == null) {
                i2 = 0;
            } else {
                i2 = selectInputData.getPlaceHolderResId();
            }
            arrayList.add(new dbb(vbb.class, new wm0(context, ina, L4, cl1, js4, kVar, lVar, mVar, i2)));
        }
        return arrayList;
    }

    public final sf0 F4() {
        return (sf0) this.K1.getValue();
    }

    @Override // com.oplus.aiunit.vision.ria
    public final void G(int i2, boolean z2) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new cm1(this, -1, null), 2, null);
    }

    public final int G4(boolean z2) {
        int i2 = this.I1;
        if (i2 == 0) {
            return R$drawable.main_ic_filter_picture_highlight;
        }
        if (i2 == 1) {
            return R$drawable.main_ic_filter_video_highlight;
        }
        if (i2 == 2) {
            return R$drawable.main_ic_filter_olive_highlight;
        }
        if (i2 == 3) {
            return R$drawable.main_ic_filter_screenshots_highlight;
        }
        if (i2 == 4) {
            return R$drawable.main_ic_filter_favourite_highlight;
        }
        if (i2 == 5) {
            return R$drawable.main_ic_filter_edited_highlight;
        }
        if (z2) {
            return R$drawable.main_ic_filter_highlight;
        }
        return R$drawable.main_ic_filter_unselect_dark;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public void H(SidePaneState sidePaneState) {
        Context context;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.p1;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.b(sidePaneState);
        }
        if (!isResumed() && sidePaneState.isFlat() && (context = getContext()) != null) {
            p4(context);
        }
    }

    public int H4() {
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        RecyclerView recyclerView = this.j0;
        GridLayoutManager gridLayoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        }
        if (gridLayoutManager == null || (childAt = gridLayoutManager.getChildAt(0)) == null) {
            return 0;
        }
        return childAt.getWidth();
    }

    public ArrayList<cxc> I4() {
        boolean z2;
        ArrayList<cxc> arrayList = new ArrayList<>();
        if (3 == this.Z0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList.add(new cxc(R$string.base_export_video, true, 2));
        boolean z3 = !z2;
        arrayList.add(new cxc(R$string.base_move_to_gallery, false, z3));
        arrayList.add(new cxc(R$string.base_copy_to, false, z3));
        if (this.e1) {
            arrayList.add(new cxc(R$string.gif_synthesis_item_gif_composition, false, 6));
        }
        arrayList.add(new cxc(R$string.base_convert_photo_to_pdf_photopage, false, 6));
        if (bq4.e("feature_is_support_safe_box_album", false, 6)) {
            arrayList.add(new cxc(R$string.base_safe_encryption_nemu, false, z3));
        }
        return arrayList;
    }

    public boolean J4() {
        return false;
    }

    public boolean K4() {
        return this.n1;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public boolean L2() {
        boolean z2;
        int i2;
        if (!this.O) {
            return false;
        }
        if (this.c1 > this.G) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                i2 = recyclerView.computeVerticalScrollOffset();
            } else {
                i2 = 0;
            }
            if (i2 <= this.G) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final BaseListAdapter<vbb> L3() {
        boolean z2;
        BaseListAdapter<vbb> L3 = super.L3();
        int i2 = 0;
        if (4 == this.Z0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            AlbumViewData albumViewData = this.I0;
            if (albumViewData != null) {
                i2 = albumViewData.getTotalCount();
            }
            L3.T(i2);
        }
        return L3;
    }

    public Function1<Integer, Integer> L4() {
        return new p(this);
    }

    public int M4(int i2) {
        return m6m.d(i2);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean N3() {
        if (!this.l0 || S4()) {
            return false;
        }
        return true;
    }

    public final int N4() {
        boolean z2;
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar == null) {
            return 0;
        }
        if (cOUIToolbar.getHeight() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            cOUIToolbar = null;
        }
        if (cOUIToolbar == null) {
            return 0;
        }
        return ((Number) this.t1.getValue()).intValue() + cOUIToolbar.getBottom();
    }

    public final TrackCallerEntry O4() {
        return (TrackCallerEntry) this.L0.getValue();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int P2() {
        String str;
        com.oplus.gallery.framework.abilities.data.model.a model;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel == 0 || (model = listViewModel.getModel()) == null) {
            str = null;
        } else {
            str = model.getModelType();
        }
        if (Intrinsics.areEqual(str, "/Mtp/MtpAlbum")) {
            return R$menu.base_selection_mtp;
        }
        return R$menu.base_selection_album_without_creation;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int P3() {
        return this.G0;
    }

    public final void P4(BottomMenuHelper.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "failureCode");
        if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.a.f13562a)) {
            kim.g(R$string.base_synthesis_enter_error_has_video_tip);
        } else if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.C0650b.f13563a)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String string = context.getResources().getString(R$string.base_collage_image_tips);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{2, 9}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kim.h(format);
        } else if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.d.f13565a)) {
            kim.g(R$string.collage_only_support_live_photo_under_limited_seconds_v2);
        } else if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.c.f13564a)) {
            kim.g(R$string.common_collage_unsupported_photo);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public int Q3() {
        return ((Number) this.H0.getValue()).intValue();
    }

    public final boolean Q4() {
        AlbumViewModel albumViewModel;
        AndroidViewModel androidViewModel = this.k0;
        Integer num = null;
        if (androidViewModel instanceof AlbumViewModel) {
            albumViewModel = (AlbumViewModel) androidViewModel;
        } else {
            albumViewModel = null;
        }
        if (albumViewModel != null) {
            num = Integer.valueOf(albumViewModel.E());
        }
        return CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4}), num);
    }

    public final boolean R4() {
        boolean z2;
        if (this.n0) {
            return true;
        }
        if (4 == this.Z0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || !hma.k(Z2())) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void S0(float f2, float f3) {
        if (isDetached()) {
            kg8.H("AlbumFragment", 3, a0.INSTANCE);
            return;
        }
        boolean z2 = true;
        this.g1 = true;
        kg8.c("AlbumFragment", 3, new b0(f2, f3));
        qu5 qu5 = this.f1;
        if (qu5 != null) {
            boolean i2 = i2();
            List<String> list = zu5.f13140a;
            if (!(!i2) || !qu5.e) {
                z2 = false;
            }
            if (!z2) {
                qu5 = null;
            }
            if (qu5 != null) {
                qu5.f(f2, f3);
            }
        }
    }

    public final boolean S4() {
        AlbumViewModel albumViewModel;
        boolean z2;
        if (!U4()) {
            return false;
        }
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof AlbumViewModel) {
            albumViewModel = (AlbumViewModel) androidViewModel;
        } else {
            albumViewModel = null;
        }
        if (albumViewModel == null || !albumViewModel.M()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public boolean T4() {
        return this.m1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        float dimension = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_fragment_item_view_horizontal_gap);
        aVar.f(S2());
        aVar.d = (int) 0.0f;
        aVar.e((int) dimension);
        aVar.g(bbm.e(Level.DAY, aVar.c()));
        l99 a2 = aVar.a();
        a2.b = this instanceof RecycleAlbumFragment ? 1 : 0;
        a2.g.top = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_normal_album_fragment_item_padding_top);
        return a2;
    }

    public boolean U4() {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int V2() {
        if (S4()) {
            return R$raw.base_empty_view_search_result;
        }
        return R$raw.base_empty_view_normal;
    }

    public void V4(List list, int i2, int i3, int i4, int i5) {
        nrj nrj;
        BaseActivity baseActivity;
        String str;
        String modelType;
        Intrinsics.checkNotNullParameter(list, "oliveImageDurations");
        if (!e8k.g()) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            fue fue = null;
            r2 = null;
            Resources resources = null;
            Integer valueOf = listViewModel != 0 ? Integer.valueOf(listViewModel.getTotalSize()) : null;
            if (i2 == R$id.action_share) {
                rkb.b("1", d2(), i3, i4, null, 48);
                Bundle bundle = new Bundle();
                ListViewModel<Data, TViewData> listViewModel2 = this.k0;
                if (listViewModel2 != 0) {
                    bundle.putInt("key_selection_data_id", listViewModel2.getSelectionDataId());
                }
                AlbumViewData albumViewData = this.I0;
                String str2 = "";
                if (albumViewData == null || (str = albumViewData.getId()) == null) {
                    str = str2;
                }
                bundle.putString("view_data_id", str);
                AlbumViewData albumViewData2 = this.I0;
                if (!(albumViewData2 == null || (modelType = albumViewData2.getModelType()) == null)) {
                    str2 = modelType;
                }
                bundle.putString("model_type", str2);
                Pair<Integer, fue> C4 = C4();
                E4().E(getContext(), bundle, new gl1(this), C4.component2(), C4.component1().intValue(), O4());
            } else if (i2 == R$id.action_video_trim) {
                E4().F(this, g2(null), O4());
                rkb.b("34", d2(), i3, i4, null, 48);
            } else if (i2 == R$id.action_photo_creation) {
                rkb.b("24", d2(), i3, i4, null, 48);
                E4().z(this, Q2(), g2("2006005"), O4(), d2(), new Function1<BottomMenuHelper.b, Unit>(this) { // from class: com.oplus.aiunit.vision.hl1
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BottomMenuHelper.b bVar) {
                        invoke(bVar);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BottomMenuHelper.b bVar) {
                        Intrinsics.checkNotNullParameter(bVar, "p0");
                        ((BaseAlbumFragment) this.receiver).P4(bVar);
                    }
                });
            } else if (i2 == R$id.action_photo_jigsaw) {
                E4().s(this, Q2(), i3, i4, i5, list, g2("2006005"), O4(), new Function1<BottomMenuHelper.b, Unit>(this) { // from class: com.oplus.aiunit.vision.il1
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BottomMenuHelper.b bVar) {
                        invoke(bVar);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BottomMenuHelper.b bVar) {
                        Intrinsics.checkNotNullParameter(bVar, "p0");
                        ((BaseAlbumFragment) this.receiver).P4(bVar);
                    }
                });
                rkb.b("4", d2(), i3, i4, null, 48);
            } else if (i2 == R$id.action_recycle) {
                BottomMenuHelper E4 = E4();
                boolean z2 = false;
                int intValue = valueOf != null ? valueOf.intValue() : 0;
                boolean z3 = this.T0;
                AlbumViewData albumViewData3 = this.I0;
                String id = albumViewData3 != null ? albumViewData3.getId() : null;
                TrackCallerEntry O4 = O4();
                Lifecycle lifecycle = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.jl1
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                        invoke((List<fue>) list2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list2, int i6) {
                        ((BaseAlbumFragment) this.receiver).i4(i6, list2);
                    }
                });
                E4.getClass();
                Intrinsics.checkNotNullParameter("action_recycle", "actionId");
                Intrinsics.checkNotNullParameter(O4, "trackCallerEntry");
                WeakReference<nrj> weakReference = E4.b;
                if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
                    int selectedItemCount = nrj.getSelectedItemCount();
                    if (e01.c().Y0()) {
                        if (e01.c().b1() && Intrinsics.areEqual(id, t1l.i0.toString()) && (z3 || selectedItemCount == intValue)) {
                            z2 = true;
                        }
                        if (z2) {
                            WeakReference<BaseActivity> weakReference2 = E4.f13559a;
                            if (!(weakReference2 == null || (baseActivity = weakReference2.get()) == null)) {
                                resources = baseActivity.getResources();
                            }
                            if (resources != null) {
                                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                nrj nrj2 = weakReference.get();
                                if (nrj2 != null) {
                                    nrj2.submitSelection(new com.oplus.gallery.business_lib.helper.p(E4, "action_recycle", booleanRef, resources, intValue, O4, lifecycleCallbackWrapper));
                                }
                            }
                        }
                    }
                    BottomMenuHelper.D(E4, "action_recycle", intValue, null, O4, false, null, null, lifecycleCallbackWrapper, 228);
                }
                rkb.b(TrackHelper.VALUE_SOURCE_QQ_0, d2(), i3, i4, null, 48);
            } else if (i2 == R$id.action_move_to) {
                BottomMenuHelper E42 = E4();
                ListViewModel<Data, TViewData> listViewModel3 = this.k0;
                com.oplus.gallery.framework.abilities.data.model.a model = listViewModel3 != 0 ? listViewModel3.getModel() : null;
                dh0 dh0 = model instanceof dh0 ? (dh0) model : null;
                if (dh0 != null) {
                    fue = dh0.e();
                }
                TrackCallerEntry O42 = O4();
                Lifecycle lifecycle2 = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper2 = new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle2, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.kl1
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                        invoke((List<fue>) list2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list2, int i6) {
                        ((BaseAlbumFragment) this.receiver).i4(i6, list2);
                    }
                });
                Lazy<Integer> lazy = BottomMenuHelper.o;
                E42.o(this, fue, O42, false, lifecycleCallbackWrapper2);
                rkb.b("3", d2(), i3, i4, null, 48);
            } else if (i2 == R$id.action_import) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    E4().r(null, activity, O4());
                }
            } else {
                int i6 = R$id.action_more;
                if (i2 == i6) {
                    ArrayList<cxc> I4 = I4();
                    BottomMenuHelper E43 = E4();
                    BottomNavigationView Q2 = Q2();
                    String g2 = g2(null);
                    ListViewModel<Data, TViewData> listViewModel4 = this.k0;
                    com.oplus.gallery.framework.abilities.data.model.a model2 = listViewModel4 != 0 ? listViewModel4.getModel() : null;
                    dh0 dh02 = model2 instanceof dh0 ? (dh0) model2 : null;
                    fue e2 = dh02 != null ? dh02.e() : null;
                    Lifecycle lifecycle3 = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle3, "<get-lifecycle>(...)");
                    E43.v(this, Q2, g2, e2, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle3, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.ll1
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                            invoke((List<fue>) list2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list2, int i7) {
                            ((BaseAlbumFragment) this.receiver).i4(i7, list2);
                        }
                    }), O4(), i6, I4);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        BaseActivity baseActivity;
        BaseFastScrollerView baseFastScrollerView;
        FastScrollerButtonView fastScrollerButtonView;
        ViewGroup viewGroup;
        View view2;
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation;
        COUIToolbar cOUIToolbar;
        int i2;
        AlbumRecycleView albumRecycleView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        FragmentActivity activity = getActivity();
        BaseListItemAnimator baseListItemAnimator = null;
        if (activity != null) {
            View findViewById = activity.findViewById(R$id.pre_transition_view_container);
            if (findViewById != null) {
                this.x1 = (PhotoClipBoundTransitionView) findViewById.findViewById(R$id.pre_transition_view);
            } else {
                findViewById = null;
            }
            this.w1 = findViewById;
        }
        this.g0 = T4();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            AlbumViewData albumViewData = this.I0;
            if (albumViewData != null) {
                listViewModel.setViewData(albumViewData, this.J0);
            }
            listViewModel.getPositiveOrderLiveData().observe(this, new v0(new f(this)));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity2;
        } else {
            baseActivity = null;
        }
        BottomMenuHelper bottomMenuHelper = new BottomMenuHelper(baseActivity, this.k0);
        Intrinsics.checkNotNullParameter(bottomMenuHelper, "<set-?>");
        this.K0 = bottomMenuHelper;
        if (this instanceof RecycleAlbumFragment) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ewk ewk = new ewk(context);
            ewk.i = this.r1;
            O3().z(ewk);
            this.N0 = ewk;
        }
        this.r0 = (AppBarLayout) view.findViewById(R$id.appbar_layout);
        RecyclerViewFastScroller recyclerViewFastScroller = (RecyclerViewFastScroller) view.findViewById(R$id.fastScroller);
        this.q0 = recyclerViewFastScroller;
        if (recyclerViewFastScroller != null) {
            baseFastScrollerView = recyclerViewFastScroller.getScrollThumbView();
        } else {
            baseFastScrollerView = null;
        }
        if (baseFastScrollerView instanceof FastScrollerButtonView) {
            fastScrollerButtonView = (FastScrollerButtonView) baseFastScrollerView;
        } else {
            fastScrollerButtonView = null;
        }
        if (fastScrollerButtonView != null) {
            fastScrollerButtonView.setScrollerWithMessageEnable(Q4());
            fastScrollerButtonView.setScrollerMessageObtain(new Function2<Float, Float, String>(this) { // from class: com.oplus.aiunit.vision.dl1
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ String invoke(Float f2, Float f3) {
                    return invoke(f2.floatValue(), f3.floatValue());
                }

                public final String invoke(float f2, float f3) {
                    int i3;
                    qlc qlc;
                    View findChildViewUnder;
                    RecyclerView recyclerView;
                    View findChildViewUnder2;
                    RecyclerView recyclerView2;
                    BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) this.receiver;
                    int i4 = BaseAlbumFragment.R1;
                    RecyclerView recyclerView3 = baseAlbumFragment.j0;
                    Integer num = null;
                    Integer valueOf = (recyclerView3 == null || (findChildViewUnder2 = recyclerView3.findChildViewUnder(f2, f3)) == null || (recyclerView2 = baseAlbumFragment.j0) == null) ? null : Integer.valueOf(recyclerView2.getChildLayoutPosition(findChildViewUnder2));
                    int i5 = -1;
                    if (valueOf == null || valueOf.intValue() == -1) {
                        float abs = Math.abs(baseAlbumFragment.K3().g.height());
                        RecyclerView recyclerView4 = baseAlbumFragment.j0;
                        Integer valueOf2 = (recyclerView4 == null || (findChildViewUnder = recyclerView4.findChildViewUnder(f2, f3 - abs)) == null || (recyclerView = baseAlbumFragment.j0) == null) ? null : Integer.valueOf(recyclerView.getChildLayoutPosition(findChildViewUnder));
                        if (valueOf2 == null || valueOf2.intValue() == -1) {
                            vei vei = baseAlbumFragment.O3().h;
                            if (!vei.c()) {
                                i5 = vei.b;
                            }
                            i3 = i5;
                        } else {
                            i3 = valueOf2.intValue();
                        }
                    } else {
                        i3 = valueOf.intValue();
                    }
                    ListViewModel<Data, TViewData> listViewModel2 = baseAlbumFragment.k0;
                    if (!(listViewModel2 == 0 || (qlc = (qlc) listViewModel2.getCacheData(i3)) == null)) {
                        AndroidViewModel androidViewModel = baseAlbumFragment.k0;
                        AlbumViewModel albumViewModel = androidViewModel instanceof AlbumViewModel ? (AlbumViewModel) androidViewModel : null;
                        if (albumViewModel != null) {
                            num = Integer.valueOf(albumViewModel.E());
                        }
                        boolean z2 = false;
                        boolean z3 = (num != null && num.intValue() == 1) || (num != null && num.intValue() == 2);
                        Lazy lazy = baseAlbumFragment.l1;
                        if (z3) {
                            return ((FastScrollerMessageFormater) lazy.getValue()).a(qlc.q(), FastScrollerMessageFormater.Formater.YYYY_MM_DD);
                        }
                        if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 4)) {
                            z2 = true;
                        }
                        if (z2) {
                            return ((FastScrollerMessageFormater) lazy.getValue()).a(((long) 1000) * qlc.p(), FastScrollerMessageFormater.Formater.YYYY_MM_DD);
                        }
                    }
                    return "";
                }
            });
        }
        View findViewById2 = view.findViewById(R$id.album_top_translucent_view);
        if (findViewById2 != null) {
            findViewById2.setAlpha(0.0f);
            findViewById2.setVisibility(0);
        } else {
            findViewById2 = null;
        }
        this.F1 = findViewById2;
        if (this.O) {
            AppBarLayout appBarLayout = this.r0;
            if (appBarLayout != null) {
                appBarLayout.setBackground(requireContext().getDrawable(17170445));
            }
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                i2 = recyclerView.getPaddingTop();
            } else {
                i2 = 0;
            }
            this.G = i2;
            RecyclerView recyclerView2 = this.j0;
            if (recyclerView2 instanceof AlbumRecycleView) {
                albumRecycleView = (AlbumRecycleView) recyclerView2;
            } else {
                albumRecycleView = null;
            }
            if (albumRecycleView != null) {
                albumRecycleView.setOnOverScrollListener(new el1(this, albumRecycleView));
            }
            RecyclerView recyclerView3 = this.j0;
            if (recyclerView3 != null) {
                recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$initImmersiveView$2
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView4, int i3) {
                        Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                        super.onScrollStateChanged(recyclerView4, i3);
                        if (i3 == 0) {
                            BaseAlbumFragment.this.v1.a();
                            boolean z2 = OplusJankWrapper.f13292a;
                            Context context2 = recyclerView4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            OplusJankWrapper.c(context2, 3, "RECYCLERVIEW_SCROLL", OplusJankWrapper.ScrollState.Idle);
                        } else if (i3 == 1) {
                            boolean z3 = OplusJankWrapper.f13292a;
                            Context context3 = recyclerView4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            OplusJankWrapper.c(context3, 3, "RECYCLERVIEW_SCROLL", OplusJankWrapper.ScrollState.Drag);
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView4, int i3, int i4) {
                        boolean z2;
                        Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                        BaseAlbumFragment baseAlbumFragment = BaseAlbumFragment.this;
                        if (baseAlbumFragment.Q0 && recyclerView4.getScrollState() == 1 && Math.abs(i4) > 0) {
                            baseAlbumFragment.Q0 = false;
                        }
                        COUIPopupListWindow cOUIPopupListWindow = baseAlbumFragment.F4().d;
                        if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            TemplateFragment.I2(baseAlbumFragment, recyclerView4.computeVerticalScrollOffset(), false, true, 10);
                        }
                    }
                });
            }
            RecyclerView recyclerView4 = this.j0;
            if (recyclerView4 != null) {
                recyclerView4.addOnLayoutChangeListener(new View.OnLayoutChangeListener(recyclerView4) { // from class: com.oplus.aiunit.vision.zk1
                    public final /* synthetic */ RecyclerView b;

                    {
                        this.b = r2;
                    }

                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                        int i11 = BaseAlbumFragment.R1;
                        BaseAlbumFragment baseAlbumFragment = BaseAlbumFragment.this;
                        Intrinsics.checkNotNullParameter(baseAlbumFragment, "this$0");
                        RecyclerView recyclerView5 = this.b;
                        Intrinsics.checkNotNullParameter(recyclerView5, "$it");
                        kg8.c("AlbumFragment", 3, fl1.INSTANCE);
                        TemplateFragment.I2(baseAlbumFragment, recyclerView5.computeVerticalScrollOffset(), false, false, 14);
                        ewk ewk2 = baseAlbumFragment.N0;
                        if (ewk2 != null) {
                            ewk2.s();
                        }
                    }
                });
            }
        }
        fma Z2 = Z2();
        if (Z2 != null) {
            if (!g3()) {
                Z2 = null;
            }
            if (Z2 != null) {
                RecyclerView recyclerView5 = this.j0;
                if (recyclerView5 != null) {
                    sidePaneWithAlbumAnimation = new SidePaneWithAlbumAnimation(this, recyclerView5);
                } else {
                    sidePaneWithAlbumAnimation = null;
                }
                this.p1 = sidePaneWithAlbumAnimation;
                boolean R4 = R4();
                TemplateFragment.t3(this, R4);
                if (!R4 && (cOUIToolbar = this.F) != null) {
                    cOUIToolbar.setTitleMarginStart(getResources().getDimensionPixelSize(R$dimen.appbar_title_margin_start));
                }
                View view3 = this.v;
                if (view3 != null) {
                    new PageLayoutDisabledAdjust(this, Z2, dpe.INSTANCE).v(view3);
                }
            }
        }
        if (o2() && (view2 = this.v) != null) {
            new DropAlbumManager(this).f(view2, this.I0);
        }
        AppBarLayout appBarLayout2 = this.r0;
        if (appBarLayout2 != null) {
            viewGroup = (ViewGroup) appBarLayout2.findViewById(com.oplus.gallery.foundation.ui.R$id.header_content);
        } else {
            viewGroup = null;
        }
        this.L1 = viewGroup;
        RecyclerView recyclerView6 = this.j0;
        if (recyclerView6 != null) {
            recyclerView6.setItemViewCacheSize(20);
            recyclerView6.getRecycledViewPool().setMaxRecycledViews(0, 60);
            RecyclerView.ItemAnimator itemAnimator = recyclerView6.getItemAnimator();
            if (itemAnimator instanceof BaseListItemAnimator) {
                baseListItemAnimator = (BaseListItemAnimator) itemAnimator;
            }
            if (baseListItemAnimator != null) {
                baseListItemAnimator.b(this.P1);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean W3() {
        PerformanceLevelUtils.b();
        PerformanceLevelUtils.PerformanceLevel performanceLevel = PerformanceLevelUtils.PerformanceLevel.LOWER;
        return false;
    }

    /* renamed from: W4 */
    public void o(int i2, vbb vbb, int i3, View view) {
        kg8.c("AlbumFragment", 3, new h0(vbb, i2));
        if (vbb != null) {
            if (this.n0) {
                if (!O3().M(i2)) {
                    RecyclerView recyclerView = this.j0;
                    if (recyclerView != null) {
                        qmi.c(recyclerView);
                    }
                    boolean boolean$default = ExtraMap.getBoolean$default(vbb.e, "isSelected", false, 2, null);
                    if ((i3 != 0 || !T4()) && T4()) {
                        if (boolean$default) {
                            int position = vbb.getPosition();
                            ListViewModel<Data, TViewData> listViewModel = this.k0;
                            if (listViewModel != 0) {
                                listViewModel.unselectItem(position, true);
                            }
                            ynm.c(kom.b, "2006019003", "2006019", null, false, new xuj(false), 12);
                            return;
                        }
                        t4(vbb.getPosition(), true);
                        ynm.c(kom.b, "2006019003", "2006019", null, false, new xuj(false), 12);
                    } else if (!e8k.g()) {
                        c5(vbb, true);
                        ynm.c(kom.b, "2006019003", "2006019", null, false, new xuj(true), 12);
                    }
                }
            } else if (!e8k.g()) {
                c5(vbb, false);
            }
        }
    }

    public final void X4() {
        boolean z2;
        MenuItem menuItem = this.H1;
        if (menuItem != null) {
            if (!this.P0 || S4()) {
                z2 = false;
            } else {
                z2 = true;
            }
            menuItem.setVisible(z2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001f, code lost:
        if (r3.isInMultiWindowMode() == true) goto L_0x0023;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Y0(androidx.core.view.WindowInsetsCompat r3) {
        /*
            r2 = this;
            java.lang.String r0 = "windowInsets"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            super.Y0(r3)
            boolean r3 = r2 instanceof com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment
            if (r3 == 0) goto L_0x0014
            com.oplus.aiunit.vision.ewk r3 = r2.N0
            if (r3 == 0) goto L_0x0014
            r3.r()
        L_0x0014:
            androidx.fragment.app.FragmentActivity r3 = r2.getActivity()
            if (r3 == 0) goto L_0x0022
            boolean r3 = r3.isInMultiWindowMode()
            r0 = 1
            if (r3 != r0) goto L_0x0022
            goto L_0x0023
        L_0x0022:
            r0 = 0
        L_0x0023:
            if (r0 == 0) goto L_0x0034
            com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$p0 r3 = com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.p0.INSTANCE
            java.lang.String r0 = r2.d0
            r1 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r1, r3)
            int r3 = r2.R2()
            r2.f5(r3)
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.Y0(androidx.core.view.WindowInsetsCompat):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int Y2() {
        if (S4()) {
            return R$string.main_filter_empty_result;
        }
        return R$string.base_no_photo_or_video_tips;
    }

    public void Y4(AlbumViewData albumViewData, TrackCallerEntry trackCallerEntry) {
        String str;
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        Context context = getContext();
        if (context != null) {
            BottomMenuHelper E4 = E4();
            u0 u0Var = new Function2<Boolean, String, Unit>(this) { // from class: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.u0
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str2) {
                    invoke(bool.booleanValue(), str2);
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z2, String str2) {
                    BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) this.receiver;
                    int i2 = BaseAlbumFragment.R1;
                    baseAlbumFragment.getClass();
                    if (z2) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseAlbumFragment), tfj.i(Dispatchers.INSTANCE), null, new wl1(baseAlbumFragment, str2, null), 2, null);
                    } else {
                        kg8.s("AlbumFragment", 3, null, xl1.INSTANCE, 4);
                    }
                }
            };
            AlbumViewData albumViewData2 = this.I0;
            if (albumViewData2 != null) {
                str = albumViewData2.getId();
            } else {
                str = null;
            }
            E4.B(context, trackCallerEntry, u0Var, fue.b(str));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public int Z1() {
        return R$layout.base_fragment_normal_album;
    }

    public void Z4(int i2) {
        BaseListAdapter<vbb> O3 = O3();
        int E = O3().E() + (i2 - 1);
        if (E != -1) {
            RecyclerView.LayoutManager layoutManager = O3.k;
            if (layoutManager != null) {
                layoutManager.scrollToPosition(O3.F() + E);
                return;
            }
            return;
        }
        O3.getClass();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new s(this));
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void a0(float f2, float f3) {
        if (isDetached()) {
            kg8.H("AlbumFragment", 3, x.INSTANCE);
            return;
        }
        qu5 qu5 = this.f1;
        if (qu5 != null) {
            boolean i2 = i2();
            List<String> list = zu5.f13140a;
            boolean z2 = true;
            if (!(!i2) || !qu5.e) {
                z2 = false;
            }
            if (!z2) {
                qu5 = null;
            }
            if (qu5 != null) {
                qu5.d(f2, f3);
            }
        }
    }

    public final void a5(AlbumViewData albumViewData, Bundle bundle) {
        boolean z2;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        this.I0 = albumViewData;
        Bundle supportedAbilities = albumViewData.getSupportedAbilities();
        boolean z3 = false;
        if (supportedAbilities != null) {
            z2 = supportedAbilities.getBoolean("isSupportCreateMemory");
        } else {
            z2 = false;
        }
        this.O0 = z2;
        Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
        if (supportedAbilities2 != null) {
            z3 = supportedAbilities2.getBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM);
        }
        this.X0 = z3;
        this.J0 = bundle;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void b3() {
        super.b3();
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), Q3());
        }
    }

    public void b5(Bundle bundle) {
        boolean z2;
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        String string = bundle.getString("media-path");
        if (string == null || string.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            kg8.c("AlbumFragment", 3, new w0(string));
            Bundle bundle2 = bundle.getBundle("albumModelBundle.key");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            String string2 = bundle.getString("model_type", "/Local/LocalAlbum");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = bundle.getString("album_title");
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, bundle.getBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, false));
            Unit unit = Unit.INSTANCE;
            a5(new AlbumViewData(string, 0, string2, true, 0, 0, string3, null, null, null, null, bundle3, 0, 6016, null), bundle2);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter.a
    public final void c(int i2, int i3, int i4, boolean z2) {
        super.c(i2, i3, i4, z2);
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(O3().v);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean c4() {
        Object obj;
        StyleData style;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel == 0 || (style = listViewModel.getStyle(StyleType.TYPE_RECT_THUMB_STYLE)) == null) {
            obj = null;
        } else {
            obj = style.get((Object) StyleData.KEY_THUMB_SIZE_TYPE);
        }
        int M4 = M4(K3().h);
        boolean z2 = false;
        if (obj != null && obj.equals(Integer.valueOf(M4))) {
            z2 = true;
        }
        return !z2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:99:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x0084 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r10v8. Raw type applied. Possible types: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln>, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel */
    /* JADX DEBUG: Type inference failed for r2v25. Raw type applied. Possible types: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln>, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel */
    /* JADX DEBUG: Type inference failed for r4v10. Raw type applied. Possible types: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln>, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel */
    /* JADX DEBUG: Type inference failed for r5v18. Raw type applied. Possible types: java.util.List<DATA>, java.util.List */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.Class, java.lang.Class<com.oplus.aiunit.vision.a8a>] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01aa  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01c2  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01c5  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c5(com.oplus.aiunit.vision.vbb r10, boolean r11) {
        /*
        // Method dump skipped, instructions count: 466
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.c5(com.oplus.aiunit.vision.vbb, boolean):void");
    }

    public void d5(Bundle bundle, boolean z2, Integer num) {
        Context context;
        Intent intent;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.c("AlbumFragment", 3, new y0(bundle, num, this));
        PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.B1.getValue();
        if (!(photoPageTransitionManager == null || e8k.g() || (context = getContext()) == null)) {
            Intrinsics.checkNotNull(context);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            } else {
                intent = null;
            }
            if (intent == null) {
                intent = new Intent();
            } else {
                Intrinsics.checkNotNull(intent);
            }
            fue b2 = fue.b(bundle.getString("media-item-path"));
            Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(b2, "path");
            this.C0.getClass();
            f5m b3 = glg.b(context, b2);
            if (b3 != null) {
                this.y1 = b3;
                tlh tlh = new tlh(intent, bundle, this.z1, b3);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(tlh, "startInfo");
                g0 g0Var = this.A1;
                Intrinsics.checkNotNullParameter(g0Var, "transitionRegion");
                Intrinsics.checkNotNullParameter(photoPageTransitionManager, "transitionManager");
                glg.e(context, tlh, g0Var, photoPageTransitionManager);
            }
        }
        BaseFragment.D2(this, null, e65.c(getActivity()), new pkh("router://picture3d/picture_fragment"), null, null, bundle, null, 89);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public String e2() {
        return this.F0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public ListViewModel<qlc, vbb> e4() {
        ViewModel viewModel = new ViewModelProvider(this).get(AlbumViewModel.class);
        ((AlbumViewModel) viewModel).s = U4();
        return (ListViewModel) viewModel;
    }

    public void e5(Set set, int i2) {
        boolean z2;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                BottomMenuHelper E4 = E4();
                if (set == null) {
                    set = listViewModel.getSelectedItems();
                }
                E4.getClass();
                BottomMenuHelper.j0(i2, set, Q2);
            }
            if (3 == this.Z0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                BottomMenuHelper E42 = E4();
                int i3 = R$id.action_move_to;
                E42.getClass();
                BottomMenuHelper.Y(i3, false, Q2);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter.a
    public final void f() {
        super.f();
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void f4() {
        qi8.b("AlbumFragment.onEnterSelection", new c0(this));
    }

    public final void f5(int i2) {
        RecyclerView.LayoutManager layoutManager;
        int i3;
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            if (!Q2.a()) {
                Q2 = null;
            }
            if (Q2 != null) {
                RecyclerView recyclerView = this.j0;
                boolean z2 = false;
                if (!(recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || !(layoutManager instanceof LinearLayoutManager))) {
                    int itemCount = O3().getItemCount() - 1;
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    if (linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 && linearLayoutManager.findLastCompletelyVisibleItemPosition() == itemCount) {
                        View findViewByPosition = layoutManager.findViewByPosition(itemCount - O3().E());
                        if (findViewByPosition != null) {
                            i3 = findViewByPosition.getBottom();
                        } else {
                            i3 = 0;
                        }
                        RecyclerView recyclerView2 = this.j0;
                        Intrinsics.checkNotNull(recyclerView2);
                        if ((recyclerView2.getBottom() - i3) - T2() > R2()) {
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    i2 = Q3();
                }
                int T2 = T2() + i2;
                RecyclerView recyclerView3 = this.j0;
                if (recyclerView3 != null) {
                    recyclerView3.setPadding(recyclerView3.getPaddingLeft(), recyclerView3.getPaddingTop(), recyclerView3.getPaddingRight(), T2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void g1(float f2, float f3) {
        if (isDetached()) {
            kg8.H("AlbumFragment", 3, y.INSTANCE);
            return;
        }
        boolean z2 = false;
        this.g1 = false;
        qu5 qu5 = this.f1;
        if (qu5 != null) {
            boolean i2 = i2();
            List<String> list = zu5.f13140a;
            if ((!i2) && qu5.e) {
                z2 = true;
            }
            if (!z2) {
                qu5 = null;
            }
            if (qu5 != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new z(this, qu5, f2, f3, null), 2, null);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public String g2(String str) {
        String str2;
        com.oplus.gallery.framework.abilities.data.model.a aVar;
        dh0 dh0;
        if (str == null) {
            return "album_page";
        }
        int hashCode = str.hashCode();
        if (hashCode == -1449271570) {
            str2 = "2006002";
        } else if (hashCode != -1449271567) {
            if (hashCode != 1537220) {
                return "album_page";
            }
            str2 = "2006";
        } else if (!str.equals("2006005")) {
            return "album_page";
        } else {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            wmc wmc = null;
            if (listViewModel != 0) {
                aVar = listViewModel.getModel();
            } else {
                aVar = null;
            }
            if (aVar instanceof dh0) {
                dh0 = (dh0) aVar;
            } else {
                dh0 = null;
            }
            if (dh0 != null) {
                wmc = dh0.getPackedMediaSet();
            }
            if (wmc instanceof com.oplus.gallery.business_lib.model.data.local.set.q) {
                return "favorite_album_set_page";
            }
            if (wmc instanceof com.oplus.gallery.business_lib.model.data.local.set.a) {
                return "all_picture_album_set_page";
            }
            return "album_page";
        }
        str.equals(str2);
        return "album_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void g4() {
        qi8.b("AlbumFragment.onExitSelection", new d0(this));
    }

    public final void g5(int i2, int i3, int i4) {
        Resources resources;
        Resources resources2;
        uim a3 = a3();
        if (a3 == null || !a3.b) {
            String str = null;
            if (i4 == 0) {
                Context context = getContext();
                if (!(context == null || (resources2 = context.getResources()) == null)) {
                    str = resources2.getString(i2);
                }
            } else {
                Context context2 = getContext();
                if (!(context2 == null || (resources = context2.getResources()) == null)) {
                    str = resources.getQuantityString(i3, i4, Integer.valueOf(i4));
                }
            }
            TemplateFragment.a aVar = this.T;
            if (aVar != null) {
                aVar.setTitle(str);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void h4() {
        AlbumViewModel albumViewModel;
        AlbumViewModel albumViewModel2;
        AlbumViewModel albumViewModel3;
        MutableLiveData<Pair<Boolean, Integer>> mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData mutableLiveData4;
        AndroidViewModel androidViewModel = this.k0;
        AlbumViewModel albumViewModel4 = null;
        if (androidViewModel instanceof AlbumViewModel) {
            albumViewModel = (AlbumViewModel) androidViewModel;
        } else {
            albumViewModel = null;
        }
        if (!(albumViewModel == null || (mutableLiveData4 = albumViewModel.l) == null)) {
            mutableLiveData4.observe(this, new v0(new al1(this)));
        }
        AndroidViewModel androidViewModel2 = this.k0;
        if (androidViewModel2 instanceof AlbumViewModel) {
            albumViewModel2 = (AlbumViewModel) androidViewModel2;
        } else {
            albumViewModel2 = null;
        }
        if (!(albumViewModel2 == null || (mutableLiveData3 = albumViewModel2.p) == null)) {
            mutableLiveData3.observe(this, new v0(l0.INSTANCE));
        }
        AndroidViewModel androidViewModel3 = this.k0;
        if (androidViewModel3 instanceof AlbumViewModel) {
            albumViewModel3 = (AlbumViewModel) androidViewModel3;
        } else {
            albumViewModel3 = null;
        }
        if (!(albumViewModel3 == null || (mutableLiveData2 = albumViewModel3.g) == null)) {
            mutableLiveData2.observe(this, new v0(new m0(this)));
        }
        AndroidViewModel androidViewModel4 = this.k0;
        if (androidViewModel4 instanceof AlbumViewModel) {
            albumViewModel4 = (AlbumViewModel) androidViewModel4;
        }
        if (albumViewModel4 != null && (mutableLiveData = albumViewModel4.f13727a) != null) {
            mutableLiveData.observe(this, new v0(new n0(this)));
        }
    }

    public final void h5(int i2) {
        Integer num;
        FragmentActivity activity;
        int i3;
        g5(R$string.base_title_select_image, R$plurals.base_title_has_select, i2);
        MenuCheckButton menuCheckButton = this.R0;
        Integer num2 = null;
        if (menuCheckButton != null) {
            num = Integer.valueOf(menuCheckButton.getState());
        } else {
            num = null;
        }
        MenuCheckButton menuCheckButton2 = this.R0;
        if (menuCheckButton2 != null) {
            if (a4()) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            menuCheckButton2.setState(i3);
        }
        MenuCheckButton menuCheckButton3 = this.R0;
        if (menuCheckButton3 != null) {
            num2 = Integer.valueOf(menuCheckButton3.getState());
        }
        if (!Intrinsics.areEqual(num, num2) && (activity = getActivity()) != null) {
            activity.invalidateOptionsMenu();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public n58 i() {
        return new o(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean i3() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void i4(int i2, List list) {
        int i3;
        int i4;
        Bundle specifiedCount;
        Bundle specifiedCount2;
        super.i4(i2, list);
        if (i2 == 2) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new em1(this, null), 2, null);
        }
        if (i2 == 0) {
            boolean z2 = false;
            if (list != null) {
                int size = list.size();
                AlbumViewData albumViewData = this.M0;
                if (albumViewData == null || (specifiedCount2 = albumViewData.getSpecifiedCount()) == null) {
                    i3 = 0;
                } else {
                    i3 = specifiedCount2.getInt("key_image_count");
                }
                AlbumViewData albumViewData2 = this.M0;
                if (albumViewData2 == null || (specifiedCount = albumViewData2.getSpecifiedCount()) == null) {
                    i4 = 0;
                } else {
                    i4 = specifiedCount.getInt("key_video_count");
                }
                if (size == i3 + i4) {
                    z2 = true;
                }
            }
            if (z2) {
                kg8.c("AlbumFragment", 3, am1.INSTANCE);
            } else {
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new bm1(this, list, null), 2, null);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void j3(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        E4().c = menuItem.getItemId();
        Function1<? super Set<fue>, Unit> tVar = new t(this, menuItem);
        Intrinsics.checkNotNullParameter(tVar, "completedHandle");
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            listViewModel.submitSelection(tVar);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void k3(int i2) {
        qi8.b("AlbumFragment.onUpdateBottomNavBarHeight", new u(this, i2));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void k4() {
        int i2;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            i2 = listViewModel.getSelectedItemCount();
        } else {
            i2 = 0;
        }
        h5(i2);
        RecyclerViewFastScroller recyclerViewFastScroller = this.q0;
        if (recyclerViewFastScroller != null) {
            recyclerViewFastScroller.f();
        }
        Lazy lazy = this.C1;
        ws4 ws4 = this.D1;
        ((Handler) lazy.getValue()).removeCallbacks(ws4);
        ((Handler) lazy.getValue()).postDelayed(ws4, 200);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void l4(ListViewModel<qlc, vbb> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(M4(K3().h)));
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), context)));
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            listViewModel.addStyle(StyleType.TYPE_RECT_THUMB_STYLE, styleData);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:115:0x01ad, code lost:
        if (r1 > r11.G) goto L_0x01af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0184, code lost:
        if (r1 > r11.G) goto L_0x0186;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0196  */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m3(com.oplus.aiunit.vision.gnb r12, com.oplus.aiunit.vision.wj5 r13, java.util.ArrayList r14) {
        /*
        // Method dump skipped, instructions count: 475
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.m3(com.oplus.aiunit.vision.gnb, com.oplus.aiunit.vision.wj5, java.util.ArrayList):void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void m4(int i2) {
        boolean z2;
        SectionDiffer sectionDiffer;
        RecyclerView recyclerView;
        LiveData activeInfoLiveData;
        ListViewModel.a aVar;
        boolean z3 = true;
        if (i2 != 0 || !isResumed() || !N3()) {
            z2 = false;
        } else {
            N2();
            z2 = true;
        }
        if (!z2) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel == 0 || (activeInfoLiveData = listViewModel.getActiveInfoLiveData()) == null || (aVar = (ListViewModel.a) activeInfoLiveData.getValue()) == null) {
                sectionDiffer = null;
            } else {
                sectionDiffer = aVar.b;
            }
            if (mhc.e(sectionDiffer)) {
                o4(i2);
            }
            if (i2 > 0 && this.Q0) {
                kg8.c("AlbumFragment", 3, new r0(i2));
                Z4(i2);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
            if (this.n0) {
                k4();
            }
            View view = getView();
            if (view != null) {
                view.post(new nuj(this, i2, 1));
            }
            if (this.i1) {
                if (4 != this.Z0) {
                    z3 = false;
                }
                if (z3 && (recyclerView = this.j0) != null) {
                    recyclerView.post(new lu7(this, 2));
                }
                this.i1 = false;
                this.s1 = i2;
            }
        } else if (this.i1) {
            kg8.c("AlbumFragment", 3, new q0(this, i2));
            this.s1 = i2;
        }
    }

    @Override // com.oplus.aiunit.vision.ria
    public final Rect n1(int i2, boolean z2) {
        if (i2 != -1) {
            return O3().I(i2);
        }
        return new Rect();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void o4(int i2) {
        int i3;
        if (i2 == 0) {
            y4(-2);
            y3(false);
        } else {
            y4(-1);
            c3();
        }
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            i3 = recyclerView.computeVerticalScrollOffset();
        } else {
            i3 = 0;
        }
        TemplateFragment.I2(this, i3, true, false, 8);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        boolean z2;
        FragmentActivity activity;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1234) {
            if (3 == this.Z0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && (activity = getActivity()) != null) {
                activity.overridePendingTransition(R$anim.business_lib_close_slide_enter_no_alpha, com.support.appcompat.R$anim.coui_close_slide_exit);
                return;
            }
            return;
        }
        BottomMenuHelper E4 = E4();
        CharSequence charSequence = null;
        if (intent != null) {
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                charSequence = cOUIToolbar.getTitle();
            }
            intent.putExtra("navigate_title_text", charSequence);
            Unit unit = Unit.INSTANCE;
        } else {
            intent = null;
        }
        E4.J(i2, i3, intent);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ewk ewk;
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if ((this instanceof RecycleAlbumFragment) && (ewk = this.N0) != null) {
            ewk.r();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O = true;
        this.Q0 = f3();
        e01.e().b(this.W0, this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("ALBUM_NAVIGATION_TRACK_PAGE_ID");
            if (string != null) {
                x2(string);
            }
            this.Z0 = arguments.getInt("from_page", -1);
            b5(arguments);
            AlbumViewData albumViewData = (AlbumViewData) arguments.getParcelable("albumViewData.key");
            if (albumViewData != null) {
                Intrinsics.checkNotNull(albumViewData);
                Bundle bundle2 = arguments.getBundle("albumModelBundle.key");
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                Intrinsics.checkNotNull(bundle2);
                a5(albumViewData, bundle2);
            }
        }
        this.e1 = d59.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v2. Raw type applied. Possible types: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln>, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel */
    /* JADX DEBUG: Type inference failed for r12v23. Raw type applied. Possible types: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> */
    /* JADX DEBUG: Type inference failed for r5v5. Raw type applied. Possible types: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x013c, code lost:
        if (r4 == false) goto L_0x0141;
     */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01db  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0242  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0251  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x026c  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0185  */
    /* JADX WARNING: Unknown variable types count: 4 */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreateOptionsMenu(android.view.Menu r11, android.view.MenuInflater r12) {
        /*
        // Method dump skipped, instructions count: 763
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.onCreateOptionsMenu(android.view.Menu, android.view.MenuInflater):void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        AlbumRecycleView albumRecycleView;
        BottomMenuHelper bottomMenuHelper;
        super.onDestroy();
        RecyclerView recyclerView = this.j0;
        if (recyclerView instanceof AlbumRecycleView) {
            albumRecycleView = (AlbumRecycleView) recyclerView;
        } else {
            albumRecycleView = null;
        }
        if (albumRecycleView != null) {
            albumRecycleView.setOnOverScrollListener(null);
        }
        PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.B1.getValue();
        if (photoPageTransitionManager != null) {
            photoPageTransitionManager.e.release();
        }
        e01.e().g(this.W0);
        if (this.K0 != null) {
            bottomMenuHelper = E4();
        } else {
            bottomMenuHelper = null;
        }
        if (bottomMenuHelper != null) {
            bottomMenuHelper.T();
        }
        COUIPopupListWindow cOUIPopupListWindow = F4().d;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
        qi8.b("clearAbilityCache", new w(this));
        OneTouchShareController oneTouchShareController = this.E1;
        if (oneTouchShareController != null) {
            oneTouchShareController.b();
        }
        this.E1 = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        COUIActionMenuView menuView;
        COUIToolbar cOUIToolbar = this.F;
        if (!(cOUIToolbar == null || (menuView = cOUIToolbar.getMenuView()) == null)) {
            menuView.setOverflowMenuListener(null);
        }
        super.onDestroyView();
        this.M1 = null;
        ((Handler) this.C1.getValue()).removeCallbacks(this.D1);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        String str;
        AlbumViewData albumViewData;
        MenuItem menuItem2;
        boolean z2;
        boolean z3;
        com.oplus.gallery.framework.abilities.data.model.a model;
        Integer num;
        com.oplus.gallery.framework.abilities.data.model.a aVar;
        dh0 dh0;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        boolean z4 = false;
        if (!isResumed() || e8k.g()) {
            return false;
        }
        String e2 = e2();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        Activity activity = null;
        if (listViewModel != 0) {
            str = listViewModel.getTrackPath();
        } else {
            str = null;
        }
        TrackCallerEntry trackCallerEntry = new TrackCallerEntry(e2, str, null, null, g2("2006002"), 12, null);
        int itemId = menuItem.getItemId();
        if (itemId == R$id.action_select) {
            fn0.c(null, null, null, null, null, "2", null, null, null, 991);
            D3();
        } else if (itemId == R$id.action_cancel) {
            exitSelectionMode();
        } else if (itemId == R$id.action_select_all) {
            if (a4()) {
                ListViewModel<Data, TViewData> listViewModel2 = this.k0;
                if (listViewModel2 != 0) {
                    listViewModel2.unselectAll();
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                ListViewModel<Data, TViewData> listViewModel3 = this.k0;
                if (listViewModel3 != 0) {
                    listViewModel3.selectAll();
                    Unit unit2 = Unit.INSTANCE;
                }
                z4 = true;
            }
            this.T0 = z4;
        } else if (itemId == R$id.action_create_memories) {
            ListViewModel<Data, TViewData> listViewModel4 = this.k0;
            if (listViewModel4 != 0) {
                aVar = listViewModel4.getModel();
            } else {
                aVar = null;
            }
            if (aVar instanceof dh0) {
                dh0 = (dh0) aVar;
            } else {
                dh0 = null;
            }
            if (dh0 != null) {
                kg8.c("AlbumFragment", 3, i0.INSTANCE);
                fe0 fe0 = new fe0();
                Intrinsics.checkNotNullParameter(dh0, "albumModel");
                fe0.d = dh0;
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
                BaseActivity baseActivity = (BaseActivity) activity2;
                Intrinsics.checkNotNullParameter(baseActivity, "activity");
                fe0.e = new WeakReference<>(baseActivity);
                fe0.d(getLifecycle());
                fe0.f8198a = trackCallerEntry;
                jxc.f(17, fe0.a(), null, 12);
            }
        } else if (itemId == R$id.action_add_to_album) {
            ListViewModel<Data, TViewData> listViewModel5 = this.k0;
            if (!(listViewModel5 == 0 || (model = listViewModel5.getModel()) == null)) {
                String dirName = model.getDirName();
                if (!model.getCoverItems().isEmpty()) {
                    num = Integer.valueOf(((qlc) model.getCoverItems().get(0)).r);
                } else {
                    num = null;
                }
                yw4 yw4 = new yw4();
                yw4.e(this);
                Intrinsics.checkNotNullParameter(dirName, "targetAlbumName");
                yw4.e = dirName;
                yw4.g = num;
                yw4.f8198a = trackCallerEntry;
                jxc.f(24, yw4.a(), null, 12);
            }
        } else if (itemId == R$id.action_set_album_cover) {
            de0 de0 = this.V0;
            if (de0 != null) {
                if (de0.c.L()) {
                    COUIPopupListWindow cOUIPopupListWindow = de0.f;
                    if (cOUIPopupListWindow != null) {
                        cOUIPopupListWindow.setSubMenuClickListener(new zd0(0, de0, cOUIPopupListWindow));
                    }
                } else {
                    de0.b();
                }
            }
        } else if (itemId == R$id.action_rename_album) {
            Y4(this.I0, trackCallerEntry);
        } else if (itemId == R$id.action_filter) {
            this.u1 = true;
            sf0 F4 = F4();
            COUIPopupListWindow cOUIPopupListWindow2 = F4.d;
            if (cOUIPopupListWindow2 == null || !cOUIPopupListWindow2.isShowing()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                COUIPopupListWindow cOUIPopupListWindow3 = F4.d;
                if (cOUIPopupListWindow3 != null) {
                    cOUIPopupListWindow3.dismiss();
                }
            } else {
                Activity activity3 = F4.f9883a;
                if (activity3 != null) {
                    if (activity3.isFinishing() || activity3.isDestroyed()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        activity = activity3;
                    }
                    if (activity != null) {
                        F4.f9883a = activity;
                        F4.c();
                        COUIPopupListWindow cOUIPopupListWindow4 = F4.d;
                        if (cOUIPopupListWindow4 != null && cOUIPopupListWindow4.isShowing()) {
                            z4 = true;
                        }
                        if (z4) {
                            COUIPopupListWindow cOUIPopupListWindow5 = F4.d;
                            if (cOUIPopupListWindow5 != null) {
                                cOUIPopupListWindow5.refresh();
                            }
                        } else {
                            COUIPopupListWindow cOUIPopupListWindow6 = F4.d;
                            if (cOUIPopupListWindow6 != null) {
                                cOUIPopupListWindow6.show(F4.b);
                            }
                        }
                    }
                }
            }
        } else if (itemId == R$id.action_sort) {
            COUIPopupListWindow cOUIPopupListWindow7 = this.E0;
            if (cOUIPopupListWindow7 != null) {
                cOUIPopupListWindow7.setSubMenuClickListener(new AdapterView.OnItemClickListener(cOUIPopupListWindow7) { // from class: com.oplus.aiunit.vision.xk1
                    public final /* synthetic */ COUIPopupListWindow b;

                    {
                        this.b = r2;
                    }

                    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0023, code lost:
                        if (r3 != 5) goto L_0x0031;
                     */
                    @Override // android.widget.AdapterView.OnItemClickListener
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final void onItemClick(android.widget.AdapterView r11, android.view.View r12, int r13, long r14) {
                        /*
                            r10 = this;
                            int r2 = com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.R1
                            java.lang.String r2 = "this$0"
                            com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r3 = com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.this
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                            java.lang.String r2 = "$this_apply"
                            com.coui.appcompat.poplist.COUIPopupListWindow r0 = r10.b
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
                            com.oplus.aiunit.vision.gh0 r2 = r3.U0
                            if (r2 == 0) goto L_0x0065
                            java.util.List<java.lang.Integer> r3 = com.oplus.aiunit.vision.fh0.f4130a
                            int r3 = r2.e
                            r4 = 1
                            r5 = 2
                            if (r13 == 0) goto L_0x002d
                            if (r13 == r4) goto L_0x0028
                            if (r13 == r5) goto L_0x0022
                            goto L_0x0026
                        L_0x0022:
                            r4 = 5
                            if (r3 == r4) goto L_0x0026
                            goto L_0x0031
                        L_0x0026:
                            r4 = 6
                            goto L_0x0031
                        L_0x0028:
                            r4 = 4
                            if (r3 != r4) goto L_0x0031
                            r4 = 3
                            goto L_0x0031
                        L_0x002d:
                            if (r3 != r5) goto L_0x0030
                            goto L_0x0031
                        L_0x0030:
                            r4 = r5
                        L_0x0031:
                            com.oplus.gallery.business_lib.viewmodel.AlbumViewModel r1 = r2.c
                            boolean r2 = r1.isPositiveOrderFromSetting()
                            com.oplus.gallery.framework.abilities.data.model.a r3 = r1.getModel()
                            boolean r5 = r3 instanceof com.oplus.aiunit.vision.dh0
                            if (r5 == 0) goto L_0x0042
                            com.oplus.aiunit.vision.dh0 r3 = (com.oplus.aiunit.vision.dh0) r3
                            goto L_0x0043
                        L_0x0042:
                            r3 = 0
                        L_0x0043:
                            if (r3 == 0) goto L_0x0065
                            kotlinx.coroutines.CoroutineScope r5 = androidx.lifecycle.ViewModelKt.getViewModelScope(r1)
                            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()
                            r7 = 0
                            com.oplus.gallery.business_lib.viewmodel.a r8 = new com.oplus.gallery.business_lib.viewmodel.a
                            r9 = 0
                            r10 = r8
                            r11 = r3
                            r12 = r4
                            r13 = r2
                            r14 = r1
                            r15 = r9
                            r10.<init>(r11, r12, r13, r14, r15)
                            r1 = 2
                            r2 = 0
                            r10 = r5
                            r11 = r6
                            r12 = r7
                            r13 = r8
                            r14 = r1
                            r15 = r2
                            kotlinx.coroutines.BuildersKt.launch$default(r10, r11, r12, r13, r14, r15)
                        L_0x0065:
                            r0.dismiss()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xk1.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
                    }
                });
            }
        } else if (!(itemId != R$id.action_album_hide_on_time_line_page || (albumViewData = this.I0) == null || (menuItem2 = this.O1) == null)) {
            if (menuItem2.isChecked()) {
                om0 om0 = new om0();
                om0.d = Integer.valueOf(albumViewData.getAlbumId());
                om0.f8198a = trackCallerEntry;
                jxc.f(55, om0.a(), new Function2<String, Map<String, ? extends Object>, Unit>(this) { // from class: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.j0
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, Map<String, ? extends Object> map) {
                        invoke(str2, map);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str2, Map<String, ? extends Object> map) {
                        Intrinsics.checkNotNullParameter(str2, "p0");
                        BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) this.receiver;
                        int i2 = BaseAlbumFragment.R1;
                        baseAlbumFragment.getClass();
                        if (Intrinsics.areEqual("result_success", str2)) {
                            AlbumViewData albumViewData2 = baseAlbumFragment.I0;
                            BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(baseAlbumFragment), Dispatchers.getMain(), CoroutineStart.DEFAULT, new yl1(baseAlbumFragment, albumViewData2 != null ? yg0.a(albumViewData2.getAlbumId()) : false, null));
                        }
                        kg8.c("AlbumFragment", 3, new zl1(str2, map));
                    }
                }, 8);
            } else {
                qg0 qg0 = new qg0();
                qg0.d = Integer.valueOf(albumViewData.getAlbumId());
                qg0.f8198a = trackCallerEntry;
                jxc.f(54, qg0.a(), new Function2<String, Map<String, ? extends Object>, Unit>(this) { // from class: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.k0
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, Map<String, ? extends Object> map) {
                        invoke(str2, map);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str2, Map<String, ? extends Object> map) {
                        Intrinsics.checkNotNullParameter(str2, "p0");
                        BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) this.receiver;
                        int i2 = BaseAlbumFragment.R1;
                        baseAlbumFragment.getClass();
                        if (Intrinsics.areEqual("result_success", str2)) {
                            AlbumViewData albumViewData2 = baseAlbumFragment.I0;
                            BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(baseAlbumFragment), Dispatchers.getMain(), CoroutineStart.DEFAULT, new ul1(baseAlbumFragment, albumViewData2 != null ? yg0.a(albumViewData2.getAlbumId()) : false, null));
                        }
                        kg8.c("AlbumFragment", 3, new vl1(str2, map));
                    }
                }, 8);
            }
        }
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        ViewGroup viewGroup;
        super.onPause();
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.removeOnItemTouchListener(this.o1);
        }
        View view = getView();
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        TemplateFragment.M2(viewGroup, this.Y0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0069, code lost:
        if (r1 == null) goto L_0x006b;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onResume() {
        /*
            r5 = this;
            super.onResume()
            boolean r0 = r5.D0
            if (r0 == 0) goto L_0x000e
            r5.R1()
            r5.Q1()
            goto L_0x0018
        L_0x000e:
            r5.t()
            com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController r0 = r5.d
            com.oplus.gallery.foundation.ui.systembar.SystemBarController r0 = r0.f14017a
            r0.a()
        L_0x0018:
            boolean r0 = r5.K4()
            if (r0 == 0) goto L_0x0027
            androidx.recyclerview.widget.RecyclerView r0 = r5.j0
            if (r0 == 0) goto L_0x0027
            com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$synergyItemTouchListener$1 r1 = r5.o1
            r0.addOnItemTouchListener(r1)
        L_0x0027:
            java.util.ArrayList r0 = r5.Y0
            com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.r3(r0)
            boolean r0 = r5.z3()
            if (r0 == 0) goto L_0x0073
            boolean r0 = r5.h1
            if (r0 != 0) goto L_0x0073
            com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment$a r0 = r5.T
            if (r0 == 0) goto L_0x0070
            com.oplus.gallery.basebiz.uikit.AlbumViewData r1 = r5.I0
            if (r1 == 0) goto L_0x0043
            int r1 = r1.getTotalCount()
            goto L_0x0044
        L_0x0043:
            r1 = 0
        L_0x0044:
            if (r1 != 0) goto L_0x004d
            boolean r2 = r5.N3()
            if (r2 != 0) goto L_0x004d
            goto L_0x006b
        L_0x004d:
            android.content.Context r2 = r5.getContext()
            if (r2 == 0) goto L_0x0068
            android.content.res.Resources r2 = r2.getResources()
            if (r2 == 0) goto L_0x0068
            int r3 = com.oplus.gallery.basebiz.R$plurals.common_item_count
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r1 = r2.getQuantityString(r3, r1, r4)
            goto L_0x0069
        L_0x0068:
            r1 = 0
        L_0x0069:
            if (r1 != 0) goto L_0x006d
        L_0x006b:
            java.lang.String r1 = ""
        L_0x006d:
            r0.setSubtitle(r1)
        L_0x0070:
            r0 = 1
            r5.h1 = r0
        L_0x0073:
            boolean r0 = r5.n0
            if (r0 == 0) goto L_0x007a
            r5.B4()
        L_0x007a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment.onResume():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        super.onStatusBarClicked();
        this.Q0 = false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        COUIPopupListWindow cOUIPopupListWindow = this.E0;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.aiunit.vision.cae
    public final void q0(Animation animation, int i2) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(animation, "animation");
        kg8.c("AlbumFragment", 3, new f0(this));
        w4(false);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public boolean q2() {
        boolean z2;
        boolean z3;
        if (!super.q2()) {
            return false;
        }
        if (Z3()) {
            if (4 == this.Z0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && hma.k(Z2()) && N3() && O3().L() == 0) {
                return false;
            }
        }
        COUIPopupListWindow cOUIPopupListWindow = F4().d;
        if (cOUIPopupListWindow == null || !cOUIPopupListWindow.isShowing()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            return true;
        }
        COUIPopupListWindow cOUIPopupListWindow2 = F4().d;
        if (cOUIPopupListWindow2 == null) {
            return false;
        }
        cOUIPopupListWindow2.dismiss();
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void r4() {
        setHasOptionsMenu(true);
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.L0();
        }
        TemplateFragment.a aVar2 = this.T;
        if (aVar2 != null) {
            aVar2.h(this.n0);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void s4() {
        if (PerformanceLevelUtils.b() == PerformanceLevelUtils.PerformanceLevel.LOWER) {
            View view = getView();
            if (view != null) {
                view.post(new im7(this, 5));
                return;
            }
            return;
        }
        w4(false);
    }

    @Override // com.oplus.aiunit.vision.ria
    public final void w0(int i2) {
        PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.B1.getValue();
        if (photoPageTransitionManager != null) {
            photoPageTransitionManager.e.c(i2);
        }
        if (i2 != -1) {
            BaseListAdapter<vbb> O3 = O3();
            if (i2 != -1) {
                RecyclerView.LayoutManager layoutManager = O3.k;
                if (layoutManager != null) {
                    layoutManager.scrollToPosition(O3.F() + i2);
                    return;
                }
                return;
            }
            O3.getClass();
        }
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void x1() {
        qu5 qu5 = this.f1;
        if (qu5 != null) {
            qu5.g();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void x3() {
        BottomMenuHelper bottomMenuHelper;
        super.x3();
        if (this.K0 != null) {
            bottomMenuHelper = E4();
        } else {
            bottomMenuHelper = null;
        }
        if (bottomMenuHelper != null) {
            bottomMenuHelper.k(Q2());
        }
        k3(R2());
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.p1;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.d(sidePaneState, f2);
        }
    }
}
