package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionAlbumOnlyFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumOnlyFragment;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumFragment;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionAlbumOnlyFragment extends SelectionAlbumFragment {
    public static final /* synthetic */ int W1 = 0;
    public final boolean V1 = true;

    /* compiled from: SelectionAlbumOnlyFragment.kt */
    /* loaded from: classes8.dex */
    public final class a extends TemplateFragment.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void L0() {
            SelectionToolBar selectionToolBar;
            SelectionAlbumOnlyFragment selectionAlbumOnlyFragment = SelectionAlbumOnlyFragment.this;
            TemplateFragment.t3(selectionAlbumOnlyFragment, false);
            int i = SelectionAlbumOnlyFragment.W1;
            COUIToolbar cOUIToolbar = selectionAlbumOnlyFragment.F;
            if (cOUIToolbar instanceof SelectionToolBar) {
                selectionToolBar = (SelectionToolBar) cOUIToolbar;
            } else {
                selectionToolBar = null;
            }
            if (selectionToolBar != null) {
                selectionToolBar.setHavePaddingTop(!(selectionAlbumOnlyFragment.getParentFragment() instanceof PanelFragment));
            }
            FragmentActivity activity = selectionAlbumOnlyFragment.getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void f1(boolean z) {
            int i = SelectionAlbumOnlyFragment.W1;
            COUIToolbar cOUIToolbar = SelectionAlbumOnlyFragment.this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(z);
            }
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void h(boolean z) {
            Integer num;
            int i;
            int i2 = SelectionAlbumOnlyFragment.W1;
            SelectionAlbumOnlyFragment selectionAlbumOnlyFragment = SelectionAlbumOnlyFragment.this;
            AlbumViewData albumViewData = selectionAlbumOnlyFragment.I0;
            if (albumViewData != null) {
                albumViewData.getTitle();
            }
            ListViewModel<Data, TViewData> listViewModel = selectionAlbumOnlyFragment.k0;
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
            selectionAlbumOnlyFragment.j5(i);
            f1(true);
        }

        @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.b, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
        public final void setTitle(CharSequence charSequence) {
            Integer num;
            int i;
            int i2 = SelectionAlbumOnlyFragment.W1;
            SelectionAlbumOnlyFragment selectionAlbumOnlyFragment = SelectionAlbumOnlyFragment.this;
            ListViewModel<Data, TViewData> listViewModel = selectionAlbumOnlyFragment.k0;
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
            selectionAlbumOnlyFragment.j5(i);
        }
    }

    /* compiled from: SelectionAlbumOnlyFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SelectionAlbumOnlyFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionAlbumOnlyFragment selectionAlbumOnlyFragment) {
            super(1);
            this.this$0 = selectionAlbumOnlyFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            TemplateFragment.t3(this.this$0, false);
        }
    }

    /* compiled from: SelectionAlbumOnlyFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ vbb $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(vbb vbb, int i) {
            super(0);
            this.$viewData = vbb;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onItemClick: viewData: " + this.$viewData + ", position:" + this.$position;
        }
    }

    /* compiled from: SelectionAlbumOnlyFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onItemClick: unselectItem but will not notify onSelectionChange";
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final TemplateFragment.b E3() {
        return new a();
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return this.V1;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.areEqual(i5().getFromWhere(), "from_create_alum");
        a5(new AlbumViewData("", 0, i5().getModelType(), false, 0, 0, i5().getTitle(), null, null, null, null, null, 0, 8096, null), new Bundle(i5().getModelBundle()));
        super.W1(view, bundle);
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    /* renamed from: W4 */
    public final void o(int i, vbb vbb, int i2, View view) {
        kg8.c("SelectionAlbumOnlyFragment", 3, new c(vbb, i));
        if (vbb != null) {
            if (i5().getSelectMulti() || i5().getModelBundle().getBoolean("isSupportPreviewPhoto.key")) {
                super.o(i, vbb, i2, view);
                return;
            }
            if (X3(vbb.getPosition())) {
                int position = vbb.getPosition();
                ListViewModel<Data, TViewData> listViewModel = this.k0;
                if (listViewModel != 0) {
                    listViewModel.unselectItem(position, false);
                }
                kg8.c("SelectionAlbumOnlyFragment", 3, d.INSTANCE);
            }
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            t4(vbb.getPosition(), true);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_album_tips;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_album;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new b(this));
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    /* renamed from: j4 */
    public final void onSelectionChange(fue fue, NotifyState notifyState) {
        Integer num;
        int i;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        super.onSelectionChange(fue, notifyState);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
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
        j5(i);
    }

    public final void j5(int i) {
        String str;
        String title = i5().getTitle();
        if (title == null) {
            if (i == 0 || !i5().getSelectMulti()) {
                str = getResources().getString(R$string.base_title_select_image);
            } else {
                str = getResources().getQuantityString(R$plurals.base_title_has_select, i, Integer.valueOf(i));
            }
            title = str;
            Intrinsics.checkNotNull(title);
        }
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(title);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void o3() {
        int i;
        PanelFragment panelFragment;
        super.o3();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            i = listViewModel.getTotalSize();
        } else {
            i = 0;
        }
        if (i == 0 && this.V1) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof PanelFragment) {
                panelFragment = (PanelFragment) parentFragment;
            } else {
                panelFragment = null;
            }
            if (panelFragment != null) {
                panelFragment.dismiss();
            }
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        int i;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        if (isResumed()) {
            menu.clear();
            menuInflater.inflate(R$menu.common_menu_cancel_none, menu);
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                i = listViewModel.getSelectedItemCount();
            } else {
                i = 0;
            }
            j5(i);
        }
    }
}
