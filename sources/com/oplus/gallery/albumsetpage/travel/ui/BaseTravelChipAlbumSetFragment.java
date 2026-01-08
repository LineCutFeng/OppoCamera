package com.oplus.gallery.albumsetpage.travel.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.e65;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.ilk;
import com.oplus.aiunit.vision.jda;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.thj;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.zhm;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zu5;
import com.oplus.aiunit.vision.zx1;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import com.oplus.gallery.albumsetpage.travel.viewmodel.TravelAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseTravelChipAlbumSetFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/ui/BaseTravelChipAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseTravelChipAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTravelChipAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/BaseTravelChipAlbumSetFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,330:1\n162#2,8:331\n1#3:339\n*S KotlinDebug\n*F\n+ 1 BaseTravelChipAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/BaseTravelChipAlbumSetFragment\n*L\n200#1:331,8\n*E\n"})
/* loaded from: classes8.dex */
public class BaseTravelChipAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int M0 = 0;
    public ResponsiveUIModel G0;
    public boolean H0;
    public SidePaneWithAlbumAnimation I0;
    public zhm J0;
    public final Lazy K0 = LazyKt.lazy(new a(this));
    public final Lazy L0 = LazyKt.lazy(c.INSTANCE);

    /* compiled from: BaseTravelChipAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ BaseTravelChipAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseTravelChipAlbumSetFragment baseTravelChipAlbumSetFragment) {
            super(0);
            this.this$0 = baseTravelChipAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (ImageView) view.findViewById(R$id.bottomTranslucentView);
            }
            return null;
        }
    }

    /* compiled from: BaseTravelChipAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ BaseTravelChipAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseTravelChipAlbumSetFragment baseTravelChipAlbumSetFragment, SidePaneState sidePaneState) {
            super(0);
            this.this$0 = baseTravelChipAlbumSetFragment;
            this.$newState = sidePaneState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: isResumed:");
            sb.append(this.this$0.isResumed());
            sb.append(" newState=");
            sb.append(this.$newState);
            sb.append(' ');
            BaseTravelChipAlbumSetFragment baseTravelChipAlbumSetFragment = this.this$0;
            int i = BaseTravelChipAlbumSetFragment.M0;
            sb.append(baseTravelChipAlbumSetFragment.X1());
            return sb.toString();
        }
    }

    /* compiled from: BaseTravelChipAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<gnb> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gnb invoke() {
            return new gnb();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        int i;
        RecyclerView.LayoutManager layoutManager2;
        GridLayoutManager gridLayoutManager2;
        RecyclerView.LayoutManager layoutManager3;
        int i2;
        View childAt;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        kg8.c(this.d0, 3, new b(this, sidePaneState));
        if (isResumed() && sidePaneState.isFlat()) {
            hma.d(Z2(), getContext(), this.P);
            RecyclerView recyclerView = this.j0;
            GridLayoutManager gridLayoutManager3 = null;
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
            int i3 = 1;
            if (gridLayoutManager != null) {
                i = gridLayoutManager.getSpanCount();
            } else {
                i = 1;
            }
            Context context = getContext();
            if (context != null) {
                p4(context);
            }
            SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.I0;
            if (sidePaneWithAlbumAnimation != null) {
                RecyclerView recyclerView2 = this.j0;
                if (recyclerView2 != null) {
                    layoutManager2 = recyclerView2.getLayoutManager();
                } else {
                    layoutManager2 = null;
                }
                if (layoutManager2 instanceof GridLayoutManager) {
                    gridLayoutManager2 = (GridLayoutManager) layoutManager2;
                } else {
                    gridLayoutManager2 = null;
                }
                if (gridLayoutManager2 != null) {
                    i3 = gridLayoutManager2.getSpanCount();
                }
                RecyclerView recyclerView3 = this.j0;
                if (recyclerView3 != null) {
                    layoutManager3 = recyclerView3.getLayoutManager();
                } else {
                    layoutManager3 = null;
                }
                if (layoutManager3 instanceof GridLayoutManager) {
                    gridLayoutManager3 = (GridLayoutManager) layoutManager3;
                }
                if (gridLayoutManager3 == null || (childAt = gridLayoutManager3.getChildAt(0)) == null) {
                    i2 = 0;
                } else {
                    i2 = childAt.getWidth();
                }
                sidePaneWithAlbumAnimation.c(new ilk(i, i3, i2, K3().h, hma.f(Z2()), getResources().getDimensionPixelOffset(R$dimen.base_album_fragment_item_view_horizontal_gap), sidePaneState));
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i, int i2, View view, AlbumViewData albumViewData) {
        Fragment fragment;
        MapTravelTabFragment mapTravelTabFragment;
        float f;
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        int i3;
        StyleData style;
        View view2;
        View rootView;
        TravelAlbumSetTabFragment travelAlbumSetTabFragment;
        kg8.c(this.d0, 3, new zx1(albumViewData));
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            qmi.c(recyclerView);
        }
        Fragment parentFragment = getParentFragment();
        TravelAlbumSetTabFragment travelAlbumSetTabFragment2 = null;
        if (parentFragment != null) {
            fragment = parentFragment.getParentFragment();
        } else {
            fragment = null;
        }
        if (fragment instanceof MapTravelTabFragment) {
            mapTravelTabFragment = (MapTravelTabFragment) fragment;
        } else {
            mapTravelTabFragment = null;
        }
        if (mapTravelTabFragment != null) {
            mapTravelTabFragment.w2(getResources().getConfiguration().orientation, getResources().getConfiguration().screenWidthDp, getResources().getConfiguration().screenHeightDp);
        } else {
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 instanceof TravelAlbumSetTabFragment) {
                travelAlbumSetTabFragment = (TravelAlbumSetTabFragment) parentFragment2;
            } else {
                travelAlbumSetTabFragment = null;
            }
            if (travelAlbumSetTabFragment != null) {
                travelAlbumSetTabFragment.w2(getResources().getConfiguration().orientation, getResources().getConfiguration().screenWidthDp, getResources().getConfiguration().screenHeightDp);
            }
        }
        int[] iArr = new int[2];
        if (!(!i2() || (view2 = getView()) == null || (rootView = view2.getRootView()) == null)) {
            rootView.getLocationOnScreen(iArr);
        }
        View H = O3().H(i);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        float f2 = 0.0f;
        if (listViewModel == 0 || (style = listViewModel.getStyle(StyleType.TYPE_THUMB_STYLE)) == null) {
            f = 0.0f;
        } else {
            f = StyleData.getFloat$default(style, StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null);
        }
        Fragment parentFragment3 = getParentFragment();
        if (parentFragment3 instanceof TravelAlbumSetTabFragment) {
            travelAlbumSetTabFragment2 = (TravelAlbumSetTabFragment) parentFragment3;
        }
        if (travelAlbumSetTabFragment2 != null) {
            View view3 = travelAlbumSetTabFragment2.d0;
            if (view3 != null) {
                i3 = view3.getBottom();
            } else {
                i3 = 0;
            }
            f2 = (float) i3;
        }
        if (albumViewData != null && (activity = getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            pkh pkh = new pkh("router://main/travel_detail_fragment");
            int d = e65.d(getActivity());
            Bundle bundle = new Bundle();
            bundle.putParcelable("albumViewData.key", albumViewData);
            if (H != null) {
                s58.L(bundle, new TriggerViewRectGetter(H, iArr, f2, false), f, zln.f(H, 0, 0, true, 3));
            }
            int[] iArr2 = thj.n;
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
            i58.e(supportFragmentManager, null, d, pkh, null, null, bundle, (uaa) activity2, true, iArr2, 0, 537);
        }
    }

    public final boolean G4() {
        if (!hma.j(Z2()) || !hma.g(Z2())) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Context context = getContext();
        if (context != null) {
            p4(context);
        }
    }

    public final boolean I1() {
        TravelAlbumSetTabFragment travelAlbumSetTabFragment;
        boolean z;
        String str = this.d0;
        kg8.b(str, 3, "isBottomImmersiveCurrently");
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof TravelAlbumSetTabFragment) {
            travelAlbumSetTabFragment = (TravelAlbumSetTabFragment) parentFragment;
        } else {
            travelAlbumSetTabFragment = null;
        }
        if (travelAlbumSetTabFragment == null || !((Boolean) travelAlbumSetTabFragment.j0.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.b(str, 3, "isBottomImmersiveCurrently. no map tab.");
            return false;
        }
        RecyclerView recyclerView = this.j0;
        if (recyclerView == null) {
            return false;
        }
        int computeVerticalScrollRange = recyclerView.computeVerticalScrollRange() - (recyclerView.getScrollY() + (recyclerView.computeVerticalScrollExtent() + recyclerView.computeVerticalScrollOffset()));
        StringBuilder a2 = be8.a("isBottomImmersiveCurrently. distanceToListBottom: ", computeVerticalScrollRange, ", recyclerView.paddingBottom: ");
        a2.append(recyclerView.getPaddingBottom());
        kg8.b(str, 3, a2.toString());
        if (computeVerticalScrollRange > recyclerView.getPaddingBottom()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        ResponsiveUIModel responsiveUIModel;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = null;
        if (context != null) {
            responsiveUIModel = new ResponsiveUIModel(context, getResources().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_LARGE);
        } else {
            responsiveUIModel = null;
        }
        this.G0 = responsiveUIModel;
        super.W1(view, bundle);
        fma Z2 = Z2();
        if (Z2 != null) {
            if (!g3()) {
                Z2 = null;
            }
            if (Z2 != null) {
                RecyclerView recyclerView = this.j0;
                if (recyclerView != null) {
                    sidePaneWithAlbumAnimation = new SidePaneWithAlbumAnimation(this, recyclerView);
                }
                this.I0 = sidePaneWithAlbumAnimation;
            }
        }
        RecyclerView recyclerView2 = this.j0;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener(this) { // from class: com.oplus.gallery.albumsetpage.travel.ui.BaseTravelChipAlbumSetFragment$doViewCreated$4

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ BaseTravelChipAlbumSetFragment f13445a;

                {
                    this.f13445a = r1;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView3, int i, int i2) {
                    TravelAlbumSetTabFragment travelAlbumSetTabFragment;
                    boolean I1;
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    super.onScrolled(recyclerView3, i, i2);
                    int i3 = BaseTravelChipAlbumSetFragment.M0;
                    BaseTravelChipAlbumSetFragment baseTravelChipAlbumSetFragment = this.f13445a;
                    kg8.b(baseTravelChipAlbumSetFragment.d0, 3, "checkBottomImmersiveTint");
                    ImageView imageView = (ImageView) baseTravelChipAlbumSetFragment.K0.getValue();
                    if (!(imageView == null || baseTravelChipAlbumSetFragment.H0 == (I1 = baseTravelChipAlbumSetFragment.I1()))) {
                        baseTravelChipAlbumSetFragment.H0 = I1;
                        zhm zhm = baseTravelChipAlbumSetFragment.J0;
                        if (zhm != null) {
                            zhm.g();
                        }
                        Lazy lazy = baseTravelChipAlbumSetFragment.L0;
                        zhm zhm2 = new zhm(imageView, (gnb) lazy.getValue(), true, I1);
                        zhm2.f();
                        baseTravelChipAlbumSetFragment.J0 = zhm2;
                        ((gnb) lazy.getValue()).g(!I1, true);
                    }
                    Fragment parentFragment = baseTravelChipAlbumSetFragment.getParentFragment();
                    if (parentFragment instanceof TravelAlbumSetTabFragment) {
                        travelAlbumSetTabFragment = (TravelAlbumSetTabFragment) parentFragment;
                    } else {
                        travelAlbumSetTabFragment = null;
                    }
                    if (travelAlbumSetTabFragment != null) {
                        int computeVerticalScrollOffset = recyclerView3.computeVerticalScrollOffset();
                        int i4 = TravelAlbumSetTabFragment.m0;
                        StringBuilder sb = new StringBuilder("checkPageImmersiveState mainTabController ");
                        Lazy lazy2 = travelAlbumSetTabFragment.i0;
                        sb.append((jda) lazy2.getValue());
                        kg8.b("TravelAlbumSetTabFragment", 3, sb.toString());
                        jda jda = (jda) lazy2.getValue();
                        if (jda != null) {
                            jda.g(computeVerticalScrollOffset, false, true);
                        }
                    }
                }
            });
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean Y3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.albumsetpage_travel_fragment_normal_album_set;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(TravelAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new yx1(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        zhm zhm = this.J0;
        if (zhm != null) {
            zhm.g();
        }
        Lazy lazy = this.L0;
        ((gnb) lazy.getValue()).c();
        ((gnb) lazy.getValue()).d();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.I0;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.d(sidePaneState, f);
        }
    }
}
