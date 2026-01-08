package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.mtj;
import com.oplus.aiunit.vision.ntj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sok;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPanelDialog;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$attr;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionPanelDialog.kt */
@w6j
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionPanelDialog;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelDialog;", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionPanelDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPanelDialog.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionPanelDialog\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,328:1\n48#2,11:329\n*S KotlinDebug\n*F\n+ 1 SelectionPanelDialog.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionPanelDialog\n*L\n203#1:329,11\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionPanelDialog extends PanelDialog implements hbe<fue> {
    public static final /* synthetic */ int C = 0;
    public PanelFragment A;
    public int B;
    public SelectInputData r;
    public l58 w;
    public Bundle x;
    public boolean z;
    public final Lazy s = LazyKt.lazy(new d(this));
    public final Lazy t = LazyKt.lazy(new c(this));
    public String u = "";
    public final sue v = new sue();
    public final ntj y = new ntj();

    /* compiled from: SelectionPanelDialog.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* compiled from: SelectionPanelDialog.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ boolean $executeAnim;
        final /* synthetic */ SelectionPanelDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionPanelDialog selectionPanelDialog, boolean z) {
            super(1);
            this.this$0 = selectionPanelDialog;
            this.$executeAnim = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            SelectionPanelDialog selectionPanelDialog = this.this$0;
            selectionPanelDialog.x = bundle;
            selectionPanelDialog.dismiss(this.$executeAnim);
        }
    }

    /* compiled from: SelectionPanelDialog.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionPanelDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionPanelDialog selectionPanelDialog) {
            super(0);
            this.this$0 = selectionPanelDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIThemeUtils.getThemeAttrColor(this.this$0.getContext(), R$attr.couiColorSurface));
        }
    }

    /* compiled from: SelectionPanelDialog.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionPanelDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionPanelDialog selectionPanelDialog) {
            super(0);
            this.this$0 = selectionPanelDialog;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(COUIThemeUtils.getThemeAttrColor(this.this$0.getContext(), R$attr.couiColorBackgroundElevatedWithCard));
        }
    }

    public SelectionPanelDialog() {
        setIsShowInMaxHeight(true);
    }

    public final void U1(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            Bundle arguments = getArguments();
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            SelectInputData selectInputData = this.r;
            if (selectInputData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData = null;
            }
            this.y.b(new ntj.a(activity, lifecycle, arguments, resources, selectInputData, this.v), a.INSTANCE, new b(this, z));
        }
    }

    public final void V1(BaseFragment baseFragment) {
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.B++;
        Integer valueOf = Integer.valueOf(((Number) this.s.getValue()).intValue());
        PanelFragment panelFragment = new PanelFragment();
        PanelFragment.access$600(panelFragment, baseFragment);
        panelFragment.setToolbarEnable(false);
        panelFragment.setTitle(null);
        panelFragment.setPreventDismissEnable(false);
        PanelFragment.access$700(panelFragment, false);
        panelFragment.setMenuLayoutId(0);
        panelFragment.setDragViewVisibility(4);
        panelFragment.setBackgroundColor(valueOf);
        panelFragment.setNavColor(null);
        panelFragment.setDialogOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.jtj
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                int i2 = SelectionPanelDialog.C;
                SelectionPanelDialog selectionPanelDialog = SelectionPanelDialog.this;
                Intrinsics.checkNotNullParameter(selectionPanelDialog, "this$0");
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                selectionPanelDialog.backToFirstPanel();
                return true;
            }
        });
        replacePanelFragment(panelFragment);
    }

    public final void W1(View view) {
        ViewGroup viewGroup;
        String str;
        SelectInputData selectInputData = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.addView(LayoutInflater.from(((ViewGroup) view).getContext()).inflate(R$layout.view_panel_content_layout2, viewGroup, false));
            SelectInputData selectInputData2 = this.r;
            if (selectInputData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            } else {
                selectInputData = selectInputData2;
            }
            if (Intrinsics.areEqual(selectInputData.getFromWhere(), "from_video_editor")) {
                str = "router://base/selection_sort_preview_fragment";
            } else {
                str = "router://base/selection_preview_btn_fragment";
            }
            Fragment a2 = i58.a(new pkh(str));
            if (a2 != null) {
                a2.setArguments(getArguments());
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
                beginTransaction.replace(R$id.panel_content_layout2, a2);
                beginTransaction.commitNow();
            }
        }
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        ntj ntj = this.y;
        ntj.getClass();
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        mtj mtj = ntj.f7768a;
        com.oplus.gallery.foundation.uikit.responsiveui.c cVar = null;
        if (mtj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveStrategy");
            mtj = null;
        }
        if (mtj instanceof com.oplus.gallery.foundation.uikit.responsiveui.c) {
            cVar = (com.oplus.gallery.foundation.uikit.responsiveui.c) mtj;
        }
        if (cVar != null) {
            cVar.a(bVar);
        }
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        super.onCreate(bundle);
        String str = null;
        kg8.e("SelectionPanelDialog", "onCreate: " + bundle, null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key");
        } else {
            selectInputData = null;
        }
        if (selectInputData == null) {
            kg8.K("SelectionPanelDialog", "onCreate: arguments is null!", null);
            dismiss();
            return;
        }
        this.r = selectInputData;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
        uaa uaa = (uaa) activity;
        String tag = getTag();
        if (tag != null) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            l58 l58 = new l58(parentFragmentManager, uaa.d());
            FragmentManager parentFragmentManager2 = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager2, "getParentFragmentManager(...)");
            i58.b(parentFragmentManager2, this, true, tag, uaa.c(0), null, l58);
            this.w = l58;
            StackEntry c2 = uaa.c(0);
            if (c2 != null) {
                str = c2.getTag();
            }
            if (!Intrinsics.areEqual(str, tag)) {
                uaa.s(new StackEntry(tag));
            }
        }
        setFirstShowCollapsed(false);
        setSkipCollapsed(true);
        setHasOptionsMenu(true);
        setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(getActivity(), false));
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        kg8.e("SelectionPanelDialog", "onCreateOptionsMenu: <SelectionPanelDialog>", null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (r0.isDestroyed() == true) goto L_0x0012;
     */
    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDestroy() {
        /*
            r7 = this;
            super.onDestroy()
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            if (r0 == 0) goto L_0x0011
            boolean r0 = r0.isDestroyed()
            r1 = 1
            if (r0 != r1) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r1 = 0
        L_0x0012:
            if (r1 != 0) goto L_0x001b
            com.oplus.aiunit.vision.l58 r0 = r7.w
            if (r0 == 0) goto L_0x001b
            r0.b()
        L_0x001b:
            boolean r0 = r7.z
            if (r0 != 0) goto L_0x003a
            java.lang.String r2 = r7.getTag()
            if (r2 == 0) goto L_0x003a
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            java.lang.String r1 = "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            r1 = r0
            com.oplus.aiunit.vision.uaa r1 = (com.oplus.aiunit.vision.uaa) r1
            r3 = 0
            r4 = 1
            r5 = 0
            r6 = 10
            com.oplus.aiunit.vision.uaa.a.b(r1, r2, r3, r4, r5, r6)
        L_0x003a:
            com.oplus.aiunit.vision.sue r0 = r7.v
            r0.w(r7)
            r0.j()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPanelDialog.onDestroy():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0028, code lost:
        if (com.oplus.aiunit.vision.uaa.a.b(r0, r2, 0, true, false, 10) == true) goto L_0x002c;
     */
    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDismiss(android.content.DialogInterface r8) {
        /*
            r7 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.onDismiss(r8)
            java.lang.String r2 = r7.getTag()
            r8 = 0
            if (r2 == 0) goto L_0x002e
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.uaa
            if (r1 == 0) goto L_0x001a
            com.oplus.aiunit.vision.uaa r0 = (com.oplus.aiunit.vision.uaa) r0
            goto L_0x001b
        L_0x001a:
            r0 = 0
        L_0x001b:
            r1 = r0
            if (r1 == 0) goto L_0x002b
            r3 = 0
            r4 = 1
            r5 = 0
            r6 = 10
            boolean r0 = com.oplus.aiunit.vision.uaa.a.b(r1, r2, r3, r4, r5, r6)
            r1 = 1
            if (r0 != r1) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r1 = r8
        L_0x002c:
            r7.z = r1
        L_0x002e:
            java.lang.String r0 = r7.u
            android.os.Bundle r1 = r7.x
            if (r1 != 0) goto L_0x0047
            java.lang.String r1 = "result_code"
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            kotlin.Pair r8 = kotlin.TuplesKt.to(r1, r8)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r8}
            android.os.Bundle r1 = androidx.core.os.BundleKt.bundleOf(r8)
        L_0x0047:
            androidx.fragment.app.FragmentKt.setFragmentResult(r7, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPanelDialog.onDismiss(android.content.DialogInterface):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        SelectInputData selectInputData = this.r;
        SelectInputData selectInputData2 = null;
        if (selectInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData = null;
        }
        if (!Intrinsics.areEqual(selectInputData.getFromWhere(), "from_external")) {
            SelectInputData selectInputData3 = this.r;
            if (selectInputData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData3 = null;
            }
            if (Intrinsics.areEqual(selectInputData3.getFromWhere(), "from_video_editor") || e8k.g()) {
                return false;
            }
            int itemId = menuItem.getItemId();
            if (itemId == com.oplus.gallery.business_lib.R$id.cancel) {
                SelectInputData selectInputData4 = this.r;
                if (selectInputData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                } else {
                    selectInputData2 = selectInputData4;
                }
                dismiss(selectInputData2.getModelBundle().getBoolean("is_need_dismiss_anim", true));
                return true;
            } else if (itemId != R$id.save) {
                return super.onOptionsItemSelected(menuItem);
            } else {
                U1(true);
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
    }

    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(Object obj, NotifyState notifyState) {
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        SelectInputData selectInputData = this.r;
        SelectInputData selectInputData2 = null;
        if (selectInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData = null;
        }
        if (!Intrinsics.areEqual(selectInputData.getFromWhere(), "from_external")) {
            SelectInputData selectInputData3 = this.r;
            if (selectInputData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData3 = null;
            }
            if (!selectInputData3.getSelectMulti() && sla.a.b(this.v, 0, false, 3) > 0) {
                SelectInputData selectInputData4 = this.r;
                if (selectInputData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                } else {
                    selectInputData2 = selectInputData4;
                }
                U1(selectInputData2.getModelBundle().getBoolean("is_need_dismiss_anim", true));
            }
        }
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        String str;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = new StringBuilder("onViewCreated: isRestart: ");
        int i = 1;
        if (bundle == null) {
            z = true;
        } else {
            z = false;
        }
        k3c.a(sb, z, "SelectionPanelDialog", null);
        SelectInputData selectInputData = this.r;
        if (selectInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData = null;
        }
        Bundle modelBundle = selectInputData.getModelBundle();
        SelectInputData selectInputData2 = this.r;
        if (selectInputData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData2 = null;
        }
        int selectType = selectInputData2.getSelectType();
        if (selectType != 0) {
            if (selectType != 1) {
                i = 3;
                if (selectType == 3) {
                    i = 4;
                } else if (selectType == 4) {
                    i = 512;
                }
            } else {
                i = 2;
            }
        }
        int i2 = modelBundle.getInt(RequestParamConstant.RSP_KEY_MODE, i);
        SelectInputData selectInputData3 = this.r;
        if (selectInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData3 = null;
        }
        if (selectInputData3.getFilterLocalFile()) {
            i2 |= 2048;
        }
        modelBundle.putInt(RequestParamConstant.RSP_KEY_MODE, i2);
        SelectInputData selectInputData4 = this.r;
        if (selectInputData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData4 = null;
        }
        int selectionDataId = selectInputData4.getSelectionDataId();
        sue sue = this.v;
        if (selectionDataId == -1) {
            int y = sue.y(-1);
            SelectInputData selectInputData5 = this.r;
            if (selectInputData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData5 = null;
            }
            selectInputData5.setSelectionDataId(y);
            Bundle arguments = getArguments();
            if (arguments != null) {
                SelectInputData selectInputData6 = this.r;
                if (selectInputData6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                    selectInputData6 = null;
                }
                arguments.putParcelable("selectionData.key", selectInputData6);
            }
        } else {
            SelectInputData selectInputData7 = this.r;
            if (selectInputData7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                selectInputData7 = null;
            }
            sue.y(selectInputData7.getSelectionDataId());
        }
        sue.h(this);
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
        SelectInputData selectInputData8 = this.r;
        if (selectInputData8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData8 = null;
        }
        this.y.a(selectInputData8);
        SelectInputData selectInputData9 = this.r;
        if (selectInputData9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
            selectInputData9 = null;
        }
        if (selectInputData9.getSelectMode() == 0) {
            W1(view);
            fragment = i58.a(new pkh("router://base/selection_tab_fragment"));
            if (fragment != null) {
                fragment.setArguments(getArguments());
            }
            fragment = null;
        } else {
            W1(view);
            fragment = i58.a(new pkh("router://base/selection_album_only_fragment"));
            if (fragment != null) {
                fragment.setArguments(getArguments());
            }
            fragment = null;
        }
        Integer valueOf = Integer.valueOf(((Number) this.s.getValue()).intValue());
        Integer valueOf2 = Integer.valueOf(((Number) this.t.getValue()).intValue());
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
        this.A = panelFragment;
        S1(panelFragment);
        this.g = new sok(this);
        super.onViewCreated(view, bundle);
    }

    public final void setDialogOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        Intrinsics.checkNotNullParameter(onKeyListener, "onKeyListener");
        PanelFragment panelFragment = this.A;
        if (panelFragment != null) {
            panelFragment.setDialogOnKeyListener(onKeyListener);
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
    }
}
