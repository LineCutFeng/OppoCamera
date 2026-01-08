package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.oplus.aiunit.vision.c9e;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dj0;
import com.oplus.aiunit.vision.dm0;
import com.oplus.aiunit.vision.dtj;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.ekb;
import com.oplus.aiunit.vision.huj;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.itj;
import com.oplus.aiunit.vision.j0d;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm0;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.qsj;
import com.oplus.aiunit.vision.r76;
import com.oplus.aiunit.vision.rsj;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionMainAlbumSetTabVM;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionMainAlbumSetTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\b\u0012\u0004\u0012\u00020\u00030\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMainAlbumSetTabFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseListFragment;", "Lcom/oplus/aiunit/vision/wmc;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "", "Lcom/oplus/aiunit/vision/c9e;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionMainAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMainAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMainAlbumSetTabFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,482:1\n147#2,8:483\n1#3:491\n*S KotlinDebug\n*F\n+ 1 SelectionMainAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMainAlbumSetTabFragment\n*L\n131#1:483,8\n*E\n"})
/* loaded from: classes8.dex */
public class SelectionMainAlbumSetTabFragment extends BaseListFragment<wmc, AlbumViewData> implements c9e<AlbumViewData> {
    public static final /* synthetic */ int I0 = 0;
    public SelectInputData C0 = new SelectInputData(0, false, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217727, null);
    public Context D0;
    public dtj E0;
    public huj F0;
    public itj G0;
    public dj0 H0;

    /* compiled from: SelectionMainAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ SelectionMainAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionMainAlbumSetTabFragment selectionMainAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionMainAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("addItemDecoration, isComputingLayout = ");
            RecyclerView recyclerView = this.this$0.j0;
            sb.append(recyclerView != null ? Boolean.valueOf(recyclerView.isComputingLayout()) : null);
            return sb.toString();
        }
    }

    /* compiled from: SelectionMainAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionMainAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionMainAlbumSetTabFragment selectionMainAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionMainAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionMainAlbumSetTabFragment selectionMainAlbumSetTabFragment = this.this$0;
            return Boolean.valueOf(selectionMainAlbumSetTabFragment.Z3() ? selectionMainAlbumSetTabFragment.O3().w : false);
        }
    }

    /* compiled from: SelectionMainAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: SelectionMainAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends n58 {
        public final /* synthetic */ SelectionMainAlbumSetTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionMainAlbumSetTabFragment selectionMainAlbumSetTabFragment) {
            super(selectionMainAlbumSetTabFragment);
            this.b = selectionMainAlbumSetTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            this.b.O1(false);
        }
    }

    /* compiled from: SelectionMainAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13410a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13410a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13410a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13410a;
        }

        public final int hashCode() {
            return this.f13410a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13410a.invoke(obj);
        }
    }

    public SelectionMainAlbumSetTabFragment() {
        dj0 dj0;
        int S2 = S2();
        Rect rect = ogj.f8043a;
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.H0 = dj0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        dtj dtj = this.E0;
        if (dtj != null) {
            dtj.w();
        }
    }

    public final Context A4() {
        Context requireContext = requireContext();
        Configuration configuration = new Configuration(requireContext().getResources().getConfiguration());
        Rect rect = ogj.f8043a;
        configuration.screenWidthDp = ogj.q(S2());
        Context createConfigurationContext = requireContext.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return createConfigurationContext;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void B3() {
        RecyclerView recyclerView = this.j0;
        Unit unit = null;
        if (recyclerView != null) {
            if (!(!recyclerView.isComputingLayout())) {
                recyclerView = null;
            }
            if (recyclerView != null) {
                recyclerView.addItemDecoration(new GridItemGapDecoration(this, K3()) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionMainAlbumSetTabFragment$addItemDecoration$2
                    public final /* synthetic */ SelectionMainAlbumSetTabFragment d;

                    {
                        this.d = r1;
                        Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.bean.GridLayoutDetail");
                    }

                    @Override // com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration, com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration
                    public final void b(Rect rect, View view, RecyclerView recyclerView2, int i) {
                        Intrinsics.checkNotNullParameter(rect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(recyclerView2, "parent");
                        super.b(rect, view, recyclerView2, i);
                        if (i == 0) {
                            rect.top = 0;
                        }
                    }

                    @Override // com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration, com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration
                    public final void c(Rect rect, View view, RecyclerView recyclerView2, int i) {
                        int i2;
                        Resources resources;
                        Intrinsics.checkNotNullParameter(rect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(recyclerView2, "parent");
                        super.c(rect, view, recyclerView2, i);
                        jlb jlb = this.f15518a;
                        if (i - jlb.f5942a < jlb.c) {
                            Context context = this.d.getContext();
                            if (context == null || (resources = context.getResources()) == null) {
                                i2 = 0;
                            } else {
                                i2 = resources.getDimensionPixelSize(R$dimen.media_group_recycle_view_margin_top);
                            }
                            rect.top = i2;
                        }
                    }
                });
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            kg8.H("SelectionMainAlbumSetTabFragment", 3, new a(this));
        }
    }

    public final void B4() {
        Integer num;
        boolean z;
        MediatorLiveData mediatorLiveData;
        Integer num2;
        MediatorLiveData mediatorLiveData2;
        huj huj = this.F0;
        int i = -1;
        Integer num3 = -1;
        if (huj == null || (mediatorLiveData2 = huj.h) == null || (num = (Integer) mediatorLiveData2.getValue()) == null) {
            num = num3;
        }
        int intValue = num.intValue();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            i = listViewModel.getTotalSize();
        }
        dtj dtj = this.E0;
        if (!(dtj == null || (mediatorLiveData = dtj.s) == null || (num2 = (Integer) mediatorLiveData.getValue()) == null)) {
            num3 = num2;
        }
        int intValue2 = num3.intValue();
        kg8.c("SelectionMainAlbumSetTabFragment", 3, new qsj(intValue, i, intValue2));
        if (intValue == 0 && i == 0 && intValue2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            y3(false);
        } else {
            c3();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i, MotionEvent motionEvent) {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final TemplateFragment.b E3() {
        return new TemplateFragment.b();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        int i;
        SelectInputData selectInputData;
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            ina ina = this.k0;
            b bVar = new b(this);
            c cVar = c.INSTANCE;
            Bundle arguments = getArguments();
            if (arguments == null || (selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key", SelectInputData.class)) == null) {
                i = 0;
            } else {
                i = selectInputData.getPlaceHolderResId();
            }
            arrayList.add(new dbb(AlbumViewData.class, new lm0(context, false, ina, bVar, cVar, i)));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int P3() {
        return R$id.recycler_view;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public int Q3() {
        if (!this.C0.getSelectMulti()) {
            return getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.main_all_album_fragment_padding_bottom);
        }
        return getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.main_selection_timeline_multi_padding_bottom) + getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.main_selection_album_set_fragment_padding_bottom_append);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int S2() {
        Fragment fragment;
        PanelDialog panelDialog;
        Fragment parentFragment;
        Fragment parentFragment2 = getParentFragment();
        Integer num = null;
        if (parentFragment2 == null || (parentFragment = parentFragment2.getParentFragment()) == null) {
            fragment = null;
        } else {
            fragment = parentFragment.getParentFragment();
        }
        if (fragment instanceof PanelDialog) {
            panelDialog = (PanelDialog) fragment;
        } else {
            panelDialog = null;
        }
        if (panelDialog != null) {
            num = panelDialog.O1();
        }
        if (num == null) {
            return super.S2();
        }
        return num.intValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean T3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        dj0 dj0;
        Intrinsics.checkNotNullParameter(context, "context");
        int S2 = S2();
        Rect rect = ogj.f8043a;
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.H0 = dj0;
        l99.a aVar = new l99.a();
        aVar.f(S2());
        aVar.g(this.H0.f());
        aVar.d = (int) context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.album_set_tab_commonly_used_module_padding_horizontal);
        aVar.e((int) context.getResources().getDimension(R$dimen.my_album_recyclerView_gap));
        l99 a2 = aVar.a();
        a2.f5942a = 2;
        a2.b = 1;
        a2.g.top = context.getResources().getDimension(R$dimen.my_album_chip_gap);
        return a2;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$raw.base_empty_view_normal;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void V3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00d1, code lost:
        if (r1 == null) goto L_0x00d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0116, code lost:
        if (r0 == null) goto L_0x0118;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void W1(android.view.View r27, android.os.Bundle r28) {
        /*
        // Method dump skipped, instructions count: 301
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionMainAlbumSetTabFragment.W1(android.view.View, android.os.Bundle):void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_album_tips;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_album_set_tab;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        MyAlbumSetViewModel myAlbumSetViewModel;
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "config");
        this.D0 = A4();
        super.a(bVar);
        AppUiResponder.c<Integer> cVar = bVar.f14055a;
        boolean z2 = false;
        View view = null;
        if (cVar.b() && !(!(this instanceof SidePaneFragment))) {
            AndroidViewModel androidViewModel = this.k0;
            if (androidViewModel instanceof MyAlbumSetViewModel) {
                myAlbumSetViewModel = (MyAlbumSetViewModel) androidViewModel;
            } else {
                myAlbumSetViewModel = null;
            }
            if (myAlbumSetViewModel != null) {
                if (StyleData.getFloat$default(myAlbumSetViewModel.getStyle(StyleType.TYPE_THUMB_STYLE), StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null) == this.H0.c(myAlbumSetViewModel.getContext())) {
                    z = true;
                } else {
                    z = false;
                }
                if (!(!z)) {
                    myAlbumSetViewModel = null;
                }
                if (myAlbumSetViewModel != null) {
                    l4(myAlbumSetViewModel);
                    myAlbumSetViewModel.updateThumbnailRadiusAsync();
                }
            }
        }
        if (cVar.b()) {
            itj itj = this.G0;
            if (itj != null) {
                int dimensionPixelOffset = itj.f4837a.getResources().getDimensionPixelOffset(R$dimen.picked_album_set_horizontal_margin);
                View view2 = itj.f;
                if (view2 != null) {
                    if (view2.getPaddingLeft() != dimensionPixelOffset) {
                        z2 = true;
                    }
                    if (z2) {
                        view = view2;
                    }
                    if (view != null) {
                        view.setPaddingRelative(dimensionPixelOffset, view.getPaddingTop(), dimensionPixelOffset, view.getPaddingBottom());
                    }
                }
            }
            dtj dtj = this.E0;
            if (dtj != null) {
                dtj.w();
            }
            huj huj = this.F0;
            if (huj != null) {
                int dimensionPixelOffset2 = huj.f4837a.getResources().getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.album_set_tab_commonly_used_module_padding_horizontal);
                View view3 = huj.i;
                if (view3 != null) {
                    view3.setPaddingRelative(dimensionPixelOffset2, view3.getPaddingTop(), dimensionPixelOffset2, view3.getPaddingBottom());
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(SelectionMainAlbumSetTabVM.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new d(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean i3() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        Context context = getContext();
        if (context != null) {
            r76.c(context, listViewModel, K3().h, this.H0.c(context));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void m4(int i) {
        boolean z;
        itj itj = this.G0;
        if (itj != null) {
            int i2 = 0;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            View view = itj.f;
            if (view != null) {
                if (!z) {
                    i2 = 8;
                }
                view.setVisibility(i2);
            }
        }
        B4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        Fragment fragment;
        SelectionPanelDialog selectionPanelDialog;
        Fragment parentFragment;
        AlbumViewData albumViewData = (AlbumViewData) uln;
        kg8.c("SelectionMainAlbumSetTabFragment", 3, new rsj(albumViewData));
        if (!e8k.g() && albumViewData != null) {
            Bundle bundle = new Bundle(getArguments());
            bundle.putParcelable("albumViewData.key", albumViewData);
            if (((List) dm0.e.getValue()).contains(Integer.valueOf(albumViewData.getAlbumId()))) {
                bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "media_album");
                if (albumViewData.getAlbumId() == pr4.g()) {
                    thc thc = g.f;
                    bundle.putBundle("albumModelBundle.key", g.a.c(getContext()));
                }
            }
            Fragment parentFragment2 = getParentFragment();
            SelectionAlbumFragment selectionAlbumFragment = null;
            if (parentFragment2 == null || (parentFragment = parentFragment2.getParentFragment()) == null) {
                fragment = null;
            } else {
                fragment = parentFragment.getParentFragment();
            }
            if (fragment instanceof SelectionPanelDialog) {
                selectionPanelDialog = (SelectionPanelDialog) fragment;
            } else {
                selectionPanelDialog = null;
            }
            if (selectionPanelDialog != null) {
                Fragment a2 = i58.a(z4());
                if (a2 instanceof SelectionAlbumFragment) {
                    selectionAlbumFragment = (SelectionAlbumFragment) a2;
                }
                if (selectionAlbumFragment != null) {
                    selectionAlbumFragment.setArguments(bundle);
                    selectionPanelDialog.V1(selectionAlbumFragment);
                    return;
                }
                return;
            }
            SelectionAlbumFragment selectionAlbumFragment2 = (SelectionAlbumFragment) BaseFragment.D2(this, 1, R$id.base_fragment_container, z4(), null, null, bundle, BaseFragment.B, 24);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        super.onCreate(bundle);
        this.D0 = A4();
        Bundle arguments = getArguments();
        if (arguments != null && (selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key")) != null) {
            Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
            this.C0 = selectInputData;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        isResumed();
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        return false;
    }

    @Override // com.oplus.aiunit.vision.c9e
    public final boolean p0(int i, int i2, View view, uln uln) {
        AlbumViewData albumViewData = (AlbumViewData) uln;
        Intrinsics.checkNotNullParameter(view, "view");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void p4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = this.D0;
        if (context2 != null) {
            super.p4(context2);
        }
    }

    public pkh z4() {
        return new pkh("router://base/selection_album_fragment");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
    }
}
