package com.oplus.gallery.sharepage.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.a71;
import com.oplus.aiunit.vision.bak;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cce;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.dce;
import com.oplus.aiunit.vision.eak;
import com.oplus.aiunit.vision.ece;
import com.oplus.aiunit.vision.et;
import com.oplus.aiunit.vision.fak;
import com.oplus.aiunit.vision.fce;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gak;
import com.oplus.aiunit.vision.hak;
import com.oplus.aiunit.vision.iak;
import com.oplus.aiunit.vision.jak;
import com.oplus.aiunit.vision.jbk;
import com.oplus.aiunit.vision.jce;
import com.oplus.aiunit.vision.k6k;
import com.oplus.aiunit.vision.kak;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kpj;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.lak;
import com.oplus.aiunit.vision.mak;
import com.oplus.aiunit.vision.mj5;
import com.oplus.aiunit.vision.nak;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.oak;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pak;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.q72;
import com.oplus.aiunit.vision.qak;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rak;
import com.oplus.aiunit.vision.rpj;
import com.oplus.aiunit.vision.rs;
import com.oplus.aiunit.vision.sak;
import com.oplus.aiunit.vision.swi;
import com.oplus.aiunit.vision.tak;
import com.oplus.aiunit.vision.tj5;
import com.oplus.aiunit.vision.uak;
import com.oplus.aiunit.vision.vak;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.wak;
import com.oplus.aiunit.vision.yd8;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.gallery.sharepage.GalleryShareInnerActivity;
import com.oplus.gallery.sharepage.R$dimen;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.moreshare.AllItemPanelFragment;
import com.oplus.gallery.sharepage.moreshare.MoreShareDialogFragment;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.gallery.sharepage.widget.HorizontalDirectShareRecyclerViewAdapter;
import com.oplus.gallery.sharepage.widget.HorizontalScrollPageAdapter;
import com.oplus.gallery.sharepage.widget.RoundLinearLayout;
import com.oplus.gallery.sharepage.widget.ShareAppRecycleAdapter;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import com.oplus.gallery.sharepage.widget.ShareScrollView;
import com.oplus.shortcuts.ShortcutLoader;
import com.oplus.shortcuts.chooser.DisplayResolveInfo;
import com.oplus.shortcuts.chooser.TargetInfo;
import com.support.grid.R$integer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShareViewBinding.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/sharepage/view/ShareViewBinding;", "Lcom/oplus/gallery/sharepage/view/IViewBinding;", "Lcom/oplus/aiunit/vision/rs;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareViewBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareViewBinding.kt\ncom/oplus/gallery/sharepage/view/ShareViewBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,1533:1\n329#2,4:1534\n329#2,4:1538\n329#2,4:1542\n40#2:1546\n56#2:1547\n329#2,4:1548\n329#2,4:1552\n329#2,4:1556\n329#2,4:1560\n329#2,4:1564\n283#2,2:1602\n262#2,2:1604\n262#2,2:1606\n260#2:1609\n262#2,2:1611\n84#2:1613\n39#3:1568\n69#3,16:1569\n31#3:1585\n69#3,16:1586\n1#4:1608\n51#5:1610\n*S KotlinDebug\n*F\n+ 1 ShareViewBinding.kt\ncom/oplus/gallery/sharepage/view/ShareViewBinding\n*L\n659#1:1534,4\n675#1:1538,4\n681#1:1542,4\n688#1:1546\n688#1:1547\n701#1:1548,4\n724#1:1552,4\n736#1:1556,4\n745#1:1560,4\n754#1:1564,4\n799#1:1602,2\n830#1:1604,2\n832#1:1606,2\n1264#1:1609\n1359#1:1611,2\n1416#1:1613\n779#1:1568\n779#1:1569,16\n782#1:1585\n782#1:1586,16\n1328#1:1610\n*E\n"})
/* loaded from: classes10.dex */
public final class ShareViewBinding implements IViewBinding, rs {
    public HorizontalDirectShareRecyclerViewAdapter A;
    public TextView B;
    public FrameLayout C;
    public View D;
    public boolean E;
    public boolean F;
    public final Lazy Q;
    public ArrayList S;
    public ShareInnerViewModel T;
    public ViewPager2 V;
    public COUIPageIndicator W;
    public HorizontalScrollPageAdapter X;
    public final ShareViewBinding$onPageChangeListener$1 Y;

    /* renamed from: a  reason: collision with root package name */
    public final View f15482a;
    public final LifecycleCoroutineScope b;
    public jbk b0;
    public ConstraintLayout d0;
    public View e;
    public COUIToolTips e0;
    public RoundLinearLayout f;
    public TextView g;
    public COUIPopupListWindow g0;
    public TextView h;
    public q72 h0;
    public TextView i;
    public final ShareViewBinding$actionCloseSystemDialogReceiver$1 i0;
    public kpj j;
    public ShareScrollView k;
    public ShareGalleryRecyclerView l;
    public ShareGalleryAdapter m;
    public mj5 n;
    public final Lazy q;
    public SendByOShareFragment r;
    public SendByNearbyShare s;
    public Space t;
    public RecyclerView u;
    public ShareAppRecycleAdapter v;
    public boolean w;
    public kwi y;
    public RecyclerView z;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final Lazy o = LazyKt.lazy(h.INSTANCE);
    public final Lazy p = LazyKt.lazy(new c(this));
    public final ArrayList x = new ArrayList();
    public final Lazy G = LazyKt.lazy(new d(this));
    public final Lazy H = LazyKt.lazy(new g(this));
    public final Lazy O = LazyKt.lazy(new f(this));
    public final Lazy P = LazyKt.lazy(new l(this));
    public final Lazy R = LazyKt.lazy(new m(this));
    public final Lazy U = LazyKt.lazy(j.INSTANCE);
    public final Lazy Z = LazyKt.lazy(new o(this));
    public boolean a0 = true;
    public final Lazy c0 = LazyKt.lazy(e.INSTANCE);
    public final yd8 f0 = new yd8(this, 4);

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15483a;

        static {
            int[] iArr = new int[ShareUtils.OShareShowType.values().length];
            try {
                iArr[ShareUtils.OShareShowType.SHOW_WITH_OLD_UI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShareUtils.OShareShowType.SHOW_WITH_NEW_UI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15483a = iArr;
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((Boolean) this.this$0.p.getValue()).booleanValue() && ps7.n() && !((Boolean) ShareUtils.h.getValue()).booleanValue());
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(a71.b(this.this$0.f15482a.getContext()));
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (csd.b(37)) {
                i = this.this$0.f15482a.getContext().getResources().getDimensionPixelSize(R$dimen.app_resolver_icon_new_height);
            } else {
                i = this.this$0.f15482a.getContext().getResources().getDimensionPixelSize(R$dimen.app_resolver_icon_old_height);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Float> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f15482a.getContext().getResources().getDimension(R$dimen.main_resolver_share_item_label_text_size));
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.f15482a.getContext().getResources().getColor(R$color.common_resolve_dialog_item_textcolor));
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<ShareUtils.OShareShowType> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ShareUtils.OShareShowType invoke() {
            return ShareUtils.e();
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ int $position;
        final /* synthetic */ ResolveInfo $resolveInfo;
        final /* synthetic */ View $view;
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ShareViewBinding shareViewBinding, ResolveInfo resolveInfo, BaseActivity baseActivity, int i, View view) {
            super(1);
            this.this$0 = shareViewBinding;
            this.$resolveInfo = resolveInfo;
            this.$activity = baseActivity;
            this.$position = i;
            this.$view = view;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            if (set != null) {
                ShareViewBinding shareViewBinding = this.this$0;
                ResolveInfo resolveInfo = this.$resolveInfo;
                BaseActivity baseActivity = this.$activity;
                int i = this.$position;
                View view = this.$view;
                shareViewBinding.getClass();
                HashMap hashMap = k6k.b;
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (!hashMap.containsKey(activityInfo != null ? activityInfo.packageName : null)) {
                    ShareInnerViewModel shareInnerViewModel = shareViewBinding.T;
                    if (shareInnerViewModel != null) {
                        shareInnerViewModel.e0(baseActivity, i, resolveInfo, set);
                    }
                } else if (view != null) {
                    shareViewBinding.g0 = et.a(baseActivity, resolveInfo, view, new bak(resolveInfo, shareViewBinding, baseActivity, set));
                }
            }
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class k implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15488a;

        public k(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15488a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15488a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15488a;
        }

        public final int hashCode() {
            return this.f15488a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15488a.invoke(obj);
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Integer> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.f15482a.getContext().getResources().getDimensionPixelSize(R$dimen.share_app_recycle_item_margin_top));
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (csd.b(37)) {
                i = this.this$0.f15482a.getContext().getResources().getDimensionPixelSize(R$dimen.share_page_view_pager_height_new);
            } else {
                i = this.this$0.f15482a.getContext().getResources().getDimensionPixelSize(R$dimen.share_page_view_pager_height_old);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Integer> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (csd.b(37)) {
                i = this.this$0.f15482a.getContext().getResources().getDimensionPixelSize(R$dimen.share_page_view_pager_land_height_new);
            } else {
                i = this.this$0.f15482a.getContext().getResources().getDimensionPixelSize(R$dimen.share_page_view_pager_land_height_old);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ShareViewBinding this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(ShareViewBinding shareViewBinding) {
            super(0);
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(37) && !((Boolean) this.this$0.U.getValue()).booleanValue());
        }
    }

    public ShareViewBinding(View view, LifecycleCoroutineScope lifecycleCoroutineScope) {
        ShareScrollView shareScrollView;
        int i2;
        this.f15482a = view;
        this.b = lifecycleCoroutineScope;
        Lazy lazy = LazyKt.lazy(new b(this));
        this.q = lazy;
        Lazy lazy2 = LazyKt.lazy(new n(this));
        this.Q = lazy2;
        ShareViewBinding$onPageChangeListener$1 shareViewBinding$onPageChangeListener$1 = new ShareViewBinding$onPageChangeListener$1(this);
        this.Y = shareViewBinding$onPageChangeListener$1;
        RoundLinearLayout roundLinearLayout = (RoundLinearLayout) view.findViewById(R$id.share_content);
        this.f = roundLinearLayout;
        View view2 = null;
        if (roundLinearLayout != null) {
            shareScrollView = (ShareScrollView) roundLinearLayout.findViewById(R$id.scroll_view);
        } else {
            shareScrollView = null;
        }
        this.k = shareScrollView;
        this.i = (TextView) view.findViewById(R$id.tv_security_share_title);
        this.h = (TextView) view.findViewById(R$id.tv_title);
        this.g = (TextView) view.findViewById(R$id.iv_cancel);
        this.l = (ShareGalleryRecyclerView) view.findViewById(R$id.resolver_gallery_view);
        this.u = (RecyclerView) view.findViewById(R$id.apps_recyclerView);
        this.z = (RecyclerView) view.findViewById(R$id.direct_share_recyclerview);
        this.B = (TextView) view.findViewById(R$id.direct_share_no_data_tv);
        this.C = (FrameLayout) view.findViewById(R$id.direct_share_fl);
        this.D = view.findViewById(R$id.direct_share_divider);
        this.V = (ViewPager2) view.findViewById(R$id.apps_viewpager);
        this.W = (COUIPageIndicator) view.findViewById(R$id.resolver_dot_view);
        ViewPager2 viewPager2 = this.V;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(shareViewBinding$onPageChangeListener$1);
        }
        ViewPager2 viewPager22 = this.V;
        view2 = viewPager22 != null ? viewPager22.getChildAt(0) : view2;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        ((RecyclerView) view2).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.oplus.gallery.sharepage.view.ShareViewBinding$initView$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i3) {
                boolean z;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i3);
                if (i3 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ShareViewBinding.this.w = z;
            }
        });
        Space space = (Space) view.findViewById(R$id.share_space_view);
        this.t = space;
        if (space != null) {
            if (f()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            space.setVisibility(i2);
        }
        if (!f()) {
            FrameLayout frameLayout = this.C;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            RecyclerView recyclerView = this.u;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            ViewPager2 viewPager23 = this.V;
            if (viewPager23 != null) {
                viewPager23.setVisibility(0);
            }
            COUIPageIndicator cOUIPageIndicator = this.W;
            if (cOUIPageIndicator != null) {
                cOUIPageIndicator.setVisibility(0);
            }
        }
        if (this.X == null) {
            HorizontalScrollPageAdapter horizontalScrollPageAdapter = new HorizontalScrollPageAdapter();
            this.X = horizontalScrollPageAdapter;
            Intrinsics.checkNotNullParameter(this, "actionListener");
            horizontalScrollPageAdapter.c = this;
            ViewPager2 viewPager24 = this.V;
            if (viewPager24 != null) {
                viewPager24.setAdapter(this.X);
            }
            if (((Boolean) lazy.getValue()).booleanValue()) {
                HorizontalScrollPageAdapter horizontalScrollPageAdapter2 = this.X;
                if (horizontalScrollPageAdapter2 != null) {
                    horizontalScrollPageAdapter2.e = 1;
                }
                ViewPager2 viewPager25 = this.V;
                if (viewPager25 != null) {
                    ViewGroup.LayoutParams layoutParams = viewPager25.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = ((Number) lazy2.getValue()).intValue();
                        viewPager25.setLayoutParams(layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
            }
        }
        RecyclerView recyclerView2 = this.u;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
            Context context = recyclerView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ShareAppRecycleAdapter shareAppRecycleAdapter = new ShareAppRecycleAdapter(context, this);
            this.v = shareAppRecycleAdapter;
            recyclerView2.setAdapter(shareAppRecycleAdapter);
            recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.oplus.gallery.sharepage.view.ShareViewBinding$initRecyclerAdapter$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView3, int i3) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ShareViewBinding.this.w = z;
                }
            });
        }
        RecyclerView recyclerView3 = this.z;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext(), 0, false));
            Context context2 = recyclerView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter = new HorizontalDirectShareRecyclerViewAdapter(context2, this);
            this.A = horizontalDirectShareRecyclerViewAdapter;
            recyclerView3.setAdapter(horizontalDirectShareRecyclerViewAdapter);
            recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.oplus.gallery.sharepage.view.ShareViewBinding$initDirectRecyclerAdapter$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView4, int i3) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ShareViewBinding.this.E = z;
                }
            });
        }
        this.i0 = new ShareViewBinding$actionCloseSystemDialogReceiver$1(this);
    }

    public static final void c(ShareViewBinding shareViewBinding, BaseActivity baseActivity) {
        jce jce;
        OneTouchShareController oneTouchShareController;
        shareViewBinding.a0 = false;
        ShareInnerViewModel shareInnerViewModel = shareViewBinding.T;
        if (!(shareInnerViewModel == null || (jce = shareInnerViewModel.T) == null || (oneTouchShareController = jce.c) == null)) {
            oneTouchShareController.k();
        }
        baseActivity.a0();
    }

    public static void p(View view, boolean z) {
        float f2;
        if (view != null) {
            view.setEnabled(z);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.3f;
            }
            view.setAlpha(f2);
        }
    }

    public static void r(Context context, boolean z) {
        BaseActivity baseActivity;
        Window window = null;
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            window = baseActivity.getWindow();
        }
        if (window != null) {
            SystemBarController systemBarController = new SystemBarController(window);
            if (z) {
                systemBarController.t();
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 4);
                return;
            }
            SystemBarController.Impl impl = systemBarController.b;
            SystemBarController systemBarController2 = SystemBarController.this;
            qol.a(impl, systemBarController2.f14020a, "showStatusBar");
            Window window2 = systemBarController2.f14020a;
            if (window2 != null) {
                UILog.b(systemBarController2.c, "showStatusBar. ");
                WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window2, window2.getDecorView());
                if (insetsController != null) {
                    insetsController.show(WindowInsetsCompat.Type.statusBars());
                }
            }
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & -5);
        }
    }

    @Override // com.oplus.aiunit.vision.rs
    public final void C(int i2) {
        GalleryShareInnerActivity galleryShareInnerActivity;
        HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter;
        TargetInfo E;
        ShareInnerViewModel shareInnerViewModel;
        if (!this.E) {
            Context context = this.f15482a.getContext();
            Set<fue> set = null;
            if (context instanceof GalleryShareInnerActivity) {
                galleryShareInnerActivity = (GalleryShareInnerActivity) context;
            } else {
                galleryShareInnerActivity = null;
            }
            if (galleryShareInnerActivity != null && (horizontalDirectShareRecyclerViewAdapter = this.A) != null && (E = horizontalDirectShareRecyclerViewAdapter.E(i2)) != null) {
                ShareInnerViewModel shareInnerViewModel2 = this.T;
                if (shareInnerViewModel2 != null) {
                    set = shareInnerViewModel2.getSelectedItems();
                }
                kg8.b("ShareViewBinding", 3, "onItemClickDirect position " + i2 + ", targetInfo: " + E + ", selectedItems " + set);
                if (set != null && (shareInnerViewModel = this.T) != null) {
                    shareInnerViewModel.d0(galleryShareInnerActivity, i2, E, set);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rs
    public final void H1() {
        swi Y;
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null && (Y = shareInnerViewModel.Y()) != null) {
            Y.a(false);
        }
    }

    @Override // com.oplus.aiunit.vision.rs
    public final void b(int i2, View view) {
        BaseActivity baseActivity;
        ResolveInfo resolveInfo;
        if (!this.w && this.x.size() > 0) {
            View view2 = this.f15482a;
            Context context = view2.getContext();
            String str = null;
            if (context instanceof BaseActivity) {
                baseActivity = (BaseActivity) context;
            } else {
                baseActivity = null;
            }
            if (baseActivity != null) {
                if (!f()) {
                    HorizontalScrollPageAdapter horizontalScrollPageAdapter = this.X;
                    if (horizontalScrollPageAdapter == null || (resolveInfo = horizontalScrollPageAdapter.b) == null) {
                        return;
                    }
                } else {
                    ShareAppRecycleAdapter shareAppRecycleAdapter = this.v;
                    if (shareAppRecycleAdapter != null) {
                        if (i2 >= shareAppRecycleAdapter.getItemCount() || i2 < 0) {
                            resolveInfo = null;
                        } else {
                            resolveInfo = (ResolveInfo) shareAppRecycleAdapter.e.get(i2);
                        }
                        if (resolveInfo == null) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null) {
                    str = activityInfo.packageName;
                }
                if (Intrinsics.areEqual(view2.getContext().getString(R$string.base_more), str)) {
                    MoreShareDialogFragment moreShareDialogFragment = new MoreShareDialogFragment();
                    moreShareDialogFragment.setMainPanelFragment(new AllItemPanelFragment());
                    moreShareDialogFragment.setIsShowInMaxHeight(true);
                    moreShareDialogFragment.show(baseActivity.getSupportFragmentManager(), "bottomSheet");
                    return;
                }
                ShareInnerViewModel shareInnerViewModel = this.T;
                if (shareInnerViewModel != null) {
                    shareInnerViewModel.X(baseActivity, new i(this, resolveInfo, baseActivity, i2, view));
                }
            }
        }
    }

    public final boolean d(Activity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return true;
        }
        return false;
    }

    public final void e(BaseActivity baseActivity) {
        jce jce;
        OShareServiceManager oShareServiceManager;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null && (jce = shareInnerViewModel.T) != null) {
            SendByOShareFragment sendByOShareFragment = this.r;
            if (sendByOShareFragment != null) {
                oShareServiceManager = sendByOShareFragment.F;
            } else {
                oShareServiceManager = null;
            }
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            if (!((Boolean) jce.d.getValue()).booleanValue()) {
                kg8.H("OneTouchShareViewModel", 3, cce.INSTANCE);
                return;
            }
            if (jce.c == null) {
                kg8.c("OneTouchShareViewModel", 3, new dce(oShareServiceManager));
                OneTouchShareController oneTouchShareController = new OneTouchShareController(baseActivity, baseActivity, jce.b, oShareServiceManager, new ece(jce));
                jce.c = oneTouchShareController;
                oneTouchShareController.i = 2;
                oneTouchShareController.d();
            }
            kg8.c("OneTouchShareViewModel", 3, new fce(jce));
            Set<fue> selectedItems = jce.f5837a.getSelectedItems();
            OneTouchShareController oneTouchShareController2 = jce.c;
            if (oneTouchShareController2 != null) {
                oneTouchShareController2.j(selectedItems);
            }
        }
    }

    public final boolean f() {
        return ((Boolean) this.Z.getValue()).booleanValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (com.oplus.aiunit.vision.q72.c() == true) goto L_0x000d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(android.content.Context r3) {
        /*
            r2 = this;
            com.oplus.aiunit.vision.q72 r0 = r2.h0
            if (r0 == 0) goto L_0x000c
            boolean r0 = com.oplus.aiunit.vision.q72.c()
            r1 = 1
            if (r0 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r1 == 0) goto L_0x0022
            com.oplus.gallery.sharepage.widget.RoundLinearLayout r0 = r2.f
            if (r0 == 0) goto L_0x0022
            android.view.View r2 = r2.f15482a
            android.content.Context r2 = r2.getContext()
            int r1 = com.support.appcompat.R$color.coui_color_background_elevatedWithCard
            int r2 = androidx.core.content.ContextCompat.getColor(r2, r1)
            r0.setBackgroundColor(r2)
        L_0x0022:
            boolean r2 = r3 instanceof com.oplus.gallery.basebiz.uikit.activity.BaseActivity
            if (r2 == 0) goto L_0x0029
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r3 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r3
            goto L_0x002a
        L_0x0029:
            r3 = 0
        L_0x002a:
            if (r3 == 0) goto L_0x002f
            r3.onBackPressed()
        L_0x002f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.view.ShareViewBinding.g(android.content.Context):void");
    }

    public final void h(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null) {
            shareInnerViewModel.getActiveInfoLiveData().observe(baseActivity, new k(new oak(this)));
            shareInnerViewModel.y.observe(baseActivity, new k(new pak(this)));
            shareInnerViewModel.f0.observe(baseActivity, new k(new qak(this)));
            shareInnerViewModel.Y().b.observe(baseActivity, new k(new rak(this, baseActivity, shareInnerViewModel)));
            ((tj5) shareInnerViewModel.A.getValue()).g.observe(baseActivity, new k(new sak(this)));
            shareInnerViewModel.w.observe(baseActivity, new k(new tak(baseActivity)));
            shareInnerViewModel.x.observe(baseActivity, new k(new uak(this, baseActivity)));
            shareInnerViewModel.Y().d.observe(baseActivity, new k(new vak(this)));
            shareInnerViewModel.T.e.observe(baseActivity, new k(new wak(this, baseActivity)));
            shareInnerViewModel.U.observe(baseActivity, new k(new mak(this, baseActivity)));
            shareInnerViewModel.X.observe(baseActivity, new k(new nak(baseActivity, this)));
        }
        ShareInnerViewModel shareInnerViewModel2 = this.T;
        if (shareInnerViewModel2 != null) {
            shareInnerViewModel2.B.observe(baseActivity, new k(new jak(this)));
            shareInnerViewModel2.C.observe(baseActivity, new k(new kak(this, baseActivity)));
            shareInnerViewModel2.D.observe(baseActivity, new k(new lak(shareInnerViewModel2, this)));
        }
        ShareInnerViewModel shareInnerViewModel3 = this.T;
        if (shareInnerViewModel3 != null) {
            rpj rpj = shareInnerViewModel3.S;
            rpj.h.observe(baseActivity, new k(new eak(this)));
            rpj.i.observe(baseActivity, new k(new fak(this)));
            rpj.k.observe(baseActivity, new k(new gak(this)));
            rpj.l.observe(baseActivity, new k(new hak(this)));
            rpj.m.observe(baseActivity, new k(new iak(this)));
        }
    }

    @MainThread
    public final void i(ShortcutLoader.Result result, Intent intent) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        kg8.b("ShareViewBinding", 3, "onShortcutsLoaded: ");
        Space space = this.t;
        if (space != null) {
            space.setVisibility(8);
        }
        boolean z4 = true;
        this.F = true;
        Unit unit = null;
        if (result != null) {
            HashMap hashMap = this.d;
            Map map = result.directShareShortcutInfoCache;
            Intrinsics.checkNotNullExpressionValue(map, "directShareShortcutInfoCache");
            hashMap.putAll(map);
            HashMap hashMap2 = this.c;
            Map map2 = result.directShareAppTargetCache;
            Intrinsics.checkNotNullExpressionValue(map2, "directShareAppTargetCache");
            hashMap2.putAll(map2);
            StringBuilder sb = new StringBuilder("onShortcutsLoaded: directShareDataEmpty:");
            ShortcutLoader.ShortcutResultInfo[] shortcutResultInfoArr = result.shortcutsByApp;
            Intrinsics.checkNotNullExpressionValue(shortcutResultInfoArr, "shortcutsByApp");
            if (shortcutResultInfoArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            kg8.b("ShareViewBinding", 3, sb.toString());
            j();
            ShortcutLoader.ShortcutResultInfo[] shortcutResultInfoArr2 = result.shortcutsByApp;
            Intrinsics.checkNotNullExpressionValue(shortcutResultInfoArr2, "shortcutsByApp");
            if (shortcutResultInfoArr2.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            k(z2);
            ShortcutLoader.ShortcutResultInfo[] shortcutResultInfoArr3 = result.shortcutsByApp;
            Intrinsics.checkNotNullExpressionValue(shortcutResultInfoArr3, "shortcutsByApp");
            if (shortcutResultInfoArr3.length == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                p(this.z, false);
                return;
            }
            p(this.z, true);
            kg8.b("ShareViewBinding", 3, "onShortcutsLoaded result " + result + ", shortCutInfo: " + result.shortcutsByApp);
            ShortcutLoader.ShortcutResultInfo[] shortcutResultInfoArr4 = result.shortcutsByApp;
            Intrinsics.checkNotNullExpressionValue(shortcutResultInfoArr4, "shortcutsByApp");
            for (ShortcutLoader.ShortcutResultInfo shortcutResultInfo : shortcutResultInfoArr4) {
                HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter = this.A;
                if (horizontalDirectShareRecyclerViewAdapter != null) {
                    DisplayResolveInfo displayResolveInfo = shortcutResultInfo.appTarget;
                    List list = shortcutResultInfo.shortcuts;
                    if (result.isFromAppPredictor) {
                        i2 = 3;
                    } else {
                        i2 = 2;
                    }
                    horizontalDirectShareRecyclerViewAdapter.C(intent, displayResolveInfo, list, i2, this.d, this.c);
                }
            }
            HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter2 = this.A;
            if (horizontalDirectShareRecyclerViewAdapter2 != null) {
                horizontalDirectShareRecyclerViewAdapter2.D(intent);
                unit = Unit.INSTANCE;
            }
            z4 = z2;
        }
        if (unit == null) {
            kg8.b("ShareViewBinding", 3, "onShortcutsLoaded: result is empty");
            j();
            k(z4);
        }
    }

    public final void j() {
        kwi kwi;
        ShareAppRecycleAdapter shareAppRecycleAdapter;
        int i2;
        List list;
        StringBuilder sb = new StringBuilder("refreshAppRecycleUi: regionCn:");
        sb.append(((Boolean) this.U.getValue()).booleanValue());
        sb.append("****");
        ArrayList arrayList = this.x;
        sb.append(arrayList.size());
        kg8.b("ShareViewBinding", 3, sb.toString());
        if (!f()) {
            FrameLayout frameLayout = this.C;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            RecyclerView recyclerView = this.u;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            ViewPager2 viewPager2 = this.V;
            if (viewPager2 != null) {
                viewPager2.setVisibility(0);
            }
            COUIPageIndicator cOUIPageIndicator = this.W;
            if (cOUIPageIndicator != null) {
                cOUIPageIndicator.setVisibility(0);
            }
        } else {
            FrameLayout frameLayout2 = this.C;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            RecyclerView recyclerView2 = this.u;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            ViewPager2 viewPager22 = this.V;
            if (viewPager22 != null) {
                viewPager22.setVisibility(8);
            }
            COUIPageIndicator cOUIPageIndicator2 = this.W;
            if (cOUIPageIndicator2 != null) {
                cOUIPageIndicator2.setVisibility(8);
            }
        }
        if (arrayList.size() > 0 && (kwi = this.y) != null) {
            boolean f2 = f();
            Intent intent = kwi.f6500a;
            if (!f2) {
                HorizontalScrollPageAdapter horizontalScrollPageAdapter = this.X;
                if (horizontalScrollPageAdapter != null) {
                    horizontalScrollPageAdapter.h = intent;
                    ArrayList arrayList2 = this.S;
                    if (arrayList2 != null) {
                        list = CollectionsKt.toList(arrayList2);
                    } else {
                        list = null;
                    }
                    kwi a2 = kwi.a(kwi, arrayList, null, list, 13);
                    Intrinsics.checkNotNullParameter(a2, "data");
                    horizontalScrollPageAdapter.g = a2;
                    horizontalScrollPageAdapter.z(a2.b);
                }
                HorizontalScrollPageAdapter horizontalScrollPageAdapter2 = this.X;
                if (horizontalScrollPageAdapter2 != null) {
                    i2 = horizontalScrollPageAdapter2.getItemCount();
                } else {
                    i2 = 0;
                }
                COUIPageIndicator cOUIPageIndicator3 = this.W;
                if (cOUIPageIndicator3 == null) {
                    return;
                }
                if (i2 > 1) {
                    cOUIPageIndicator3.setDotsCount(i2);
                    cOUIPageIndicator3.setVisibility(0);
                    return;
                }
                cOUIPageIndicator3.setVisibility(8);
            } else if (intent != null && (shareAppRecycleAdapter = this.v) != null) {
                Intrinsics.checkNotNullParameter(arrayList, "appDataList");
                Intrinsics.checkNotNullParameter(intent, "shareIntent");
                ArrayList arrayList3 = shareAppRecycleAdapter.e;
                arrayList3.clear();
                shareAppRecycleAdapter.f = intent;
                arrayList3.addAll(arrayList);
                shareAppRecycleAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void k(boolean z) {
        kg8.b("ShareViewBinding", 3, "refreshDirectShareUi: regionCn:" + ((Boolean) this.U.getValue()).booleanValue() + " showDirectShare " + f());
        if (f()) {
            FrameLayout frameLayout = this.C;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            if (!z) {
                RecyclerView recyclerView = this.z;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                View view = this.D;
                if (view != null) {
                    view.setVisibility(0);
                }
                TextView textView = this.B;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
            RecyclerView recyclerView2 = this.z;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
            View view2 = this.D;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            TextView textView2 = this.B;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.C;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
    }

    public final void l(Context context, AppUiResponder.b bVar) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        RoundLinearLayout roundLinearLayout;
        CoordinatorLayout.LayoutParams layoutParams2 = null;
        if (!COUIPanelMultiWindowUtils.isSmallScreen(context, null)) {
            i2 = (int) COUIResponsiveUtils.calculateWidth((float) bVar.f14055a.f14056a.intValue(), (float) bVar.b.f14056a.intValue(), context.getResources().getInteger(R$integer.grid_guide_column_bottom_sheet_dialog), 0, 0, context);
        } else {
            i2 = -1;
        }
        RoundLinearLayout roundLinearLayout2 = this.f;
        if (roundLinearLayout2 != null) {
            layoutParams = roundLinearLayout2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        }
        if (layoutParams2 != null && i2 != ((ViewGroup.MarginLayoutParams) layoutParams2).width && (roundLinearLayout = this.f) != null) {
            ViewGroup.LayoutParams layoutParams3 = roundLinearLayout.getLayoutParams();
            if (layoutParams3 != null) {
                CoordinatorLayout.LayoutParams layoutParams4 = (CoordinatorLayout.LayoutParams) layoutParams3;
                ((ViewGroup.MarginLayoutParams) layoutParams4).width = i2;
                roundLinearLayout.setLayoutParams(layoutParams4);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        }
    }

    public final void m(Context context, AppUiResponder.b bVar) {
        Integer num;
        int i2;
        HorizontalScrollPageAdapter horizontalScrollPageAdapter;
        if (!((Boolean) this.q.getValue()).booleanValue()) {
            HorizontalScrollPageAdapter horizontalScrollPageAdapter2 = this.X;
            Integer num2 = null;
            if (horizontalScrollPageAdapter2 != null) {
                num = Integer.valueOf(horizontalScrollPageAdapter2.e * horizontalScrollPageAdapter2.f);
            } else {
                num = null;
            }
            boolean m2 = ogj.m(context);
            Lazy lazy = this.R;
            if (m2 && bVar.i.f14056a.booleanValue() && bVar.c.f14056a.intValue() < 360) {
                ViewPager2 viewPager2 = this.V;
                if (viewPager2 != null) {
                    ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = ((Number) lazy.getValue()).intValue();
                        viewPager2.setLayoutParams(layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                HorizontalScrollPageAdapter horizontalScrollPageAdapter3 = this.X;
                if (horizontalScrollPageAdapter3 != null) {
                    horizontalScrollPageAdapter3.e = 2;
                    horizontalScrollPageAdapter3.f = 3;
                }
            } else if (ogj.k(context)) {
                ViewPager2 viewPager22 = this.V;
                if (viewPager22 != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewPager22.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = ((Number) lazy.getValue()).intValue();
                        viewPager22.setLayoutParams(layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                HorizontalScrollPageAdapter horizontalScrollPageAdapter4 = this.X;
                if (horizontalScrollPageAdapter4 != null) {
                    horizontalScrollPageAdapter4.e = 2;
                    horizontalScrollPageAdapter4.f = 4;
                }
            } else if (bVar.e.f14056a.intValue() == 2 || bVar.i.f14056a.booleanValue()) {
                ViewPager2 viewPager23 = this.V;
                if (viewPager23 != null) {
                    ViewGroup.LayoutParams layoutParams3 = viewPager23.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.height = ((Number) this.Q.getValue()).intValue();
                        viewPager23.setLayoutParams(layoutParams3);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                HorizontalScrollPageAdapter horizontalScrollPageAdapter5 = this.X;
                if (horizontalScrollPageAdapter5 != null) {
                    horizontalScrollPageAdapter5.e = 1;
                    horizontalScrollPageAdapter5.f = 4;
                }
            } else {
                ViewPager2 viewPager24 = this.V;
                if (viewPager24 != null) {
                    ViewGroup.LayoutParams layoutParams4 = viewPager24.getLayoutParams();
                    if (layoutParams4 != null) {
                        layoutParams4.height = ((Number) lazy.getValue()).intValue();
                        viewPager24.setLayoutParams(layoutParams4);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                HorizontalScrollPageAdapter horizontalScrollPageAdapter6 = this.X;
                if (horizontalScrollPageAdapter6 != null) {
                    horizontalScrollPageAdapter6.e = 2;
                    horizontalScrollPageAdapter6.f = 4;
                }
            }
            HorizontalScrollPageAdapter horizontalScrollPageAdapter7 = this.X;
            if (horizontalScrollPageAdapter7 != null) {
                num2 = Integer.valueOf(horizontalScrollPageAdapter7.e * horizontalScrollPageAdapter7.f);
            }
            if (!Intrinsics.areEqual(num, num2) && (horizontalScrollPageAdapter = this.X) != null) {
                horizontalScrollPageAdapter.notifyDataSetChanged();
            }
            HorizontalScrollPageAdapter horizontalScrollPageAdapter8 = this.X;
            if (horizontalScrollPageAdapter8 != null) {
                i2 = horizontalScrollPageAdapter8.getItemCount();
            } else {
                i2 = 0;
            }
            COUIPageIndicator cOUIPageIndicator = this.W;
            if (cOUIPageIndicator == null) {
                return;
            }
            if (i2 > 1) {
                cOUIPageIndicator.setDotsCount(i2);
                cOUIPageIndicator.setVisibility(0);
                return;
            }
            cOUIPageIndicator.setVisibility(8);
        }
    }

    public final void n(boolean z) {
        p(this.u, z);
        p(this.V, z);
        p(this.W, z);
        SendByOShareFragment sendByOShareFragment = this.r;
        if (sendByOShareFragment != null) {
            sendByOShareFragment.K2(z);
        }
        SendByNearbyShare sendByNearbyShare = this.s;
        if (sendByNearbyShare != null) {
            sendByNearbyShare.setTouchable(z);
        }
    }

    @Override // com.oplus.gallery.sharepage.view.IViewBinding
    public final void o(BaseActivity baseActivity, AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        boolean b2 = bVar.f14055a.b();
        AppUiResponder.c<Boolean> cVar = bVar.i;
        if (b2 || cVar.b()) {
            kg8.b("ShareViewBinding", 3, "onAppUiStateChanged: uiConfig:isInMultiWindow:" + cVar);
            l(baseActivity, bVar);
            m(baseActivity, bVar);
            ShareInnerViewModel shareInnerViewModel = this.T;
            boolean z = false;
            if (shareInnerViewModel != null) {
                Intrinsics.checkNotNullParameter(bVar, "uiConfig");
                if (shareInnerViewModel.H) {
                    int i2 = GalleryShareDialog.B;
                    if (GalleryShareDialog.a.b(bVar)) {
                        z = true;
                    }
                }
            }
            r(baseActivity, z);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null) {
            shareInnerViewModel.onCreate();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        vnb vnb;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null) {
            shareInnerViewModel.onDestroy();
        }
        ViewPager2 viewPager2 = this.V;
        if (viewPager2 != null) {
            viewPager2.unregisterOnPageChangeCallback(this.Y);
        }
        View view = this.e;
        if (view != null) {
            view.setOnTouchListener(null);
        }
        nf2 nf2 = nf2.f7573a;
        Context context = this.f15482a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        nf2.getClass();
        nf2.i(context, this.i0);
        kpj kpj = this.j;
        if (kpj != null) {
            kpj.b = null;
            if (!kpj.a()) {
                kpj = null;
            }
            if (!(kpj == null || (vnb = kpj.z) == null)) {
                vnb.b();
                Unit unit = Unit.INSTANCE;
            }
        }
        COUIToolTips cOUIToolTips = this.e0;
        if (cOUIToolTips != null) {
            if (!cOUIToolTips.isShowing()) {
                cOUIToolTips = null;
            }
            if (cOUIToolTips != null) {
                cOUIToolTips.dismissImmediately();
            }
        }
        ConstraintLayout constraintLayout = this.d0;
        if (constraintLayout != null) {
            constraintLayout.removeCallbacks(this.f0);
        }
        COUIPopupListWindow cOUIPopupListWindow = this.g0;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        this.v = null;
        RecyclerView recyclerView2 = this.z;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(null);
        }
        this.A = null;
        ViewPager2 viewPager22 = this.V;
        if (viewPager22 != null) {
            viewPager22.setAdapter(null);
        }
        HorizontalScrollPageAdapter horizontalScrollPageAdapter = this.X;
        if (horizontalScrollPageAdapter != null) {
            horizontalScrollPageAdapter.c = null;
        }
        this.X = null;
        this.r = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        jce jce;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null) {
            shareInnerViewModel.onPause();
        }
        ShareInnerViewModel shareInnerViewModel2 = this.T;
        if (shareInnerViewModel2 != null && (jce = shareInnerViewModel2.T) != null) {
            Lifecycle.Event event = Lifecycle.Event.ON_PAUSE;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
            Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
            OneTouchShareController oneTouchShareController = jce.c;
            if (oneTouchShareController != null) {
                oneTouchShareController.onStateChanged(lifecycleOwner, event);
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        jce jce;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null) {
            shareInnerViewModel.onResume();
        }
        ShareInnerViewModel shareInnerViewModel2 = this.T;
        if (shareInnerViewModel2 != null && (jce = shareInnerViewModel2.T) != null) {
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
            Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
            OneTouchShareController oneTouchShareController = jce.c;
            if (oneTouchShareController != null) {
                oneTouchShareController.onStateChanged(lifecycleOwner, event);
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null) {
            shareInnerViewModel.onStart();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        ShareInnerViewModel shareInnerViewModel = this.T;
        if (shareInnerViewModel != null) {
            shareInnerViewModel.onStop();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x01f5  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(android.content.Context r13, com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b r14, android.view.ViewGroup r15) {
        /*
        // Method dump skipped, instructions count: 540
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.view.ShareViewBinding.q(android.content.Context, com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b, android.view.ViewGroup):void");
    }
}
