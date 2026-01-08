package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.core.os.BundleKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.ntj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.w6j;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import com.oplus.gallery.business_lib.R$id;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPreviewPanelDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewPanelDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionPreviewPanelDialog extends PanelDialog {
    public SelectInputData r;
    public l58 t;
    public final sue s = new sue();
    public String u = "";
    public final ntj v = new ntj();
    public final Lazy w = LazyKt.lazy(new a(this));

    /* compiled from: SelectionPreviewPanelDialog.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionPreviewPanelDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionPreviewPanelDialog selectionPreviewPanelDialog) {
            super(0);
            this.this$0 = selectionPreviewPanelDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIThemeUtils.getThemeAttrColor(this.this$0.getContext(), R$attr.couiColorBackgroundElevatedWithCard));
        }
    }

    public SelectionPreviewPanelDialog() {
        setIsShowInMaxHeight(true);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        String str;
        SelectInputData selectInputData2;
        super.onCreate(bundle);
        kg8.e("SelectionPreviewPanelDialog", "onCreate: " + bundle, null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key");
        } else {
            selectInputData = null;
        }
        if (selectInputData == null) {
            kg8.K("SelectionPreviewPanelDialog", "onCreate: arguments is null!", null);
            dismiss();
            return;
        }
        this.r = selectInputData;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("request_key");
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.u = str;
        SelectInputData selectInputData3 = this.r;
        if (selectInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData3 = null;
        }
        this.v.a(selectInputData3);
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
        this.t = l58;
        String tag2 = getTag();
        Intrinsics.checkNotNull(tag2);
        uaa.s(new StackEntry(tag2));
        sue sue = this.s;
        SelectInputData selectInputData4 = this.r;
        if (selectInputData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData4 = null;
        }
        sue.y(selectInputData4.getSelectionDataId());
        Fragment a2 = i58.a(new pkh("router://main/selection_preview_panel_fragment"));
        if (a2 != null) {
            Pair[] pairArr = new Pair[3];
            SelectInputData selectInputData5 = this.r;
            if (selectInputData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData2 = null;
            } else {
                selectInputData2 = selectInputData5;
            }
            SelectInputData selectInputData6 = this.r;
            if (selectInputData6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData6 = null;
            }
            pairArr[0] = TuplesKt.to("selectionData.key", selectInputData2.copy((r50 & 1) != 0 ? selectInputData2.selectMode : 0, (r50 & 2) != 0 ? selectInputData2.selectMulti : false, (r50 & 4) != 0 ? selectInputData2.canShowChecked : false, (r50 & 8) != 0 ? selectInputData2.selectType : 0, (r50 & 16) != 0 ? selectInputData2.countAtLeast : 0, (r50 & 32) != 0 ? selectInputData2.countAtMost : 0, (r50 & 64) != 0 ? selectInputData2.countAtLeastHintResId : 0, (r50 & 128) != 0 ? selectInputData2.countAtMostHintResId : 0, (r50 & 256) != 0 ? selectInputData2.minVideoDurationHintResId : 0, (r50 & 512) != 0 ? selectInputData2.placeHolderResId : 0, (r50 & 1024) != 0 ? selectInputData2.maxSizeLimit : 0, (r50 & 2048) != 0 ? selectInputData2.imageMaxSizeLimit : 0, (r50 & 4096) != 0 ? selectInputData2.videoMaxSizeLimit : 0, (r50 & 8192) != 0 ? selectInputData2.title : null, (r50 & 16384) != 0 ? selectInputData2.selectionDataId : selectInputData6.getSelectionDataId(), (r50 & 32768) != 0 ? selectInputData2.thumbnailType : null, (r50 & 65536) != 0 ? selectInputData2.selectionModelType : null, (r50 & 131072) != 0 ? selectInputData2.selectionModelBundle : null, (r50 & 262144) != 0 ? selectInputData2.modelType : null, (r50 & 524288) != 0 ? selectInputData2.modelBundle : null, (r50 & 1048576) != 0 ? selectInputData2.fromWhere : null, (r50 & 2097152) != 0 ? selectInputData2.pathStr : null, (r50 & 4194304) != 0 ? selectInputData2.filterLocalFile : false, (r50 & 8388608) != 0 ? selectInputData2.minVideoDuration : 0, (r50 & 16777216) != 0 ? selectInputData2.maxOliveDuration : 0, (r50 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? selectInputData2.isForceDarkTheme : false, (r50 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? selectInputData2.finishPreviewPageWhenDestroy : false));
            SelectInputData selectInputData7 = this.r;
            if (selectInputData7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData7 = null;
            }
            pairArr[1] = TuplesKt.to("selectionId.key", Integer.valueOf(selectInputData7.getSelectionDataId()));
            SelectInputData selectInputData8 = this.r;
            if (selectInputData8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData8 = null;
            }
            pairArr[2] = TuplesKt.to("selectionFromWhere.key", selectInputData8.getFromWhere());
            a2.setArguments(BundleKt.bundleOf(pairArr));
        } else {
            a2 = null;
        }
        Integer valueOf = Integer.valueOf(((Number) this.w.getValue()).intValue());
        PanelFragment panelFragment = new PanelFragment();
        panelFragment.setContentFragment(a2);
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        panelFragment.setDefaultMenuEnable(false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(4);
        panelFragment.setBackgroundColor(valueOf);
        panelFragment.setNavColor(null);
        S1(panelFragment);
        setFirstShowCollapsed(false);
        setSkipCollapsed(true);
        setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(getActivity(), false));
        setHasOptionsMenu(true);
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        kg8.e("SelectionPreviewPanelDialog", "onCreateOptionsMenu: <SelectionPreviewPanelDialog>", null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (r0.isDestroyed() == true) goto L_0x0012;
     */
    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDestroy() {
        /*
            r8 = this;
            super.onDestroy()
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r0 == 0) goto L_0x0011
            boolean r0 = r0.isDestroyed()
            r1 = 1
            if (r0 != r1) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r1 = 0
        L_0x0012:
            if (r1 != 0) goto L_0x001b
            com.oplus.aiunit.vision.l58 r0 = r8.t
            if (r0 == 0) goto L_0x001b
            r0.b()
        L_0x001b:
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            java.lang.String r1 = "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            r2 = r0
            com.oplus.aiunit.vision.uaa r2 = (com.oplus.aiunit.vision.uaa) r2
            java.lang.String r3 = r8.getTag()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r4 = 0
            r5 = 1
            r6 = 0
            r7 = 10
            com.oplus.aiunit.vision.uaa.a.b(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewPanelDialog.onDestroy():void");
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        if (menuItem.getItemId() != R$id.cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        dismiss();
        return true;
    }
}
