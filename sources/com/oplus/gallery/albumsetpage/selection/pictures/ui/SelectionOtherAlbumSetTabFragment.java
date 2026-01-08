package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.eim;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.vo0;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumTitleViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionOtherAlbumSetTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionOtherAlbumSetTabFragment;", "Lcom/oplus/gallery/albumsetpage/allalbum/ui/OtherAlbumSetFragment;", "", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionOtherAlbumSetTabFragment extends OtherAlbumSetFragment {
    public static final /* synthetic */ int M0 = 0;
    public Context K0;
    public SelectInputData L0;

    /* compiled from: SelectionOtherAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {

        /* compiled from: SelectionOtherAlbumSetTabFragment.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionOtherAlbumSetTabFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0635a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0635a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = SelectionOtherAlbumSetTabFragment.this;
                Fragment parentFragment = selectionOtherAlbumSetTabFragment.getParentFragment();
                PanelDialog panelDialog = null;
                Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
                if (parentFragment2 instanceof PanelDialog) {
                    panelDialog = (PanelDialog) parentFragment2;
                }
                if (panelDialog != null) {
                    panelDialog.backToFirstPanel();
                    return;
                }
                FragmentActivity activity = selectionOtherAlbumSetTabFragment.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void L0() {
            SelectionToolBar selectionToolBar;
            ActionBar supportActionBar;
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = SelectionOtherAlbumSetTabFragment.this;
            TemplateFragment.t3(selectionOtherAlbumSetTabFragment, true);
            selectionOtherAlbumSetTabFragment.setHasOptionsMenu(false);
            int i = SelectionOtherAlbumSetTabFragment.M0;
            COUIToolbar cOUIToolbar = selectionOtherAlbumSetTabFragment.F;
            AppCompatActivity appCompatActivity = null;
            if (cOUIToolbar instanceof SelectionToolBar) {
                selectionToolBar = (SelectionToolBar) cOUIToolbar;
            } else {
                selectionToolBar = null;
            }
            if (selectionToolBar != null) {
                selectionToolBar.setHavePaddingTop(true ^ (selectionOtherAlbumSetTabFragment.getParentFragment() instanceof PanelFragment));
            }
            selectionOtherAlbumSetTabFragment.v3(selectionOtherAlbumSetTabFragment.F, new C0635a(this));
            FragmentActivity activity = selectionOtherAlbumSetTabFragment.getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            }
            if (appCompatActivity != null && (supportActionBar = appCompatActivity.getSupportActionBar()) != null) {
                supportActionBar.setHomeAsUpIndicator(R$drawable.base_menu_ic_back_arrow);
                supportActionBar.setHomeActionContentDescription(R$string.base_description_home_as_up);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void f1(boolean z) {
            int i = SelectionOtherAlbumSetTabFragment.M0;
            COUIToolbar cOUIToolbar = SelectionOtherAlbumSetTabFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(false);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            int i = R$string.model_other_album;
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = SelectionOtherAlbumSetTabFragment.this;
            CharSequence text = selectionOtherAlbumSetTabFragment.getText(i);
            int i2 = SelectionOtherAlbumSetTabFragment.M0;
            COUIToolbar cOUIToolbar = selectionOtherAlbumSetTabFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(text);
            }
            f1(false);
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            int i = SelectionOtherAlbumSetTabFragment.M0;
            COUIToolbar cOUIToolbar = SelectionOtherAlbumSetTabFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(charSequence);
            }
        }
    }

    /* compiled from: SelectionOtherAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public final class b extends n58 {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
            super(SelectionOtherAlbumSetTabFragment.this);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = SelectionOtherAlbumSetTabFragment.this;
            selectionOtherAlbumSetTabFragment.O1(!(selectionOtherAlbumSetTabFragment.getParentFragment() instanceof PanelFragment));
            selectionOtherAlbumSetTabFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = SelectionOtherAlbumSetTabFragment.this;
            int i = 0;
            selectionOtherAlbumSetTabFragment.y(0);
            if (!(selectionOtherAlbumSetTabFragment.getParentFragment() instanceof PanelFragment)) {
                selectionOtherAlbumSetTabFragment.q(!COUIDarkModeUtil.isNightMode(selectionOtherAlbumSetTabFragment.getContext()));
                Insets d = qol.d(windowInsetsCompat, true);
                int B = selectionOtherAlbumSetTabFragment.B(true);
                if (selectionOtherAlbumSetTabFragment.W()) {
                    i = d.bottom;
                }
                selectionOtherAlbumSetTabFragment.I0(d.left, B, d.right, i);
            }
        }
    }

    /* compiled from: SelectionOtherAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionOtherAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionOtherAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = this.this$0;
            int i = SelectionOtherAlbumSetTabFragment.M0;
            return Boolean.valueOf(selectionOtherAlbumSetTabFragment.B4());
        }
    }

    /* compiled from: SelectionOtherAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionOtherAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionOtherAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = this.this$0;
            int i = SelectionOtherAlbumSetTabFragment.M0;
            return Boolean.valueOf(selectionOtherAlbumSetTabFragment.z4());
        }
    }

    /* compiled from: SelectionOtherAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionOtherAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionOtherAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = this.this$0;
            int i = SelectionOtherAlbumSetTabFragment.M0;
            return Integer.valueOf(selectionOtherAlbumSetTabFragment.G3());
        }
    }

    /* compiled from: SelectionOtherAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionOtherAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionOtherAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = this.this$0;
            int i = SelectionOtherAlbumSetTabFragment.M0;
            return Boolean.valueOf(selectionOtherAlbumSetTabFragment.B4());
        }
    }

    /* compiled from: SelectionOtherAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionOtherAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment) {
            super(0);
            this.this$0 = selectionOtherAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionOtherAlbumSetTabFragment selectionOtherAlbumSetTabFragment = this.this$0;
            int i = SelectionOtherAlbumSetTabFragment.M0;
            return Boolean.valueOf(selectionOtherAlbumSetTabFragment.z4());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    public final int A4(int i) {
        SelectInputData selectInputData = this.L0;
        if (selectInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData = null;
        }
        Integer thumbnailType = selectInputData.getThumbnailType();
        if (thumbnailType != null) {
            return thumbnailType.intValue();
        }
        return m6m.d(i);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i, MotionEvent motionEvent) {
        return true;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i, int i2, View view, AlbumViewData albumViewData) {
        Fragment fragment;
        SelectionPanelDialog selectionPanelDialog;
        SelectionAlbumFragment selectionAlbumFragment = null;
        kg8.e("SelectionOtherAlbumSetFragment", "onItemClick: viewData: " + albumViewData, null);
        if (!e8k.g() && albumViewData != null) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            Bundle bundle = new Bundle(getArguments());
            bundle.putParcelable("albumViewData.key", albumViewData);
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null) {
                fragment = parentFragment.getParentFragment();
            } else {
                fragment = null;
            }
            if (fragment instanceof SelectionPanelDialog) {
                selectionPanelDialog = (SelectionPanelDialog) fragment;
            } else {
                selectionPanelDialog = null;
            }
            if (selectionPanelDialog != null) {
                Fragment a2 = i58.a(new pkh("router://base/selection_album_fragment"));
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
            SelectionAlbumFragment selectionAlbumFragment2 = (SelectionAlbumFragment) BaseFragment.D2(this, 1, R$id.base_fragment_container, new pkh("router://base/selection_album_fragment"), null, null, bundle, BaseFragment.B, 24);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final TemplateFragment.b E3() {
        return new a();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(AlbumViewData.class, new vo0(context, false, this.k0, new c(this), new d(this))));
            Context context2 = this.K0;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customContext");
                context2 = null;
            }
            eim eim = new eim(context2, this.k0, new e(this), new f(this), new g(this));
            eim.t = true;
            Unit unit = Unit.INSTANCE;
            arrayList.add(new dbb(AlbumTitleViewData.class, eim));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment
    public final void G4() {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            AlbumViewData albumViewData = new AlbumViewData("", 0, "/Local/OtherAlbumSet", true, 0, 0, "", null, null, null, null, null, 0, 8064, null);
            SelectInputData selectInputData = this.L0;
            if (selectInputData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData = null;
            }
            listViewModel.setViewData(albumViewData, selectInputData.getModelBundle());
        }
    }

    public final Context I4() {
        Context requireContext = requireContext();
        Configuration configuration = new Configuration(requireContext().getResources().getConfiguration());
        Rect rect = ogj.f8043a;
        configuration.screenWidthDp = ogj.q(S2());
        Context createConfigurationContext = requireContext.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return createConfigurationContext;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int Q3() {
        SelectInputData selectInputData = this.L0;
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
        Fragment parentFragment = getParentFragment();
        Integer num = null;
        if (parentFragment != null) {
            fragment = parentFragment.getParentFragment();
        } else {
            fragment = null;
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

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean T3() {
        return false;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        Rect rect = ogj.f8043a;
        configuration.screenWidthDp = ogj.q(S2());
        Context createConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.checkNotNull(createConfigurationContext);
        return super.U3(createConfigurationContext);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_other_album_set;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new b();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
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

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        this.K0 = I4();
        super.onConfigurationChanged(configuration);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.K0 = I4();
        Parcelable parcelable = requireArguments().getParcelable("selectionData.key");
        Intrinsics.checkNotNull(parcelable);
        SelectInputData selectInputData = (SelectInputData) parcelable;
        Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
        this.L0 = selectInputData;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        if (isResumed()) {
            menu.clear();
        }
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void p4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = this.K0;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customContext");
            context2 = null;
        }
        super.p4(context2);
    }
}
