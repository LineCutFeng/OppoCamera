package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.os.BundleKt;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.htj;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uue;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wtj;
import com.oplus.aiunit.vision.xtj;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.viewmodel.SelectionPreviewViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionToolBar;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$attr;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionPreviewFragment.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@w6j
@SourceDebugExtension({"SMAP\nSelectionPreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,205:1\n56#2,3:206\n27#3,11:209\n27#3,11:220\n*S KotlinDebug\n*F\n+ 1 SelectionPreviewFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewFragment\n*L\n58#1:206,3\n89#1:209,11\n105#1:220,11\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionPreviewFragment extends TemplateFragment implements hbe<fue> {
    public SelectionPreviewTopFragment e0;
    public SelectionPreviewBottomFragment f0;
    public SelectInputData g0;
    public final Lazy d0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionPreviewViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment$special$$inlined$viewModels$default$2
        final /* synthetic */ Function0 $ownerProducer;

        {
            this.$ownerProducer = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }, new d(this));
    public int h0 = -1;
    public final Lazy i0 = LazyKt.lazy(new c(this));

    /* compiled from: SelectionPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(@IntRange(from = 0) int i);

        void b(@IntRange(from = 0) int i);
    }

    /* compiled from: SelectionPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public final class b extends n58 {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
            super(SelectionPreviewFragment.this);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionPreviewFragment selectionPreviewFragment = SelectionPreviewFragment.this;
            selectionPreviewFragment.O1(false);
            selectionPreviewFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionPreviewFragment.this.y(0);
        }
    }

    /* compiled from: SelectionPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<AppBarLayout> {
        final /* synthetic */ SelectionPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionPreviewFragment selectionPreviewFragment) {
            super(0);
            this.this$0 = selectionPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AppBarLayout invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return (AppBarLayout) activity.findViewById(R$id.appbar_layout);
            }
            return null;
        }
    }

    /* compiled from: SelectionPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<ViewModelProvider.Factory> {
        final /* synthetic */ SelectionPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionPreviewFragment selectionPreviewFragment) {
            super(0);
            this.this$0 = selectionPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.this$0.getDefaultViewModelProviderFactory();
        }
    }

    public final SelectInputData B3() {
        SelectInputData selectInputData = this.g0;
        if (selectInputData != null) {
            return selectInputData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
        return null;
    }

    public final SelectionPreviewViewModel C3() {
        return (SelectionPreviewViewModel) this.d0.getValue();
    }

    public final void D3(int i) {
        String quantityString = getResources().getQuantityString(R$plurals.base_title_has_select, i, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(quantityString);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        SelectionToolBar selectionToolBar;
        AppCompatActivity appCompatActivity;
        SelectionPreviewTopFragment selectionPreviewTopFragment;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        htj<fue> htj = C3().u;
        sue sue = new sue();
        HashMap<String, WeakReference<com.oplus.gallery.framework.abilities.data.model.a<?>>> hashMap = gtj.f4737a;
        sue.m(gtj.a(B3().getSelectionModelBundle(), B3().getSelectionModelType()));
        htj.getClass();
        Intrinsics.checkNotNullParameter(sue, "selectionModel");
        htj.f5224a = sue;
        C3().enterSelectionMode(B3().getSelectionDataId());
        C3().setDataModel(new xtj(this.h0));
        C3().registerOnSelectionListener(this);
        setHasOptionsMenu(true);
        COUIToolbar cOUIToolbar = this.F;
        SelectionPreviewBottomFragment selectionPreviewBottomFragment = null;
        if (cOUIToolbar instanceof SelectionToolBar) {
            selectionToolBar = (SelectionToolBar) cOUIToolbar;
        } else {
            selectionToolBar = null;
        }
        if (selectionToolBar != null) {
            selectionToolBar.setHavePaddingTop(!(getParentFragment() instanceof PanelFragment));
        }
        COUIToolbar cOUIToolbar2 = this.F;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.setIsTitleCenterStyle(false);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(this.F);
        }
        COUIToolbar cOUIToolbar3 = this.F;
        if (cOUIToolbar3 != null) {
            cOUIToolbar3.setBackgroundColor(COUIThemeUtils.getThemeAttrColor(getContext(), R$attr.couiColorBackgroundElevatedWithCard));
        }
        AppBarLayout appBarLayout = (AppBarLayout) this.i0.getValue();
        if (appBarLayout != null) {
            appBarLayout.setBackgroundColor(COUIThemeUtils.getThemeAttrColor(getContext(), R$attr.couiColorBackgroundElevatedWithCard));
        }
        Context context = getContext();
        if (context != null) {
            COUIToolbar cOUIToolbar4 = this.F;
            if (cOUIToolbar4 != null) {
                if (this.P) {
                    i = R$drawable.base_menu_ic_back_arrow_sliding_up;
                } else {
                    i = R$drawable.base_menu_ic_back_arrow;
                }
                cOUIToolbar4.setNavigationIcon(AppCompatResources.getDrawable(context, i));
            }
            s3(new wtj(this), true);
        }
        Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag(SelectionPreviewTopFragment.class.getName());
        if (findFragmentByTag instanceof SelectionPreviewTopFragment) {
            selectionPreviewTopFragment = (SelectionPreviewTopFragment) findFragmentByTag;
        } else {
            selectionPreviewTopFragment = null;
        }
        if (selectionPreviewTopFragment == null) {
            selectionPreviewTopFragment = new SelectionPreviewTopFragment();
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
            selectionPreviewTopFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("selectionId.key", Integer.valueOf(B3().getSelectionDataId())), TuplesKt.to("outSelectionId.key", Integer.valueOf(this.h0))));
            beginTransaction.replace(R$id.selection_preview_top, selectionPreviewTopFragment, SelectionPreviewTopFragment.class.getName());
            beginTransaction.commit();
        }
        this.e0 = selectionPreviewTopFragment;
        Fragment findFragmentByTag2 = getChildFragmentManager().findFragmentByTag(SelectionPreviewBottomFragment.class.getName());
        if (findFragmentByTag2 instanceof SelectionPreviewBottomFragment) {
            selectionPreviewBottomFragment = (SelectionPreviewBottomFragment) findFragmentByTag2;
        }
        if (selectionPreviewBottomFragment == null) {
            selectionPreviewBottomFragment = new SelectionPreviewBottomFragment();
            selectionPreviewBottomFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("selectionId.key", Integer.valueOf(B3().getSelectionDataId())), TuplesKt.to("outSelectionId.key", Integer.valueOf(this.h0)), TuplesKt.to("selectionFromWhere.key", B3().getFromWhere())));
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
            FragmentTransaction beginTransaction2 = childFragmentManager2.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(beginTransaction2, "beginTransaction()");
            beginTransaction2.replace(R$id.selection_preview_bottom, selectionPreviewBottomFragment, SelectionPreviewBottomFragment.class.getName());
            beginTransaction2.commit();
        }
        this.f0 = selectionPreviewBottomFragment;
        SelectionPreviewTopFragment selectionPreviewTopFragment2 = this.e0;
        if (selectionPreviewTopFragment2 != null) {
            selectionPreviewTopFragment2.d0 = new c(this);
        }
        selectionPreviewBottomFragment.d0 = new d(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_preview;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new b();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        int i;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key");
        } else {
            selectInputData = null;
        }
        Intrinsics.checkNotNull(selectInputData);
        Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
        this.g0 = selectInputData;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("selectionId.key");
        } else {
            i = -1;
        }
        this.h0 = i;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        if (isResumed()) {
            menu.clear();
            D3(C3().getSelectedItemCount());
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
    }

    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(Object obj, NotifyState notifyState) {
        lsj<fue> b2;
        Set<fue> b3;
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        D3(C3().getSelectedItemCount());
        if (fue == null && (b2 = uue.c.b(B3().getSelectionDataId())) != null && (b3 = b2.b()) != null) {
            if (!(!b3.isEmpty())) {
                b3 = null;
            }
            if (b3 != null) {
                SelectionPreviewViewModel C3 = C3();
                C3.getClass();
                Intrinsics.checkNotNullParameter(b3, "items");
                C3.u.a(b3);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
    }
}
