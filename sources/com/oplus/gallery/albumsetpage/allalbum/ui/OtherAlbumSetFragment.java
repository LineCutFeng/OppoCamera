package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.uim;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.yke;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.OtherAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OtherAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/OtherAlbumSetFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOtherAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtherAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/OtherAlbumSetFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1#2:426\n*E\n"})
/* loaded from: classes8.dex */
public class OtherAlbumSetFragment extends BaseAlbumSetFragment {
    public static final /* synthetic */ int J0 = 0;
    public final boolean G0 = true;
    public final boolean H0 = true;
    public final String I0 = "other_album_set_fragment";

    /* compiled from: OtherAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c implements uim.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ uim f13325a;
        public final /* synthetic */ OtherAlbumSetFragment b;

        public c(uim uim, OtherAlbumSetFragment otherAlbumSetFragment) {
            this.f13325a = uim;
            this.b = otherAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.uim.a
        public final void M() {
            int i = 0;
            this.f13325a.b = false;
            int i2 = R$string.base_title_select_album;
            OtherAlbumSetFragment otherAlbumSetFragment = this.b;
            ListViewModel<Data, TViewData> listViewModel = otherAlbumSetFragment.k0;
            if (listViewModel != 0) {
                i = listViewModel.getSelectedItemCount();
            }
            otherAlbumSetFragment.F4(i2, i);
            FragmentActivity activity = otherAlbumSetFragment.getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }
    }

    /* compiled from: OtherAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d implements uim.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ uim f13326a;
        public final /* synthetic */ OtherAlbumSetFragment b;

        public d(uim uim, OtherAlbumSetFragment otherAlbumSetFragment) {
            this.f13326a = uim;
            this.b = otherAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.uim.a
        public final void M() {
            this.f13326a.b = true;
            int i = OtherAlbumSetFragment.J0;
            OtherAlbumSetFragment otherAlbumSetFragment = this.b;
            COUIToolbar cOUIToolbar = otherAlbumSetFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(otherAlbumSetFragment.getString(R$string.model_other_album));
            }
            FragmentActivity activity = otherAlbumSetFragment.getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public void o(int i, int i2, View view, AlbumViewData albumViewData) {
        if (albumViewData != null) {
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                qmi.c(recyclerView);
            }
            if (!this.n0) {
                g2("2006002");
                fn0.d("not_commonly_used_album_set_page", albumViewData.getId(), albumViewData.getTitle(), BaseListFragment.x4(albumViewData));
                fn0.c(null, null, albumViewData.getTitle(), null, null, null, null, null, String.valueOf(albumViewData.getTotalCount()), 763);
            }
            if (this.n0 || !Intrinsics.areEqual(albumViewData.getModelType(), "/Local/CardCaseAlbum")) {
                super.o(i, i2, view, albumViewData);
                return;
            }
            pkh pkh = new pkh("router://main/card_case_fragment");
            int[] iArr = BaseFragment.B;
            Bundle bundle = new Bundle();
            bundle.putParcelable("albumViewData.key", albumViewData);
            BaseFragment.D2(this, null, 0, pkh, null, null, bundle, iArr, 27);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    public void G4() {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            ListViewModel.setViewData$default(listViewModel, new AlbumViewData("", 0, "/Local/OtherAlbumSet", true, 0, 0, "", null, null, null, null, null, 0, 8064, null), null, 2, null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        if (com.oplus.aiunit.vision.hma.k(r4) == true) goto L_0x0025;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H4() {
        /*
            r4 = this;
            com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView r0 = r4.Q2()
            if (r0 == 0) goto L_0x003b
            android.view.Menu r0 = r0.getMenu()
            if (r0 == 0) goto L_0x003b
            int r1 = com.oplus.gallery.basebiz.R$id.action_move_to_sidepane
            android.view.MenuItem r1 = r0.findItem(r1)
            r2 = 0
            if (r1 != 0) goto L_0x0016
            goto L_0x0028
        L_0x0016:
            com.oplus.aiunit.vision.fma r4 = r4.Z2()
            if (r4 == 0) goto L_0x0024
            boolean r4 = com.oplus.aiunit.vision.hma.k(r4)
            r3 = 1
            if (r4 != r3) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r3 = r2
        L_0x0025:
            r1.setVisible(r3)
        L_0x0028:
            int r4 = com.oplus.gallery.basebiz.R$id.action_encrypt_album
            android.view.MenuItem r4 = r0.findItem(r4)
            if (r4 != 0) goto L_0x0031
            goto L_0x003b
        L_0x0031:
            r0 = 6
            java.lang.String r1 = "feature_is_support_album_safe_box"
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r1, r2, r0)
            r4.setVisible(r0)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment.H4():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return this.H0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.t9e
    public final void O(ju5 ju5, ju5 ju52) {
        OtherAlbumSetViewModel otherAlbumSetViewModel;
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof OtherAlbumSetViewModel) {
            otherAlbumSetViewModel = (OtherAlbumSetViewModel) androidViewModel;
        } else {
            otherAlbumSetViewModel = null;
        }
        if (otherAlbumSetViewModel != null) {
            otherAlbumSetViewModel.notifyUserOrderUpdated(ju5, ju52);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.main_selection_album_set_hidemode_split_tab;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean T3() {
        return this.G0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        jlb U3 = super.U3(context);
        RectF rectF = U3.g;
        rectF.top = context.getResources().getDimension(R$dimen.main_other_album_set_fragment_item_view_top_gap);
        rectF.bottom = context.getResources().getDimension(R$dimen.main_other_album_set_fragment_item_view_bottom_gap);
        return U3;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        G4();
        u4(false);
        this.E0 = false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        H4();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        throw null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(OtherAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void f4() {
        super.f4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            c cVar = new c(a3, this);
            Intrinsics.checkNotNullParameter(cVar, "toolbarAnimationListener");
            a3.f10829a = cVar;
            a3.b();
        }
        O3().X(true);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "not_commonly_used_album_set_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void g4() {
        Menu menu;
        super.g4();
        uim a3 = a3();
        if (a3 != null) {
            a3.a();
            d dVar = new d(a3, this);
            Intrinsics.checkNotNullParameter(dVar, "toolbarAnimationListener");
            a3.f10829a = dVar;
            a3.b();
        }
        BottomNavigationView Q2 = Q2();
        if (!(Q2 == null || (menu = Q2.getMenu()) == null)) {
            MenuItem findItem = menu.findItem(R$id.action_recycle_album);
            if (findItem.isEnabled()) {
                findItem.setEnabled(false);
            }
            MenuItem findItem2 = menu.findItem(R$id.action_rename_album);
            if (findItem2.isEnabled()) {
                findItem2.setEnabled(false);
            }
            MenuItem findItem3 = menu.findItem(R$id.action_move_to_sidepane);
            if (findItem3.isEnabled()) {
                findItem3.setEnabled(false);
            }
            MenuItem findItem4 = menu.findItem(R$id.action_encrypt_album);
            if (findItem4.isEnabled()) {
                findItem4.setEnabled(false);
            }
        }
        O3().X(false);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        String str;
        BottomMenuHelper bottomMenuHelper;
        BottomMenuHelper bottomMenuHelper2;
        fue fue;
        Set<fue> selectedItems;
        List list;
        AllAlbumSetViewModel allAlbumSetViewModel;
        BottomMenuHelper bottomMenuHelper3;
        AllAlbumSetViewModel allAlbumSetViewModel2;
        String str2;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        super.j3(menuItem);
        if (this.D0 != null) {
            String str3 = this.I0;
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            SortableAlbumSetModel sortableAlbumSetModel = null;
            if (listViewModel != 0) {
                str = listViewModel.getTrackPath();
            } else {
                str = null;
            }
            g2("2006002");
            TrackCallerEntry trackCallerEntry = new TrackCallerEntry(str3, str, null, null, "not_commonly_used_album_set_page", 12, null);
            int itemId = menuItem.getItemId();
            if (itemId == R$id.action_recycle_album) {
                BottomMenuHelper bottomMenuHelper4 = this.D0;
                if (bottomMenuHelper4 != null) {
                    AndroidViewModel androidViewModel = this.k0;
                    if (androidViewModel instanceof AllAlbumSetViewModel) {
                        allAlbumSetViewModel2 = (AllAlbumSetViewModel) androidViewModel;
                    } else {
                        allAlbumSetViewModel2 = null;
                    }
                    if (allAlbumSetViewModel2 != null) {
                        str2 = allAlbumSetViewModel2.getSelectSingleAlbumName();
                    } else {
                        str2 = null;
                    }
                    Lifecycle lifecycle = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    BottomMenuHelper.D(bottomMenuHelper4, "action_recycle_album", 0, null, trackCallerEntry, false, str2, null, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment.a
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                            invoke((List<fue>) list2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list2, int i) {
                            int i2 = OtherAlbumSetFragment.J0;
                            ((OtherAlbumSetFragment) this.receiver).i4(i, list2);
                        }
                    }), 174);
                }
            } else if (itemId == R$id.action_move_to_sidepane) {
                AndroidViewModel androidViewModel2 = this.k0;
                if (androidViewModel2 instanceof AllAlbumSetViewModel) {
                    allAlbumSetViewModel = (AllAlbumSetViewModel) androidViewModel2;
                } else {
                    allAlbumSetViewModel = null;
                }
                if (allAlbumSetViewModel != null && (bottomMenuHelper3 = this.D0) != null) {
                    MoveAlbumAction$OperationType moveAlbumAction$OperationType = MoveAlbumAction$OperationType.MOVE_TO_SIDEPANE;
                    Set<fue> selectedItems2 = allAlbumSetViewModel.getSelectedItems();
                    SortableAlbumSetModel E = allAlbumSetViewModel.E();
                    if (E instanceof AlbumMovable) {
                        sortableAlbumSetModel = E;
                    }
                    bottomMenuHelper3.w(moveAlbumAction$OperationType, selectedItems2, sortableAlbumSetModel, trackCallerEntry, null);
                }
            } else if (itemId == R$id.action_rename_album) {
                if (!e8k.g()) {
                    fn0.g(null, null, "24", null, null, null, null, null, null, null, null, 8183);
                    Context context = getContext();
                    if (context != null && (bottomMenuHelper2 = this.D0) != null) {
                        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
                        if (!(listViewModel2 == 0 || (selectedItems = listViewModel2.getSelectedItems()) == null || (list = CollectionsKt.toList(selectedItems)) == null)) {
                            if (!(!list.isEmpty())) {
                                list = null;
                            }
                            if (list != null) {
                                fue = (fue) list.get(0);
                                Lazy<Integer> lazy = BottomMenuHelper.o;
                                bottomMenuHelper2.B(context, trackCallerEntry, null, fue);
                            }
                        }
                        fue = null;
                        Lazy<Integer> lazy = BottomMenuHelper.o;
                        bottomMenuHelper2.B(context, trackCallerEntry, null, fue);
                    }
                }
            } else if (itemId == R$id.action_encrypt_album && !e8k.g() && (bottomMenuHelper = this.D0) != null) {
                Context context2 = getContext();
                Lifecycle lifecycle2 = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                Lifecycle lifecycle3 = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle3, "<get-lifecycle>(...)");
                bottomMenuHelper.n(context2, lifecycle2, trackCallerEntry, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle3, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment.b
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                        invoke((List<fue>) list2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list2, int i) {
                        int i2 = OtherAlbumSetFragment.J0;
                        ((OtherAlbumSetFragment) this.receiver).i4(i, list2);
                    }
                }));
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void k3(int i) {
        boolean z;
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            if (i != recyclerView.getPaddingBottom()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                recyclerView = null;
            }
            if (recyclerView != null) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x009d  */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k4() {
        /*
            r9 = this;
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r0 = r9.k0
            r1 = 0
            if (r0 == 0) goto L_0x000a
            int r0 = r0.getSelectedItemCount()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            int r2 = com.oplus.gallery.basebiz.R$string.model_other_album
            java.lang.String r2 = r9.getString(r2)
            com.coui.appcompat.toolbar.COUIToolbar r3 = r9.F
            r4 = 0
            if (r3 == 0) goto L_0x001b
            java.lang.CharSequence r3 = r3.getTitle()
            goto L_0x001c
        L_0x001b:
            r3 = r4
        L_0x001c:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L_0x0027
            int r2 = com.oplus.gallery.basebiz.R$string.base_title_select_album
            r9.F4(r2, r0)
        L_0x0027:
            com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView r2 = r9.Q2()
            if (r2 == 0) goto L_0x00ea
            android.view.Menu r2 = r2.getMenu()
            if (r2 == 0) goto L_0x00ea
            r3 = 1
            if (r0 < r3) goto L_0x0038
            r5 = r3
            goto L_0x0039
        L_0x0038:
            r5 = r1
        L_0x0039:
            int r6 = com.oplus.gallery.basebiz.R$id.action_recycle_album
            android.view.MenuItem r6 = r2.findItem(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            boolean r7 = r6.isEnabled()
            if (r7 == r5) goto L_0x004b
            r6.setEnabled(r5)
        L_0x004b:
            int r6 = com.oplus.gallery.basebiz.R$id.action_encrypt_album
            android.view.MenuItem r6 = r2.findItem(r6)
            if (r6 == 0) goto L_0x005f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            boolean r7 = r6.isEnabled()
            if (r7 == r5) goto L_0x005f
            r6.setEnabled(r5)
        L_0x005f:
            int r6 = com.oplus.gallery.basebiz.R$id.action_move_to_sidepane
            android.view.MenuItem r6 = r2.findItem(r6)
            if (r5 == 0) goto L_0x008c
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r5 = r9.k0
            if (r5 == 0) goto L_0x008c
            java.util.Set r7 = r5.getSelectedItems()
            java.util.List r7 = kotlin.collections.CollectionsKt.toList(r7)
            boolean r8 = r5 instanceof com.oplus.gallery.albumsetpage.allalbum.viewmodel.OtherAlbumSetViewModel
            if (r8 == 0) goto L_0x007a
            com.oplus.gallery.albumsetpage.allalbum.viewmodel.OtherAlbumSetViewModel r5 = (com.oplus.gallery.albumsetpage.allalbum.viewmodel.OtherAlbumSetViewModel) r5
            goto L_0x007b
        L_0x007a:
            r5 = r4
        L_0x007b:
            if (r5 == 0) goto L_0x008c
            java.lang.String r8 = "paths"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r8)
            com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel r5 = r5.E()
            boolean r5 = r5.canMoveInSidePane(r7)
            goto L_0x008d
        L_0x008c:
            r5 = r1
        L_0x008d:
            r6.setEnabled(r5)
            if (r0 != r3) goto L_0x0094
            r0 = r3
            goto L_0x0095
        L_0x0094:
            r0 = r1
        L_0x0095:
            int r5 = com.oplus.gallery.basebiz.R$id.action_rename_album
            android.view.MenuItem r2 = r2.findItem(r5)
            if (r0 == 0) goto L_0x00e7
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r9 = r9.k0
            if (r9 == 0) goto L_0x00e5
            java.util.Set r9 = r9.getSelectedItems()
            java.util.List r9 = kotlin.collections.CollectionsKt.toList(r9)
            r5 = r9
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r3 = r3 ^ r5
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x00c1
            goto L_0x00c2
        L_0x00c1:
            r9 = r4
        L_0x00c2:
            if (r9 == 0) goto L_0x00e3
            java.lang.Object r9 = r9.get(r1)
            com.oplus.aiunit.vision.fue r9 = (com.oplus.aiunit.vision.fue) r9
            com.oplus.gallery.business_lib.model.data.base.MediaObject r9 = r9.f()
            boolean r3 = r9 instanceof com.oplus.aiunit.vision.shc
            if (r3 == 0) goto L_0x00d5
            r4 = r9
            com.oplus.aiunit.vision.shc r4 = (com.oplus.aiunit.vision.shc) r4
        L_0x00d5:
            if (r4 == 0) goto L_0x00db
            boolean r1 = com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils.g(r4)
        L_0x00db:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r1)
            boolean r1 = r9.booleanValue()
        L_0x00e3:
            r0.element = r1
        L_0x00e5:
            boolean r1 = r0.element
        L_0x00e7:
            r2.setEnabled(r1)
        L_0x00ea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment.k4():void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        COUITextView cOUITextView;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.clearMenu();
            }
            if (this.n0) {
                COUIToolbar cOUIToolbar2 = this.F;
                if (cOUIToolbar2 != null) {
                    cOUIToolbar2.setIsTitleCenterStyle(true);
                }
                TemplateFragment.t3(this, false);
                menuInflater.inflate(R$menu.base_opt_album_cancel, menu);
                MenuItem findItem = menu.findItem(R$id.action_cancel);
                if (findItem != null) {
                    View actionView = findItem.getActionView();
                    if (actionView instanceof COUITextView) {
                        cOUITextView = (COUITextView) actionView;
                    } else {
                        cOUITextView = null;
                    }
                    if (cOUITextView != null) {
                        cOUITextView.setOnClickListener(new yke(0, this, findItem));
                        return;
                    }
                    return;
                }
                return;
            }
            TemplateFragment.t3(this, true);
            COUIToolbar cOUIToolbar3 = this.F;
            if (cOUIToolbar3 != null) {
                cOUIToolbar3.setIsTitleCenterStyle(false);
            }
            menuInflater.inflate(R$menu.main_opt_other_album_set, menu);
            E4();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R$id.edit_album) {
            fn0.c(null, null, null, null, null, "2", null, null, null, 991);
            D3();
        } else if (itemId == R$id.action_cancel) {
            exitSelectionMode();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        super.onPrepareOptionsMenu(menu);
        MenuItem findItem = menu.findItem(R$id.edit_album);
        if (findItem != null) {
            findItem.setVisible(!this.n0);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0012, code lost:
        if (r0.O == true) goto L_0x0016;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onStatusBarClicked() {
        /*
            r3 = this;
            com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter r0 = r3.O3()
            boolean r1 = r0 instanceof com.oplus.gallery.business_lib.drag.DraggableListAdapter
            r2 = 0
            if (r1 == 0) goto L_0x000c
            com.oplus.gallery.business_lib.drag.DraggableListAdapter r0 = (com.oplus.gallery.business_lib.drag.DraggableListAdapter) r0
            goto L_0x000d
        L_0x000c:
            r0 = r2
        L_0x000d:
            if (r0 == 0) goto L_0x0015
            boolean r0 = r0.O
            r1 = 1
            if (r0 != r1) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r1 = 0
        L_0x0016:
            if (r1 == 0) goto L_0x0021
            java.lang.String r3 = "OtherAlbumSetFragment"
            java.lang.String r0 = "onStatusBarClicked. isDragging. skip"
            com.oplus.aiunit.vision.kg8.e(r3, r0, r2)
            return
        L_0x0021:
            super.onStatusBarClicked()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment.onStatusBarClicked():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void r4() {
        TemplateFragment.a aVar;
        super.r4();
        if (!this.n0 && R3() && (aVar = this.T) != null) {
            aVar.setTitle(getText(R$string.model_other_album));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void x3() {
        super.x3();
        H4();
    }
}
