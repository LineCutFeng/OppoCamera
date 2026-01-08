package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.oplus.aiunit.vision.amk;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.cbb;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.hja;
import com.oplus.aiunit.vision.hof;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kf8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kpi;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.mk2;
import com.oplus.aiunit.vision.n4c;
import com.oplus.aiunit.vision.ov1;
import com.oplus.aiunit.vision.pv1;
import com.oplus.aiunit.vision.qv1;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.t8i;
import com.oplus.aiunit.vision.u8i;
import com.oplus.aiunit.vision.uj2;
import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$dimen;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.DefaultFooter;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.DefaultHeader;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout;
import com.oplus.gallery.sharedalbumpage.model.SharedAlbumSingleLiveData;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumDividerDecoration;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumLoadingView;
import com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListItemAnimator;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseSharedAlbumTabListFragment.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u0002*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u00062\b\u0012\u0004\u0012\u00028\u00010\u00072\u00020\bB\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment;", "TData", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel;", "VM", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Lcom/oplus/aiunit/vision/cbb;", "Lcom/oplus/aiunit/vision/hja;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseSharedAlbumTabListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSharedAlbumTabListFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,559:1\n1#2:560\n36#3:561\n*S KotlinDebug\n*F\n+ 1 BaseSharedAlbumTabListFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment\n*L\n461#1:561\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BaseSharedAlbumTabListFragment<TData, TViewData extends uln, VM extends BaseSharedAlbumListViewModel<TData, TViewData>> extends BaseFragment implements cbb<TViewData>, hja {
    public static final /* synthetic */ int T = 0;
    public BaseListAdapter<TViewData> D;
    public jlb E;
    public FrameLayout F;
    public SharedAlbumLoadingView G;
    public PullLayout H;
    public FrameLayout O;
    public RecyclerView P;
    public VM Q;
    public final Lazy C = LazyKt.lazy(new g(this));
    public int R = 100;
    public final Lazy S = LazyKt.lazy(a.INSTANCE);

    /* compiled from: BaseSharedAlbumTabListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<t8i> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final t8i invoke() {
            return new t8i();
        }
    }

    /* compiled from: BaseSharedAlbumTabListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b implements cbb<TViewData> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseSharedAlbumTabListFragment<TData, TViewData, VM> f15419a;

        public b(BaseSharedAlbumTabListFragment<TData, TViewData, VM> baseSharedAlbumTabListFragment) {
            this.f15419a = baseSharedAlbumTabListFragment;
        }

        @Override // com.oplus.aiunit.vision.cbb
        public final void o(int i, int i2, View view, uln uln) {
            if (bc3.a()) {
                this.f15419a.o(i, i2, view, uln);
            }
        }
    }

    /* compiled from: BaseSharedAlbumTabListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<List<? extends TViewData>, Unit> {
        final /* synthetic */ BaseSharedAlbumTabListFragment<TData, TViewData, VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseSharedAlbumTabListFragment<TData, TViewData, VM> baseSharedAlbumTabListFragment) {
            super(1);
            this.this$0 = baseSharedAlbumTabListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke((List) ((List) obj));
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends TViewData> list) {
            List<? extends TViewData> emptyList = list == null ? CollectionsKt.emptyList() : list;
            BaseListAdapter<TViewData> baseListAdapter = this.this$0.D;
            boolean z = true;
            if (baseListAdapter != null) {
                baseListAdapter.R(emptyList, true);
                if (baseListAdapter.L() != emptyList.size()) {
                    baseListAdapter.T(emptyList.size());
                    baseListAdapter.notifyDataSetChanged();
                }
            }
            PullLayout pullLayout = this.this$0.H;
            if (pullLayout != null) {
                pullLayout.b();
            }
            List<? extends TViewData> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                z = false;
            }
            if (z) {
                this.this$0.W2();
            } else {
                this.this$0.N2();
            }
            this.this$0.T2();
        }
    }

    /* compiled from: BaseSharedAlbumTabListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ BaseSharedAlbumTabListFragment<TData, TViewData, VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseSharedAlbumTabListFragment<TData, TViewData, VM> baseSharedAlbumTabListFragment) {
            super(1);
            this.this$0 = baseSharedAlbumTabListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            if (num != null && num.intValue() == -99999) {
                this.this$0.Z2();
            } else {
                this.this$0.X2();
            }
            PullLayout pullLayout = this.this$0.H;
            if (pullLayout != null) {
                pullLayout.b();
            }
        }
    }

    /* compiled from: BaseSharedAlbumTabListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<List<? extends TViewData>, Unit> {
        final /* synthetic */ BaseSharedAlbumTabListFragment<TData, TViewData, VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseSharedAlbumTabListFragment<TData, TViewData, VM> baseSharedAlbumTabListFragment) {
            super(1);
            this.this$0 = baseSharedAlbumTabListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke((List) ((List) obj));
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends TViewData> list) {
            BaseListAdapter<TViewData> baseListAdapter = this.this$0.D;
            if (baseListAdapter != null) {
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                baseListAdapter.R(list, true);
            }
        }
    }

    /* compiled from: BaseSharedAlbumTabListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ BaseSharedAlbumTabListFragment<TData, TViewData, VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseSharedAlbumTabListFragment<TData, TViewData, VM> baseSharedAlbumTabListFragment) {
            super(1);
            this.this$0 = baseSharedAlbumTabListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            BaseSharedAlbumTabListFragment<TData, TViewData, VM> baseSharedAlbumTabListFragment = this.this$0;
            if (baseSharedAlbumTabListFragment.R == 103 && z) {
                baseSharedAlbumTabListFragment.U2();
            }
        }
    }

    /* compiled from: BaseSharedAlbumTabListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<COUIEmptyStateView> {
        final /* synthetic */ BaseSharedAlbumTabListFragment<TData, TViewData, VM> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(BaseSharedAlbumTabListFragment<TData, TViewData, VM> baseSharedAlbumTabListFragment) {
            super(0);
            this.this$0 = baseSharedAlbumTabListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIEmptyStateView invoke() {
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            return new COUIEmptyStateView(requireContext, null, 0, 0, 14, null);
        }
    }

    /* compiled from: BaseSharedAlbumTabListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class h implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15420a;

        public h(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15420a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15420a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15420a;
        }

        public final int hashCode() {
            return this.f15420a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15420a.invoke(obj);
        }
    }

    private final COUIEmptyStateView K2() {
        return (COUIEmptyStateView) this.C.getValue();
    }

    @Override // com.oplus.aiunit.vision.hja
    public final boolean A1(View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "v");
        VM vm = this.Q;
        if (vm == null || !vm.f15451a) {
            z = false;
        } else {
            z = true;
        }
        if (!(!z) || !((t8i) this.S.getValue()).A1(view)) {
            return false;
        }
        return true;
    }

    public final void G2() {
        boolean z;
        FrameLayout frameLayout = this.F;
        boolean z2 = false;
        if (frameLayout != null) {
            if (frameLayout.indexOfChild(K2()) != -1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            K2().bringToFront();
        } else {
            FrameLayout frameLayout2 = this.F;
            if (frameLayout2 != null) {
                frameLayout2.addView(K2(), new ViewGroup.LayoutParams(-1, -1));
            }
        }
        K2().playAnimation();
    }

    public void H2() {
        RecyclerView.ItemDecoration itemDecoration;
        RecyclerView recyclerView;
        SharedAlbumDividerDecoration sharedAlbumDividerDecoration;
        jlb jlb = this.E;
        if (jlb instanceof l99) {
            Intrinsics.checkNotNull(jlb, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.bean.GridLayoutDetail");
            itemDecoration = new GridItemGapDecoration((l99) jlb);
        } else {
            if (jlb != null) {
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                sharedAlbumDividerDecoration = new SharedAlbumDividerDecoration(requireContext);
            } else {
                sharedAlbumDividerDecoration = null;
            }
            itemDecoration = sharedAlbumDividerDecoration;
        }
        if (itemDecoration != null && (recyclerView = this.P) != null) {
            recyclerView.addItemDecoration(itemDecoration);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment$addItemDecoration$1$1$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ BaseSharedAlbumTabListFragment<TData, TViewData, VM> f15418a;

                {
                    this.f15418a = r1;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    int i;
                    Intrinsics.checkNotNullParameter(rect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(recyclerView2, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                    if (adapter != null) {
                        i = adapter.getItemCount();
                    } else {
                        i = 0;
                    }
                    if (i <= 0 || childAdapterPosition != i - 1) {
                        rect.bottom = 0;
                    } else {
                        rect.bottom = this.f15418a.i1(true);
                    }
                }
            });
        }
    }

    public void I2() {
        U2();
    }

    public abstract List<dbb<TViewData>> J2();

    public LinearLayoutManager L2(RecyclerView recyclerView, Context context, jlb jlb) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        if (jlb instanceof l99) {
            return new GalleryGridLayoutManager(recyclerView, (l99) jlb);
        }
        return new COUILinearLayoutManager(context);
    }

    public final void M2() {
        SharedAlbumLoadingView sharedAlbumLoadingView = this.G;
        if (sharedAlbumLoadingView != null) {
            sharedAlbumLoadingView.setVisibility(8);
        }
    }

    public final void N2() {
        PullLayout pullLayout = this.H;
        if (pullLayout != null) {
            pullLayout.setVisibility(0);
        }
        this.R = 100;
        FrameLayout frameLayout = this.F;
        if (frameLayout != null) {
            frameLayout.removeView(K2());
        }
    }

    public abstract jlb O2();

    public void P2(COUIEmptyStateView cOUIEmptyStateView) {
        Intrinsics.checkNotNullParameter(cOUIEmptyStateView, "emptyView");
        cOUIEmptyStateView.setAnimRes(R$raw.base_empty_view_no_group);
        String string = getString(R$string.shared_album_no_album);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        cOUIEmptyStateView.setTitleText(string);
        String string2 = getString(R$string.shared_album_timeline_empty_summary);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        cOUIEmptyStateView.setSubtitleText(string2);
        String string3 = getString(com.oplus.gallery.basebiz.R$string.base_create_local_album);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        cOUIEmptyStateView.setActionText(string3);
        cOUIEmptyStateView.setOnButtonClickListener(new amk(this, 7));
    }

    public abstract VM Q2();

    public void R2() {
        U2();
    }

    public final void S2(int i) {
        Object obj;
        Object obj2;
        if (i == 103) {
            Intent intent = new Intent();
            try {
                Result.Companion companion = Result.Companion;
                intent.setAction("android.settings.WIFI_SETTINGS");
                startActivity(intent);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                n4c.b(r0, new StringBuilder("jumpToWifiSetting fail: "), "BaseSharedAlbumListFragment", null);
                try {
                    intent.setAction("android.settings.WIRELESS_SETTINGS");
                    startActivity(intent);
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj2);
                if (r5 != null) {
                    n4c.b(r5, new StringBuilder("jumpToWifiSetting fail: "), "BaseSharedAlbumListFragment", null);
                    return;
                }
                return;
            }
            return;
        }
        U2();
    }

    public final void U2() {
        Boolean bool;
        boolean z;
        VM vm = this.Q;
        if (vm != null && !vm.f15451a) {
            if (NetworkMonitor.d) {
                vm.I();
                return;
            }
            BaseListAdapter<TViewData> baseListAdapter = this.D;
            if (baseListAdapter != null) {
                if (baseListAdapter.getItemCount() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                kim.g(R$string.shared_album_no_network_load_failed);
            } else {
                Y2();
            }
            PullLayout pullLayout = this.H;
            if (pullLayout != null) {
                pullLayout.post(new kf8(pullLayout, 6));
            }
        }
    }

    public final void V2() {
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        boolean z;
        l99 l99;
        l99 l992;
        float[] fArr;
        RecyclerView recyclerView = this.P;
        RecyclerView recyclerView2 = null;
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
            jlb O2 = O2();
            jlb jlb = this.E;
            if (jlb != null) {
                jlb.c = O2.c;
                jlb.h = O2.h;
                if (jlb instanceof l99) {
                    l99 = (l99) jlb;
                } else {
                    l99 = null;
                }
                if (l99 != null) {
                    if (O2 instanceof l99) {
                        l992 = (l99) O2;
                    } else {
                        l992 = null;
                    }
                    if (l992 != null) {
                        fArr = l992.i;
                    } else {
                        fArr = null;
                    }
                    l99.i = fArr;
                }
            }
            RecyclerView recyclerView3 = this.P;
            if (recyclerView3 != null) {
                if (recyclerView3.getItemDecorationCount() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    recyclerView2 = recyclerView3;
                }
                if (recyclerView2 != null) {
                    for (int itemDecorationCount = recyclerView2.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                        recyclerView2.removeItemDecoration(recyclerView2.getItemDecorationAt(itemDecorationCount));
                    }
                }
            }
            H2();
            gridLayoutManager.setSpanCount(O2.c);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        BaseListAdapter<TViewData> baseListAdapter;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.Q = Q2();
        this.F = (FrameLayout) view.findViewById(R$id.base_fragment_shared_album_root);
        this.G = (SharedAlbumLoadingView) view.findViewById(R$id.loadingView);
        this.H = (PullLayout) view.findViewById(R$id.bounce_layout);
        this.O = (FrameLayout) view.findViewById(R$id.pull_down_refresh_root);
        this.P = (RecyclerView) view.findViewById(R$id.recycler_view);
        jlb O2 = O2();
        this.E = O2;
        FrameLayout.LayoutParams layoutParams2 = null;
        if (O2 != null) {
            baseListAdapter = new BaseListAdapter<>(O2, new ov1(this));
        } else {
            baseListAdapter = null;
        }
        this.D = baseListAdapter;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.default_height);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(com.oplus.gallery.foundation.ui.R$dimen.pull_refresh_head_top_padding);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.oplus.gallery.foundation.ui.R$dimen.pull_refresh_head_bottom_padding);
        int i = dimensionPixelSize + dimensionPixelOffset;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.default_footer_loading_height);
        int i2 = dimensionPixelSize2 + dimensionPixelOffset;
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(com.oplus.gallery.foundation.ui.R$dimen.pull_refresh_down_fragment_max_drag_distance);
        PullLayout pullLayout = this.H;
        if (pullLayout != null) {
            View childAt = pullLayout.getChildAt(0);
            pullLayout.l = this;
            pullLayout.m = childAt;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            DefaultHeader defaultHeader = new DefaultHeader(requireContext);
            FrameLayout frameLayout = this.O;
            pullLayout.t = defaultHeader;
            defaultHeader.setParent(frameLayout);
            if (pullLayout.r) {
                defaultHeader.setCanTranslation(false);
            }
            defaultHeader.setOutlineProvider(new u8i(pullLayout, defaultHeader));
            defaultHeader.setClipToOutline(true);
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            DefaultFooter defaultFooter = new DefaultFooter(requireContext2);
            FrameLayout frameLayout2 = this.O;
            pullLayout.w = defaultFooter;
            pullLayout.setIsFooter(true);
            defaultFooter.setParent(frameLayout2);
            if (pullLayout.r) {
                defaultFooter.setCanTranslation(false);
            }
            pullLayout.setEventForwardingHelper(new s58());
            pullLayout.setPullCallBack(new pv1(this));
            pullLayout.setHeaderDragDistanceThreshold(dimensionPixelSize + dimensionPixelOffset2 + dimensionPixelOffset);
            pullLayout.setFooterDragDistanceThreshold(dimensionPixelSize2 + dimensionPixelOffset2 + dimensionPixelOffset);
            pullLayout.setMaxDragDistance(dimensionPixelOffset3);
        }
        FrameLayout frameLayout3 = this.O;
        if (frameLayout3 != null) {
            layoutParams = frameLayout3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        }
        if (layoutParams2 != null) {
            layoutParams2.topMargin = -i;
            layoutParams2.bottomMargin = -i2;
        }
        BaseListAdapter<TViewData> baseListAdapter2 = this.D;
        if (!(baseListAdapter2 == null || (recyclerView = this.P) == null)) {
            recyclerView.setMotionEventSplittingEnabled(false);
            jlb jlb = this.E;
            if (jlb != null) {
                Context context = recyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                recyclerView.setLayoutManager(L2(recyclerView, context, jlb));
            }
            H2();
            recyclerView.setAdapter(baseListAdapter2);
            BaseListItemAnimator baseListItemAnimator = new BaseListItemAnimator();
            baseListItemAnimator.b(new qv1(baseListAdapter2));
            recyclerView.setItemAnimator(baseListItemAnimator);
        }
        BaseListAdapter<TViewData> baseListAdapter3 = this.D;
        if (baseListAdapter3 != null) {
            baseListAdapter3.n = new b(this);
        }
        I2();
        VM vm = this.Q;
        if (vm != null) {
            LiveData liveData = vm.d;
            if (liveData != null) {
                liveData.observe(this, new h(new c(this)));
            }
            MutableLiveData<Integer> mutableLiveData = vm.f;
            if (mutableLiveData != null) {
                mutableLiveData.observe(this, new h(new d(this)));
            }
            LiveData liveData2 = vm.e;
            if (liveData2 != null) {
                liveData2.observe(this, new h(new e(this)));
            }
            SharedAlbumSingleLiveData<Boolean> sharedAlbumSingleLiveData = vm.g;
            if (sharedAlbumSingleLiveData != null) {
                sharedAlbumSingleLiveData.observe(this, new h(new f(this)));
            }
        }
    }

    public final void W2() {
        P2(K2());
        PullLayout pullLayout = this.H;
        if (pullLayout != null) {
            pullLayout.setVisibility(8);
        }
        this.R = 101;
        G2();
    }

    public final void X2() {
        if (this.R != 102) {
            COUIEmptyStateView K2 = K2();
            Intrinsics.checkNotNullParameter(K2, "emptyView");
            K2.setAnimRes(R$raw.base_empty_view_loading);
            String string = getString(R$string.shared_album_service_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            K2.setTitleText(string);
            String string2 = getString(R$string.shared_album_sync_retry);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            K2.setActionText(string2);
            K2.setOnButtonClickListener(new uj2(this, 4));
            PullLayout pullLayout = this.H;
            if (pullLayout != null) {
                pullLayout.setVisibility(8);
            }
            this.R = 102;
            G2();
            return;
        }
        kim.g(R$string.shared_album_service_error);
    }

    public final void Y2() {
        M2();
        if (this.R != 103) {
            COUIEmptyStateView K2 = K2();
            Intrinsics.checkNotNullParameter(K2, "emptyView");
            K2.setAnimRes(R$raw.base_empty_view_network);
            String string = getString(com.oplus.gallery.basebiz.R$string.base_sync_download_toast_disconnect);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            K2.setTitleText(string);
            String string2 = getString(com.oplus.gallery.basebiz.R$string.base_permission_setting);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            K2.setActionText(string2);
            K2.setOnButtonClickListener(new hof(this, 4));
            PullLayout pullLayout = this.H;
            if (pullLayout != null) {
                pullLayout.setVisibility(8);
            }
            this.R = 103;
            G2();
            return;
        }
        kim.g(R$string.shared_album_no_network_load_failed);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public int Z1() {
        return R$layout.base_fragment_shared_album_tab_list;
    }

    public final void Z2() {
        if (this.R != 104) {
            COUIEmptyStateView K2 = K2();
            Intrinsics.checkNotNullParameter(K2, "emptyView");
            K2.setAnimRes(R$raw.base_empty_view_network);
            String string = getString(R$string.shared_album_network_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            K2.setTitleText(string);
            String string2 = getString(R$string.shared_album_sync_retry);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            K2.setActionText(string2);
            K2.setOnButtonClickListener(new mk2(this, 2));
            PullLayout pullLayout = this.H;
            if (pullLayout != null) {
                pullLayout.setVisibility(8);
            }
            this.R = 104;
            G2();
            return;
        }
        kim.g(R$string.shared_album_network_error);
    }

    @Override // com.oplus.aiunit.vision.hja
    public final boolean p1(View view) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(view, "v");
        VM vm = this.Q;
        if (vm != null && !vm.f15451a) {
            if (vm.F()) {
                z2 = ((kpi) vm.b.getValue()).a();
            } else {
                z2 = true;
            }
            if (!z2) {
                z = true;
                if (z || !((t8i) this.S.getValue()).p1(view)) {
                    return false;
                }
                return true;
            }
        }
        z = false;
        if (z) {
        }
        return false;
    }

    public void T2() {
    }

    @Override // com.oplus.aiunit.vision.cbb
    public void o(int i, int i2, View view, uln uln) {
    }
}
