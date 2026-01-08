package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.COUITabLayoutMediator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.cl2;
import com.oplus.aiunit.vision.fbe;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gt7;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.quj;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.tim;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionTabViewModel;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTabFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "", "Lcom/oplus/aiunit/vision/fbe;", "Lcom/oplus/aiunit/vision/fue;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment$a;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionTabFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTabFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,238:1\n56#2,3:239\n*S KotlinDebug\n*F\n+ 1 SelectionTabFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTabFragment\n*L\n60#1:239,3\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionTabFragment extends BaseFragment implements fbe<fue>, TemplateFragment.a {
    public static final /* synthetic */ int Q = 0;
    public SelectionTabAdapter C;
    public COUIToolbar D;
    public COUITabLayout E;
    public COUIViewPager2 F;
    public final Lazy G = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionTabViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTabFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTabFragment$special$$inlined$viewModels$default$2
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
    }, null);
    public View H;
    public tim O;
    public SelectInputData P;

    /* compiled from: SelectionTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends n58 {
        public final /* synthetic */ SelectionTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionTabFragment selectionTabFragment) {
            super(selectionTabFragment);
            this.b = selectionTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionTabFragment selectionTabFragment = this.b;
            selectionTabFragment.O1(!(selectionTabFragment.getParentFragment() instanceof PanelFragment));
            selectionTabFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionTabFragment selectionTabFragment = this.b;
            int i = 0;
            selectionTabFragment.y(0);
            if (!(selectionTabFragment.getParentFragment() instanceof PanelFragment)) {
                Insets d = qol.d(windowInsetsCompat, true);
                int B = selectionTabFragment.B(true);
                if (selectionTabFragment.W()) {
                    i = d.bottom;
                }
                selectionTabFragment.I0(d.left, B, d.right, i);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void E1(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void G2(int i) {
        String str;
        SelectInputData selectInputData = this.P;
        SelectInputData selectInputData2 = null;
        if (selectInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData = null;
        }
        String title = selectInputData.getTitle();
        if (title == null) {
            if (i != 0) {
                SelectInputData selectInputData3 = this.P;
                if (selectInputData3 != null) {
                    selectInputData2 = selectInputData3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                }
                if (selectInputData2.getSelectMulti()) {
                    str = getResources().getQuantityString(R$plurals.base_title_has_select, i, Integer.valueOf(i));
                    title = str;
                    Intrinsics.checkNotNull(title);
                }
            }
            str = getResources().getString(R$string.base_title_select_image);
            title = str;
            Intrinsics.checkNotNull(title);
        }
        COUIToolbar cOUIToolbar = this.D;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(title);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void V(int i) {
        tim tim = this.O;
        if (tim != null) {
            tim.a(i);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        SelectionToolBar selectionToolBar;
        AppCompatActivity appCompatActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.D = (COUIToolbar) view.findViewById(R$id.toolbar);
        this.H = view.findViewById(R$id.divider);
        this.E = (COUITabLayout) view.findViewById(R$id.tab_layout);
        this.F = (COUIViewPager2) view.findViewById(R$id.coui_viewpager2);
        setHasOptionsMenu(true);
        COUIToolbar cOUIToolbar = this.D;
        if (cOUIToolbar != null) {
            cOUIToolbar.setIsTitleCenterStyle(true);
        }
        COUIToolbar cOUIToolbar2 = this.D;
        SelectInputData selectInputData = null;
        if (cOUIToolbar2 instanceof SelectionToolBar) {
            selectionToolBar = (SelectionToolBar) cOUIToolbar2;
        } else {
            selectionToolBar = null;
        }
        if (selectionToolBar != null) {
            selectionToolBar.setHavePaddingTop(true ^ (getParentFragment() instanceof PanelFragment));
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(this.D);
            ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(false);
            }
        }
        this.O = new tim(view);
        SelectInputData selectInputData2 = this.P;
        if (selectInputData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData2 = null;
        }
        boolean areEqual = Intrinsics.areEqual(selectInputData2.getFromWhere(), "from_video_editor");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.C = new SelectionTabAdapter(childFragmentManager, lifecycle, areEqual, new quj(this));
        COUIViewPager2 cOUIViewPager2 = this.F;
        if (cOUIViewPager2 != null) {
            cOUIViewPager2.setSaveEnabled(false);
            SelectionTabAdapter selectionTabAdapter = this.C;
            if (selectionTabAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                selectionTabAdapter = null;
            }
            cOUIViewPager2.setAdapter(selectionTabAdapter);
            cOUIViewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTabFragment$setupViewPager$2$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i) {
                    boolean z;
                    SelectionTabFragment selectionTabFragment;
                    SelectionTabFragment selectionTabFragment2 = SelectionTabFragment.this;
                    SelectionTabAdapter selectionTabAdapter2 = selectionTabFragment2.C;
                    if (selectionTabAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                        selectionTabAdapter2 = null;
                    }
                    int itemCount = selectionTabAdapter2.getItemCount();
                    for (int i2 = 0; i2 < itemCount; i2++) {
                        if (i2 == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        SelectionTabAdapter selectionTabAdapter3 = selectionTabFragment2.C;
                        if (selectionTabAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                            selectionTabAdapter3 = null;
                        }
                        TemplateFragment z2 = selectionTabAdapter3.z(i2);
                        if (z) {
                            selectionTabFragment = selectionTabFragment2;
                        } else {
                            selectionTabFragment = null;
                        }
                        z2.T = selectionTabFragment;
                        if (!z) {
                            z2.setHasOptionsMenu(false);
                        }
                    }
                }
            });
            cOUIViewPager2.postDelayed(new cl2(2, cOUIViewPager2, this), 900);
            COUITabLayout cOUITabLayout = this.E;
            if (cOUITabLayout != null) {
                new COUITabLayoutMediator(cOUITabLayout, cOUIViewPager2, new gt7(this)).attach();
            }
        }
        Lazy lazy = this.G;
        SelectionTabViewModel selectionTabViewModel = (SelectionTabViewModel) lazy.getValue();
        SelectInputData selectInputData3 = this.P;
        if (selectInputData3 != null) {
            selectInputData = selectInputData3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
        }
        Integer valueOf = Integer.valueOf(selectInputData.getSelectionDataId());
        sue sue = selectionTabViewModel.b;
        if (valueOf != null) {
            sue.y(valueOf.intValue());
        } else {
            int unused = sue.y(-1);
        }
        SelectionTabViewModel selectionTabViewModel2 = (SelectionTabViewModel) lazy.getValue();
        selectionTabViewModel2.getClass();
        Intrinsics.checkNotNullParameter(this, "onSelectionCallback");
        selectionTabViewModel2.f13431a = this;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_tab;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        COUIViewPager2 cOUIViewPager2 = this.F;
        if (cOUIViewPager2 != null) {
            View childAt = cOUIViewPager2.getChildAt(0);
            if (childAt instanceof RecyclerView) {
                recyclerView = (RecyclerView) childAt;
            } else {
                recyclerView = null;
            }
            if (recyclerView != null) {
                recyclerView.scrollToPosition(cOUIViewPager2.getCurrentItem());
            }
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new a(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key");
        } else {
            selectInputData = null;
        }
        Intrinsics.checkNotNull(selectInputData);
        Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
        this.P = selectInputData;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        if (isResumed()) {
            menu.clear();
            menuInflater.inflate(R$menu.common_menu_cancel_none, menu);
            G2(sla.a.b(((SelectionTabViewModel) this.G.getValue()).b, 0, false, 1));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ((SelectionTabViewModel) this.G.getValue()).b.j();
        super.onDestroy();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.gallery.business_lib.model.selection.NotifyState] */
    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(fue fue, NotifyState notifyState) {
        Intrinsics.checkNotNullParameter(notifyState, "state");
        G2(sla.a.b(((SelectionTabViewModel) this.G.getValue()).b, 0, false, 1));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void x(boolean z) {
        View view = this.H;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void L0() {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void f1(boolean z) {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void h(boolean z) {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void setSubtitle(CharSequence charSequence) {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void setTitle(CharSequence charSequence) {
    }
}
