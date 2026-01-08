package com.oplus.gallery.albumsetpage.personpet.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lm0;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.otj;
import com.oplus.aiunit.vision.ptj;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.sze;
import com.oplus.aiunit.vision.uze;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetAdapter;
import com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumViewData;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.SelectionPersonPetAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionToolBar;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPersonPetAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/ui/SelectionPersonPetAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class SelectionPersonPetAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int I0 = 0;
    public final Lazy G0 = LazyKt.lazy(h.INSTANCE);
    public SelectAlbumInputData H0;

    /* compiled from: SelectionPersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void L0() {
            SelectionToolBar selectionToolBar;
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = SelectionPersonPetAlbumSetFragment.this;
            TemplateFragment.t3(selectionPersonPetAlbumSetFragment, false);
            int i = SelectionPersonPetAlbumSetFragment.I0;
            COUIToolbar cOUIToolbar = selectionPersonPetAlbumSetFragment.F;
            if (cOUIToolbar instanceof SelectionToolBar) {
                selectionToolBar = (SelectionToolBar) cOUIToolbar;
            } else {
                selectionToolBar = null;
            }
            if (selectionToolBar != null) {
                selectionToolBar.setHavePaddingTop(!(selectionPersonPetAlbumSetFragment.getParentFragment() instanceof PanelFragment));
            }
            FragmentActivity activity = selectionPersonPetAlbumSetFragment.getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void f1(boolean z) {
            int i = SelectionPersonPetAlbumSetFragment.I0;
            COUIToolbar cOUIToolbar = SelectionPersonPetAlbumSetFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(z);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            Integer num;
            int i;
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = SelectionPersonPetAlbumSetFragment.this;
            Resources resources = selectionPersonPetAlbumSetFragment.getResources();
            int i2 = SelectionPersonPetAlbumSetFragment.I0;
            resources.getString(selectionPersonPetAlbumSetFragment.G4());
            ListViewModel<Data, TViewData> listViewModel = selectionPersonPetAlbumSetFragment.k0;
            if (listViewModel != 0) {
                num = Integer.valueOf(listViewModel.getSelectedItemCount());
            } else {
                num = null;
            }
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            selectionPersonPetAlbumSetFragment.H4(i);
            f1(true);
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            Integer num;
            int i;
            int i2 = SelectionPersonPetAlbumSetFragment.I0;
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = SelectionPersonPetAlbumSetFragment.this;
            ListViewModel<Data, TViewData> listViewModel = selectionPersonPetAlbumSetFragment.k0;
            if (listViewModel != 0) {
                num = Integer.valueOf(listViewModel.getSelectedItemCount());
            } else {
                num = null;
            }
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            selectionPersonPetAlbumSetFragment.H4(i);
        }
    }

    /* compiled from: SelectionPersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doViewCreated: arguments KEY_SELECTION_ALBUM_DATA is null!";
        }
    }

    /* compiled from: SelectionPersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionPersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment) {
            super(0);
            this.this$0 = selectionPersonPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = this.this$0;
            int i = SelectionPersonPetAlbumSetFragment.I0;
            return Boolean.valueOf(selectionPersonPetAlbumSetFragment.B4());
        }
    }

    /* compiled from: SelectionPersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionPersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment) {
            super(0);
            this.this$0 = selectionPersonPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = this.this$0;
            int i = SelectionPersonPetAlbumSetFragment.I0;
            return Boolean.valueOf(selectionPersonPetAlbumSetFragment.z4());
        }
    }

    /* compiled from: SelectionPersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionPersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment) {
            super(0);
            this.this$0 = selectionPersonPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = this.this$0;
            int i = SelectionPersonPetAlbumSetFragment.I0;
            return Boolean.valueOf(selectionPersonPetAlbumSetFragment.B4());
        }
    }

    /* compiled from: SelectionPersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionPersonPetAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment) {
            super(0);
            this.this$0 = selectionPersonPetAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = this.this$0;
            int i = SelectionPersonPetAlbumSetFragment.I0;
            return Boolean.valueOf(selectionPersonPetAlbumSetFragment.z4());
        }
    }

    /* compiled from: SelectionPersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends n58 {
        public final /* synthetic */ SelectionPersonPetAlbumSetFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment) {
            super(selectionPersonPetAlbumSetFragment);
            this.b = selectionPersonPetAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = this.b;
            selectionPersonPetAlbumSetFragment.O1(!(selectionPersonPetAlbumSetFragment.getParentFragment() instanceof PanelFragment));
            selectionPersonPetAlbumSetFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionPersonPetAlbumSetFragment selectionPersonPetAlbumSetFragment = this.b;
            int i = 0;
            selectionPersonPetAlbumSetFragment.y(0);
            if (!(selectionPersonPetAlbumSetFragment.getParentFragment() instanceof PanelFragment)) {
                selectionPersonPetAlbumSetFragment.q(!COUIDarkModeUtil.isNightMode(selectionPersonPetAlbumSetFragment.getContext()));
                Insets d = qol.d(windowInsetsCompat, true);
                if (selectionPersonPetAlbumSetFragment.W()) {
                    i = d.bottom;
                }
                selectionPersonPetAlbumSetFragment.I0(d.left, d.top, d.right, i);
            }
        }
    }

    /* compiled from: SelectionPersonPetAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_pet_classify", false, 6));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    public final int A4(int i) {
        return 8;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public final void o(int i, int i2, View view, AlbumViewData albumViewData) {
        ListViewModel<Data, TViewData> listViewModel;
        kg8.c("SelectionPersonPetAlbumSetFragment", 3, new ptj(albumViewData));
        if (albumViewData != null) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            if ((albumViewData instanceof PersonPetAlbumViewData) && (listViewModel = this.k0) != 0) {
                listViewModel.toggleItemSelection(((PersonPetAlbumViewData) albumViewData).getPosition());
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
            arrayList.add(new dbb(PersonPetAlbumViewData.class, new sze(context, this.k0, new c(this), new d(this))));
            arrayList.add(new dbb(AlbumViewData.class, new lm0(context, false, this.k0, new e(this), new f(this), 0, 34)));
        }
        return arrayList;
    }

    public final int G4() {
        if (!((Boolean) this.G0.getValue()).booleanValue()) {
            return R$string.base_select_face_album;
        }
        if (uze.c()) {
            return R$string.choose_pets;
        }
        if (uze.b()) {
            return R$string.base_select_face_album;
        }
        return R$string.choose_people_and_pets;
    }

    public final void H4(int i) {
        String str;
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            if (i == 0) {
                str = getResources().getString(G4());
            } else {
                str = getResources().getQuantityString(R$plurals.base_title_has_select, i, Integer.valueOf(i));
            }
            cOUIToolbar.setTitle(str);
        }
    }

    /* Return type fixed from 'com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter' to match base method */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final BaseListAdapter<AlbumViewData> L3() {
        return new PersonPetAlbumSetAdapter(K3(), new otj(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        jlb U3 = super.U3(context);
        RectF rectF = U3.g;
        rectF.top = context.getResources().getDimension(R$dimen.main_person_album_fragment_item_padding_top);
        rectF.bottom = context.getResources().getDimension(R$dimen.main_person_album_fragment_item_padding_bottom);
        return U3;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        SelectAlbumInputData selectAlbumInputData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        u4(true);
        SelectAlbumInputData selectAlbumInputData2 = null;
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                selectAlbumInputData = (SelectAlbumInputData) arguments.getParcelable("selectionAlbumData.key");
            } else {
                selectAlbumInputData = null;
            }
            if (selectAlbumInputData == null) {
                kg8.H("SelectionPersonPetAlbumSetFragment", 3, b.INSTANCE);
                return;
            }
            Intrinsics.checkNotNull(selectAlbumInputData);
            Intrinsics.checkNotNullParameter(selectAlbumInputData, "<set-?>");
            this.H0 = selectAlbumInputData;
        }
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            ListViewModel.setViewData$default(listViewModel, new AlbumViewData("", 0, "/PersonPet/PersonPetAlbumSet", true, 0, 0, null, null, null, null, null, null, 0, 8160, null), null, 2, null);
        }
        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
        if (listViewModel2 != 0) {
            SelectAlbumInputData selectAlbumInputData3 = this.H0;
            if (selectAlbumInputData3 != null) {
                selectAlbumInputData2 = selectAlbumInputData3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("selectAlbumInputData");
            }
            listViewModel2.enterSelectionMode(selectAlbumInputData2.getSelectionDataId());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(SelectionPersonPetAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new g(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        MenuItem findItem;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            int selectedItemCount = listViewModel.getSelectedItemCount();
            COUIToolbar cOUIToolbar = this.F;
            if (!(cOUIToolbar == null || (findItem = cOUIToolbar.getMenu().findItem(R$id.save)) == null)) {
                boolean z = true;
                if (selectedItemCount <= 1) {
                    z = false;
                }
                findItem.setEnabled(z);
            }
            H4(selectedItemCount);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        if (getContext() != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
            K3().getClass();
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 8);
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(COUIContextUtil.getAttrColor(getContext(), R$attr.gColorPressBackground)));
            listViewModel.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        int i;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        if (isResumed()) {
            menu.clear();
            menuInflater.inflate(R$menu.common_menu_cancel_add, menu);
            MenuItem findItem = menu.findItem(R$id.save);
            int i2 = 0;
            if (findItem != null) {
                ListViewModel<Data, TViewData> listViewModel = this.k0;
                if (listViewModel != 0) {
                    i = listViewModel.getSelectedItemCount();
                } else {
                    i = 0;
                }
                boolean z = true;
                if (i <= 1) {
                    z = false;
                }
                findItem.setEnabled(z);
            }
            ListViewModel<Data, TViewData> listViewModel2 = this.k0;
            if (listViewModel2 != 0) {
                i2 = listViewModel2.getSelectedItemCount();
            }
            H4(i2);
        }
    }
}
