package com.oplus.gallery.albumsetpage.selection.albums.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.fok;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import com.oplus.gallery.business_lib.R$id;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionAlbumPanelDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/albums/ui/SelectionAlbumPanelDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionAlbumPanelDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumPanelDialog.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/SelectionAlbumPanelDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n766#2:302\n857#2,2:303\n*S KotlinDebug\n*F\n+ 1 SelectionAlbumPanelDialog.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/SelectionAlbumPanelDialog\n*L\n237#1:302\n237#1:303,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionAlbumPanelDialog extends PanelDialog implements hbe<fue> {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public int B;
    public SelectAlbumInputData r;
    public final Lazy s = LazyKt.lazy(new a(this));
    public String t = "";
    public String u = "";
    public String v = "";
    public final sue w = new sue();
    public l58 x;
    public boolean y;
    public boolean z;

    /* compiled from: SelectionAlbumPanelDialog.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionAlbumPanelDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionAlbumPanelDialog selectionAlbumPanelDialog) {
            super(0);
            this.this$0 = selectionAlbumPanelDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIThemeUtils.getThemeAttrColor(this.this$0.getContext(), R$attr.couiColorBackgroundElevatedWithCard));
        }
    }

    public SelectionAlbumPanelDialog() {
        setIsShowInMaxHeight(true);
    }

    public final void U1() {
        Bundle bundle;
        sue sue = this.w;
        if (sue.p(false).isEmpty()) {
            kg8.o("SelectionPanelDialog", "onOptionsItemSelected: select none, but click save !", null);
            bundle = BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, 0));
        } else if (W1().getSelectMulti()) {
            this.z = true;
            dismiss();
            Set<fue> p = sue.p(false);
            ArrayList arrayList = new ArrayList();
            for (Object obj : p) {
                if (!sue.B((fue) obj)) {
                    arrayList.add(obj);
                }
            }
            bundle = uic.a(FontsContractCompat.Columns.RESULT_CODE, -1);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((fue) it.next()).toString());
            }
            bundle.putStringArray("result_data_list", (String[]) arrayList2.toArray(new String[0]));
        } else {
            bundle = BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, -1), TuplesKt.to("result_type", 0), TuplesKt.to("result_data", ((fue) CollectionsKt.first(sue.p(false))).toString()));
        }
        this.y = true;
        FragmentKt.setFragmentResult(this, this.t, bundle);
        dismiss();
    }

    public final int V1() {
        return ((Number) this.s.getValue()).intValue();
    }

    public final SelectAlbumInputData W1() {
        SelectAlbumInputData selectAlbumInputData = this.r;
        if (selectAlbumInputData != null) {
            return selectAlbumInputData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectAlbumInputData");
        return null;
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, com.coui.appcompat.panel.COUIBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        if ((!this.y || !this.z) && !this.A) {
            StringBuilder sb = new StringBuilder("dismiss: isAlreadySetFragmentResult=");
            sb.append(this.y);
            sb.append(",shouldDismiss=");
            k3c.a(sb, this.z, "SelectionPanelDialog", null);
            return;
        }
        super.dismiss();
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectAlbumInputData selectAlbumInputData;
        String str;
        String str2;
        String str3;
        Fragment fragment;
        super.onCreate(bundle);
        kg8.e("SelectionPanelDialog", "onCreate: " + bundle, null);
        if (bundle != null) {
            this.A = true;
            dismiss();
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectAlbumInputData = (SelectAlbumInputData) arguments.getParcelable("selectionAlbumData.key");
        } else {
            selectAlbumInputData = null;
        }
        if (selectAlbumInputData == null) {
            kg8.K("SelectionPanelDialog", "onCreate: arguments is null!", null);
            this.A = true;
            dismiss();
            return;
        }
        Intrinsics.checkNotNullParameter(selectAlbumInputData, "<set-?>");
        this.r = selectAlbumInputData;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
        uaa uaa = (uaa) activity;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        l58 l58 = new l58(parentFragmentManager, uaa.d());
        FragmentManager parentFragmentManager2 = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager2, "getParentFragmentManager(...)");
        String tag = getTag();
        Intrinsics.checkNotNull(tag);
        i58.b(parentFragmentManager2, this, true, tag, uaa.c(0), null, l58);
        this.x = l58;
        String tag2 = getTag();
        Intrinsics.checkNotNull(tag2);
        uaa.s(new StackEntry(tag2));
        int selectionDataId = W1().getSelectionDataId();
        sue sue = this.w;
        if (selectionDataId == -1) {
            W1().setSelectionDataId(sue.y(-1));
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.putParcelable("selectionAlbumData.key", W1());
            }
        } else {
            sue.y(W1().getSelectionDataId());
        }
        sue.h(this);
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str = arguments3.getString("request_key");
        } else {
            str = null;
        }
        String str4 = "";
        if (str == null) {
            str = str4;
        }
        this.t = str;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str2 = arguments4.getString("create_album_add_type");
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = str4;
        }
        this.u = str2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str3 = arguments5.getString("create_album_res_count");
        } else {
            str3 = null;
        }
        if (str3 != null) {
            str4 = str3;
        }
        this.v = str4;
        if (Intrinsics.areEqual(W1().getModelType(), "/PersonPet/PersonPetAlbumSet")) {
            fragment = i58.a(new pkh("router://base/selection_person_pet_album_set_fragment"));
            if (fragment != null) {
                fragment.setArguments(getArguments());
                Integer valueOf = Integer.valueOf(V1());
                Integer valueOf2 = Integer.valueOf(V1());
                PanelFragment panelFragment = new PanelFragment();
                PanelFragment.access$600(panelFragment, fragment);
                panelFragment.setToolbarEnable(false);
                panelFragment.setTitle(null);
                panelFragment.setPreventDismissEnable(false);
                PanelFragment.access$700(panelFragment, false);
                panelFragment.setMenuLayoutId(0);
                panelFragment.setDragViewVisibility(4);
                panelFragment.setBackgroundColor(valueOf);
                panelFragment.setNavColor(valueOf2);
                S1(panelFragment);
                setFirstShowCollapsed(false);
                setSkipCollapsed(true);
                setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(getActivity(), false));
                setHasOptionsMenu(true);
            }
            fragment = null;
            Integer valueOf = Integer.valueOf(V1());
            Integer valueOf2 = Integer.valueOf(V1());
            PanelFragment panelFragment = new PanelFragment();
            PanelFragment.access$600(panelFragment, fragment);
            panelFragment.setToolbarEnable(false);
            panelFragment.setTitle(null);
            panelFragment.setPreventDismissEnable(false);
            PanelFragment.access$700(panelFragment, false);
            panelFragment.setMenuLayoutId(0);
            panelFragment.setDragViewVisibility(4);
            panelFragment.setBackgroundColor(valueOf);
            panelFragment.setNavColor(valueOf2);
            S1(panelFragment);
            setFirstShowCollapsed(false);
            setSkipCollapsed(true);
            setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(getActivity(), false));
            setHasOptionsMenu(true);
        }
        fragment = i58.a(new pkh("router://base/selection_album_set_fragment"));
        if (fragment != null) {
            fragment.setArguments(getArguments());
            Integer valueOf = Integer.valueOf(V1());
            Integer valueOf2 = Integer.valueOf(V1());
            PanelFragment panelFragment = new PanelFragment();
            PanelFragment.access$600(panelFragment, fragment);
            panelFragment.setToolbarEnable(false);
            panelFragment.setTitle(null);
            panelFragment.setPreventDismissEnable(false);
            PanelFragment.access$700(panelFragment, false);
            panelFragment.setMenuLayoutId(0);
            panelFragment.setDragViewVisibility(4);
            panelFragment.setBackgroundColor(valueOf);
            panelFragment.setNavColor(valueOf2);
            S1(panelFragment);
            setFirstShowCollapsed(false);
            setSkipCollapsed(true);
            setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(getActivity(), false));
            setHasOptionsMenu(true);
        }
        fragment = null;
        Integer valueOf = Integer.valueOf(V1());
        Integer valueOf2 = Integer.valueOf(V1());
        PanelFragment panelFragment = new PanelFragment();
        PanelFragment.access$600(panelFragment, fragment);
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        PanelFragment.access$700(panelFragment, false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(4);
        panelFragment.setBackgroundColor(valueOf);
        panelFragment.setNavColor(valueOf2);
        S1(panelFragment);
        setFirstShowCollapsed(false);
        setSkipCollapsed(true);
        setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(getActivity(), false));
        setHasOptionsMenu(true);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.Fragment
    public final void onDestroy() {
        l58 l58;
        super.onDestroy();
        FragmentActivity activity = getActivity();
        boolean z = false;
        if (activity != null && activity.isDestroyed()) {
            z = true;
        }
        if (!z && (l58 = this.x) != null) {
            l58.b();
        }
        sue sue = this.w;
        sue.w(this);
        sue.j();
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
        String tag = getTag();
        Intrinsics.checkNotNull(tag);
        uaa.a.b((uaa) activity, tag, 0, true, false, 10);
        if (!this.y) {
            FragmentKt.setFragmentResult(this, this.t, BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, 0)));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R$id.cancel) {
            super.dismiss();
            return true;
        } else if (itemId != com.oplus.gallery.basebiz.R$id.save) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            U1();
            return true;
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
    }

    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(Object obj, NotifyState notifyState) {
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        if (!W1().getSelectMulti() && sla.a.b(this.w, 0, false, 3) > 0) {
            U1();
        }
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = new fok(this);
        super.onViewCreated(view, bundle);
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
    }
}
