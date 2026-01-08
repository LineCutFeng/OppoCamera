package com.oplus.gallery.albumsetpage.selection.albums.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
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
import androidx.lifecycle.AndroidViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.vo0;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment;
import com.oplus.gallery.albumsetpage.selection.albums.viewmodel.SelectionAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionToolBar;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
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

/* compiled from: SelectionOtherAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/albums/ui/SelectionOtherAlbumSetFragment;", "Lcom/oplus/gallery/albumsetpage/allalbum/ui/OtherAlbumSetFragment;", "", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionOtherAlbumSetFragment extends OtherAlbumSetFragment {
    public static final /* synthetic */ int O0 = 0;
    public Context K0;
    public SelectAlbumInputData L0;
    public String M0 = "";
    public String N0 = "";

    /* compiled from: SelectionOtherAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {

        /* compiled from: SelectionOtherAlbumSetFragment.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionOtherAlbumSetFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0631a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0631a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment = SelectionOtherAlbumSetFragment.this;
                Fragment parentFragment = selectionOtherAlbumSetFragment.getParentFragment();
                PanelDialog panelDialog = null;
                Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
                if (parentFragment2 instanceof PanelDialog) {
                    panelDialog = (PanelDialog) parentFragment2;
                }
                if (panelDialog != null) {
                    panelDialog.backToFirstPanel();
                    return;
                }
                FragmentActivity activity = selectionOtherAlbumSetFragment.getActivity();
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
            SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment = SelectionOtherAlbumSetFragment.this;
            TemplateFragment.t3(selectionOtherAlbumSetFragment, true);
            int i = SelectionOtherAlbumSetFragment.O0;
            COUIToolbar cOUIToolbar = selectionOtherAlbumSetFragment.F;
            AppCompatActivity appCompatActivity = null;
            if (cOUIToolbar instanceof SelectionToolBar) {
                selectionToolBar = (SelectionToolBar) cOUIToolbar;
            } else {
                selectionToolBar = null;
            }
            if (selectionToolBar != null) {
                selectionToolBar.setHavePaddingTop(true ^ (selectionOtherAlbumSetFragment.getParentFragment() instanceof PanelFragment));
            }
            selectionOtherAlbumSetFragment.v3(selectionOtherAlbumSetFragment.F, new C0631a(this));
            FragmentActivity activity = selectionOtherAlbumSetFragment.getActivity();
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
            int i = SelectionOtherAlbumSetFragment.O0;
            COUIToolbar cOUIToolbar = SelectionOtherAlbumSetFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(false);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            int i = R$string.model_other_album;
            SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment = SelectionOtherAlbumSetFragment.this;
            CharSequence text = selectionOtherAlbumSetFragment.getText(i);
            int i2 = SelectionOtherAlbumSetFragment.O0;
            COUIToolbar cOUIToolbar = selectionOtherAlbumSetFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(text);
            }
            f1(false);
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            int i = SelectionOtherAlbumSetFragment.O0;
            COUIToolbar cOUIToolbar = SelectionOtherAlbumSetFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(charSequence);
            }
        }
    }

    /* compiled from: SelectionOtherAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public final class b extends n58 {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
            super(SelectionOtherAlbumSetFragment.this);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment = SelectionOtherAlbumSetFragment.this;
            selectionOtherAlbumSetFragment.O1(!(selectionOtherAlbumSetFragment.getParentFragment() instanceof PanelFragment));
            selectionOtherAlbumSetFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment = SelectionOtherAlbumSetFragment.this;
            int i = 0;
            selectionOtherAlbumSetFragment.y(0);
            if (!(selectionOtherAlbumSetFragment.getParentFragment() instanceof PanelFragment)) {
                selectionOtherAlbumSetFragment.q(!COUIDarkModeUtil.isNightMode(selectionOtherAlbumSetFragment.getContext()));
                Insets d = qol.d(windowInsetsCompat, true);
                if (selectionOtherAlbumSetFragment.W()) {
                    i = d.bottom;
                }
                selectionOtherAlbumSetFragment.I0(d.left, d.top, d.right, i);
            }
        }
    }

    /* compiled from: SelectionOtherAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionOtherAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment) {
            super(0);
            this.this$0 = selectionOtherAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment = this.this$0;
            int i = SelectionOtherAlbumSetFragment.O0;
            return Boolean.valueOf(selectionOtherAlbumSetFragment.B4());
        }
    }

    /* compiled from: SelectionOtherAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionOtherAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment) {
            super(0);
            this.this$0 = selectionOtherAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionOtherAlbumSetFragment selectionOtherAlbumSetFragment = this.this$0;
            int i = SelectionOtherAlbumSetFragment.O0;
            return Boolean.valueOf(selectionOtherAlbumSetFragment.z4());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    public final int A4(int i) {
        Integer thumbnailType = I4().getThumbnailType();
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
        SelectionAlbumSetViewModel selectionAlbumSetViewModel;
        String str;
        Fragment fragment;
        SelectionAlbumPanelDialog selectionAlbumPanelDialog = null;
        kg8.e("SelectionOtherAlbumSetFragment", "onItemClick: viewData: " + albumViewData, null);
        Context context = getContext();
        if (context != null && !e8k.g() && albumViewData != null) {
            fue b2 = fue.b(albumViewData.getId());
            Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
            wmc h = j45.h(b2);
            if (h != null) {
                RecyclerView recyclerView = this.j0;
                if (recyclerView != null) {
                    qmi.c(recyclerView);
                }
                if ((h.h() & 17179869184L) != 0 && (I4().getMediaType() & 1) == 0) {
                    int i3 = I4().getModelBundle().getInt("not_support_tip_id", 0);
                    if (i3 == 0) {
                        kg8.K("SelectionOtherAlbumSetFragment", "tip id is invalid", null);
                    } else {
                        kim.g(i3);
                    }
                } else if (Intrinsics.areEqual(I4().getFromPath(), albumViewData.getId())) {
                    kim.h(context.getResources().getQuantityString(R$plurals.base_item_already_exist, I4().getMoveCount()));
                } else {
                    AndroidViewModel androidViewModel = this.k0;
                    if (androidViewModel instanceof SelectionAlbumSetViewModel) {
                        selectionAlbumSetViewModel = (SelectionAlbumSetViewModel) androidViewModel;
                    } else {
                        selectionAlbumSetViewModel = null;
                    }
                    if (selectionAlbumSetViewModel != null) {
                        str = SelectionAlbumSetViewModel.C(albumViewData, h);
                    } else {
                        str = null;
                    }
                    String title = albumViewData.getTitle();
                    if (!(title == null || str == null)) {
                        fn0.b(this.N0, this.M0, title, str);
                    }
                    nrj nrj = this.k0;
                    if (nrj != null) {
                        nrj.selectItem(i, true);
                    }
                    Fragment parentFragment = getParentFragment();
                    if (parentFragment != null) {
                        fragment = parentFragment.getParentFragment();
                    } else {
                        fragment = null;
                    }
                    if (fragment instanceof SelectionAlbumPanelDialog) {
                        selectionAlbumPanelDialog = (SelectionAlbumPanelDialog) fragment;
                    }
                    if (selectionAlbumPanelDialog != null) {
                        selectionAlbumPanelDialog.z = true;
                        selectionAlbumPanelDialog.dismiss();
                    }
                }
            }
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
        }
        return arrayList;
    }

    public final SelectAlbumInputData I4() {
        SelectAlbumInputData selectAlbumInputData = this.L0;
        if (selectAlbumInputData != null) {
            return selectAlbumInputData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectAlbumInputData");
        return null;
    }

    public final Context J4() {
        Context requireContext = requireContext();
        Configuration configuration = new Configuration(requireContext().getResources().getConfiguration());
        Rect rect = ogj.f8043a;
        configuration.screenWidthDp = ogj.q(S2());
        Context createConfigurationContext = requireContext.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return createConfigurationContext;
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

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            listViewModel.enterSelectionMode(I4().getSelectionDataId());
        }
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
        this.K0 = J4();
        super.onConfigurationChanged(configuration);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectAlbumInputData selectAlbumInputData;
        String str;
        super.onCreate(bundle);
        this.K0 = J4();
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            selectAlbumInputData = (SelectAlbumInputData) arguments.getParcelable("selectionAlbumData.key");
        } else {
            selectAlbumInputData = null;
        }
        Intrinsics.checkNotNull(selectAlbumInputData);
        Intrinsics.checkNotNullParameter(selectAlbumInputData, "<set-?>");
        this.L0 = selectAlbumInputData;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("create_album_add_type");
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        this.M0 = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString("create_album_res_count");
        }
        if (str2 != null) {
            str3 = str2;
        }
        this.N0 = str3;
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

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void r4() {
        TemplateFragment.a aVar;
        super.r4();
        if (!this.n0 && R3() && (aVar = this.T) != null) {
            aVar.setTitle(getText(R$string.model_other_album));
        }
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void x3() {
    }
}
