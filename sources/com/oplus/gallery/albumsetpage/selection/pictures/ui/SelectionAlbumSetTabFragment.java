package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.eim;
import com.oplus.aiunit.vision.esj;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.uo0;
import com.oplus.aiunit.vision.vo0;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.view.AllAlbumSetItemGapDecoration;
import com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionAlbumSetTabViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumTitleViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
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

/* compiled from: SelectionAlbumSetTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumSetTabFragment;", "Lcom/oplus/gallery/albumsetpage/base/BaseAlbumSetTabFragment;", "", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumSetTabFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,407:1\n162#2,8:408\n*S KotlinDebug\n*F\n+ 1 SelectionAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumSetTabFragment\n*L\n159#1:408,8\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionAlbumSetTabFragment extends BaseAlbumSetTabFragment {
    public static final /* synthetic */ int a1 = 0;
    public final boolean W0 = true;
    public SelectInputData X0;
    public Context Y0;
    public uo0 Z0;

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SelectionAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
            super(1);
            this.this$0 = selectionAlbumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            SelectionAlbumSetTabFragment selectionAlbumSetTabFragment = this.this$0;
            int i2 = SelectionAlbumSetTabFragment.a1;
            selectionAlbumSetTabFragment.v4(i);
        }
    }

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b implements AlbumRecycleView.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SelectionAlbumSetTabFragment f13404a;

        public b(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
            this.f13404a = selectionAlbumSetTabFragment;
        }

        @Override // com.oplus.gallery.basebiz.widget.AlbumRecycleView.a
        public final void a(int i) {
            TemplateFragment.a aVar;
            int i2 = SelectionAlbumSetTabFragment.a1;
            SelectionAlbumSetTabFragment selectionAlbumSetTabFragment = this.f13404a;
            if (selectionAlbumSetTabFragment.U0 <= 0 && (aVar = selectionAlbumSetTabFragment.T) != null) {
                aVar.V(i);
            }
        }
    }

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            SelectionAlbumSetTabFragment selectionAlbumSetTabFragment = this.this$0;
            int i = SelectionAlbumSetTabFragment.a1;
            return Integer.valueOf(selectionAlbumSetTabFragment.G3());
        }
    }

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumSetTabFragment selectionAlbumSetTabFragment = this.this$0;
            int i = SelectionAlbumSetTabFragment.a1;
            return Boolean.valueOf(selectionAlbumSetTabFragment.B4());
        }
    }

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumSetTabFragment selectionAlbumSetTabFragment = this.this$0;
            int i = SelectionAlbumSetTabFragment.a1;
            return Boolean.valueOf(selectionAlbumSetTabFragment.z4());
        }
    }

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumSetTabFragment selectionAlbumSetTabFragment = this.this$0;
            int i = SelectionAlbumSetTabFragment.a1;
            return Boolean.valueOf(selectionAlbumSetTabFragment.B4());
        }
    }

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumSetTabFragment selectionAlbumSetTabFragment = this.this$0;
            int i = SelectionAlbumSetTabFragment.a1;
            return Boolean.valueOf(selectionAlbumSetTabFragment.z4());
        }
    }

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends n58 {
        public final /* synthetic */ SelectionAlbumSetTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
            super(selectionAlbumSetTabFragment);
            this.b = selectionAlbumSetTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            this.b.O1(false);
        }
    }

    /* compiled from: SelectionAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13406a;

        public i(esj esj) {
            Intrinsics.checkNotNullParameter(esj, "function");
            this.f13406a = esj;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13406a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13406a;
        }

        public final int hashCode() {
            return this.f13406a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13406a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    public final int A4(int i2) {
        SelectInputData selectInputData = this.X0;
        if (selectInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData = null;
        }
        Integer thumbnailType = selectInputData.getThumbnailType();
        if (thumbnailType != null) {
            return thumbnailType.intValue();
        }
        return m6m.d(i2);
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void B3() {
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            Context context = this.Y0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customContext");
                context = null;
            }
            jlb K3 = K3();
            Intrinsics.checkNotNull(K3, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.bean.GridLayoutDetail");
            recyclerView.addItemDecoration(new AllAlbumSetItemGapDecoration(context, (l99) K3));
        }
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i2, MotionEvent motionEvent) {
        return true;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i2, int i3, View view, AlbumViewData albumViewData) {
        Fragment fragment;
        SelectionPanelDialog selectionPanelDialog;
        Fragment parentFragment;
        Fragment fragment2;
        SelectionPanelDialog selectionPanelDialog2;
        Fragment parentFragment2;
        BaseFragment baseFragment = null;
        kg8.e("SelectionAlbumSetTabFragment", "onItemClick: viewData: " + albumViewData, null);
        if (!e8k.g() && albumViewData != null) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/OtherAlbumSet")) {
                Bundle bundle = new Bundle(getArguments());
                Fragment parentFragment3 = getParentFragment();
                if (parentFragment3 == null || (parentFragment2 = parentFragment3.getParentFragment()) == null) {
                    fragment2 = null;
                } else {
                    fragment2 = parentFragment2.getParentFragment();
                }
                if (fragment2 instanceof SelectionPanelDialog) {
                    selectionPanelDialog2 = (SelectionPanelDialog) fragment2;
                } else {
                    selectionPanelDialog2 = null;
                }
                if (selectionPanelDialog2 != null) {
                    Fragment a2 = i58.a(new pkh("router://base/selection_other_album_set_tab_fragment"));
                    if (a2 instanceof SelectionOtherAlbumSetTabFragment) {
                        baseFragment = (SelectionOtherAlbumSetTabFragment) a2;
                    }
                    if (baseFragment != null) {
                        baseFragment.setArguments(bundle);
                        selectionPanelDialog2.V1(baseFragment);
                        return;
                    }
                    return;
                }
                SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = (SelectionOtherAlbumSetTabFragment) BaseFragment.D2(this, 1, R$id.base_fragment_container, new pkh("router://base/selection_other_album_set_tab_fragment"), null, null, bundle, BaseFragment.B, 24);
            } else if (!Intrinsics.areEqual(albumViewData.getModelType(), "/Local/TitleAlbum")) {
                Bundle bundle2 = new Bundle(getArguments());
                bundle2.putParcelable("albumViewData.key", albumViewData);
                Fragment parentFragment4 = getParentFragment();
                if (parentFragment4 == null || (parentFragment = parentFragment4.getParentFragment()) == null) {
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
                    Fragment a3 = i58.a(new pkh("router://base/selection_album_fragment"));
                    if (a3 instanceof SelectionAlbumFragment) {
                        baseFragment = (SelectionAlbumFragment) a3;
                    }
                    if (baseFragment != null) {
                        baseFragment.setArguments(bundle2);
                        selectionPanelDialog.V1(baseFragment);
                        return;
                    }
                    return;
                }
                SelectionAlbumFragment selectionAlbumFragment = (SelectionAlbumFragment) BaseFragment.D2(this, 1, R$id.base_fragment_container, new pkh("router://base/selection_album_fragment"), null, null, bundle2, BaseFragment.B, 24);
            }
        }
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(AlbumViewData.class, new vo0(context, this.k0, new f(this), new g(this))));
            arrayList.add(new dbb(AlbumTitleViewData.class, new eim(context, this.k0, new c(this), new d(this), new e(this))));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment
    public final void N4() {
        boolean z;
        int totalSize = K4().getTotalSize();
        if (totalSize > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c3();
        } else if (totalSize == 0) {
            y3(false);
        }
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int Q3() {
        SelectInputData selectInputData = this.X0;
        if (selectInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData = null;
        }
        if (!selectInputData.getSelectMulti()) {
            return super.Q3();
        }
        return getResources().getDimensionPixelSize(R$dimen.main_selection_timeline_multi_padding_bottom) + getResources().getDimensionPixelSize(R$dimen.main_selection_album_set_fragment_padding_bottom_append);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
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

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean T3() {
        return this.W0;
    }

    public final Context T4() {
        Context requireContext = requireContext();
        Configuration configuration = new Configuration(requireContext().getResources().getConfiguration());
        Rect rect = ogj.f8043a;
        configuration.screenWidthDp = ogj.q(S2());
        Context createConfigurationContext = requireContext.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return createConfigurationContext;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = this.Y0;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customContext");
            context2 = null;
        }
        return super.U3(context2);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void V3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ea, code lost:
        if (r3 == null) goto L_0x00ec;
     */
    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W1(android.view.View r22, android.os.Bundle r23) {
        /*
        // Method dump skipped, instructions count: 267
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumSetTabFragment.W1(android.view.View, android.os.Bundle):void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_album_tips;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_album_set_tab;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        this.Y0 = T4();
        super.a(bVar);
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(SelectionAlbumSetTabViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return false;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new h(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean i3() {
        return true;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        StyleType styleType = StyleType.TYPE_THUMB_STYLE;
        StyleData style = listViewModel.getStyle(styleType);
        style.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(A4(K3().h)));
        listViewModel.addStyle(styleType, style);
        StyleType styleType2 = StyleType.TYPE_GRID_THUMB_STYLE;
        StyleData style2 = listViewModel.getStyle(styleType2);
        style2.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(A4(K3().h)));
        listViewModel.addStyle(styleType2, style2);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        super.onCreate(bundle);
        this.Y0 = T4();
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key");
        } else {
            selectInputData = null;
        }
        Intrinsics.checkNotNull(selectInputData);
        Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
        this.X0 = selectInputData;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        isResumed();
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        return false;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void p4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = this.Y0;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customContext");
            context2 = null;
        }
        super.p4(context2);
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
    }
}
