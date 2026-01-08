package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.provider.FontsContractCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.ct;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionBottomBarViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionPreviewBtnViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionPreviewBtnFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionPreviewBtnFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionPreviewBtnFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewBtnFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionPreviewBtnFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n56#2,3:284\n78#2,5:287\n1#3:292\n*S KotlinDebug\n*F\n+ 1 SelectionPreviewBtnFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionPreviewBtnFragment\n*L\n65#1:284,3\n66#1:287,5\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionPreviewBtnFragment extends BaseFragment implements View.OnClickListener, hbe<fue> {
    public static final /* synthetic */ int Q = 0;
    public final Lazy C = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionPreviewBtnViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPreviewBtnFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPreviewBtnFragment$special$$inlined$viewModels$default$2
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
    public final Lazy D = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionBottomBarViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPreviewBtnFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPreviewBtnFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public TextView E;
    public Button F;
    public ViewGroup G;
    public ViewGroup H;
    public int O;
    public SelectInputData P;

    /* compiled from: SelectionPreviewBtnFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SelectionPreviewBtnFragment f13413a;

        public a(SelectionPreviewBtnFragment selectionPreviewBtnFragment) {
            this.f13413a = selectionPreviewBtnFragment;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i4 - i2 != i8 - i6) {
                ((SelectionBottomBarViewModel) this.f13413a.D.getValue()).f13427a.setValue(null);
            }
        }
    }

    /* compiled from: SelectionPreviewBtnFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends n58 {
        public final /* synthetic */ SelectionPreviewBtnFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionPreviewBtnFragment selectionPreviewBtnFragment) {
            super(selectionPreviewBtnFragment);
            this.b = selectionPreviewBtnFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionPreviewBtnFragment selectionPreviewBtnFragment = this.b;
            selectionPreviewBtnFragment.O1(!(selectionPreviewBtnFragment.getParentFragment() instanceof PanelFragment));
            selectionPreviewBtnFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionPreviewBtnFragment selectionPreviewBtnFragment = this.b;
            int i = 0;
            selectionPreviewBtnFragment.y(0);
            if (!(selectionPreviewBtnFragment.getParentFragment() instanceof PanelDialog)) {
                selectionPreviewBtnFragment.q(!COUIDarkModeUtil.isNightMode(selectionPreviewBtnFragment.getContext()));
                Insets d = qol.d(windowInsetsCompat, true);
                if (selectionPreviewBtnFragment.W()) {
                    i = d.bottom;
                }
                selectionPreviewBtnFragment.I0(d.left, d.top, d.right, i);
            }
        }
    }

    /* compiled from: SelectionPreviewBtnFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<String, Bundle, Unit> {
        final /* synthetic */ SelectionPreviewBtnFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionPreviewBtnFragment selectionPreviewBtnFragment) {
            super(2);
            this.this$0 = selectionPreviewBtnFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Bundle bundle) {
            invoke(str, bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1) {
                Fragment parentFragment = this.this$0.getParentFragment();
                SelectionPanelDialog selectionPanelDialog = parentFragment instanceof SelectionPanelDialog ? (SelectionPanelDialog) parentFragment : null;
                if (selectionPanelDialog != null) {
                    selectionPanelDialog.x = bundle;
                    selectionPanelDialog.dismiss();
                }
            }
        }
    }

    /* compiled from: SelectionPreviewBtnFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<ViewModelProvider.Factory> {
        final /* synthetic */ SelectionPreviewBtnFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionPreviewBtnFragment selectionPreviewBtnFragment) {
            super(0);
            this.this$0 = selectionPreviewBtnFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.this$0.getDefaultViewModelProviderFactory();
        }
    }

    public final void G2() {
        boolean z;
        if (J2().getSelectedItemCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = this.E;
        if (textView != null) {
            textView.setEnabled(z);
        }
        Button button = this.F;
        if (button != null) {
            button.setEnabled(z);
        }
        H2(J2().getSelectedItemCount());
    }

    public final void H2(int i) {
        String str;
        if (i == 0 || !I2().getSelectMulti()) {
            str = getResources().getString(R$string.base_selection_preview_btn_text);
        } else {
            str = getResources().getQuantityString(R$plurals.base_selection_preview_btn_text_with_counts, i, Integer.valueOf(i));
        }
        Intrinsics.checkNotNull(str);
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final SelectInputData I2() {
        SelectInputData selectInputData = this.P;
        if (selectInputData != null) {
            return selectInputData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
        return null;
    }

    public final SelectionPreviewBtnViewModel J2() {
        return (SelectionPreviewBtnViewModel) this.C.getValue();
    }

    public final void K2() {
        boolean z;
        boolean z2;
        ViewGroup viewGroup = this.H;
        if (viewGroup != null) {
            AppUiResponder.b k = k();
            boolean z3 = true;
            if (k.e.f14056a.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (k.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z || !z2) {
                z3 = false;
            }
            if (!z3) {
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!ogj.l(context)) {
                    int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(R$dimen.base_selection_preview_bottom_bar_padding_top_bottom_offset) + viewGroup.getResources().getDimensionPixelSize(R$dimen.base_selection_preview_bottom_bar_padding_top_bottom);
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), dimensionPixelSize, viewGroup.getPaddingRight(), dimensionPixelSize);
                    viewGroup.requestLayout();
                }
            }
            int dimensionPixelSize2 = viewGroup.getResources().getDimensionPixelSize(R$dimen.base_selection_preview_bottom_bar_padding_top_bottom);
            viewGroup.setPadding(viewGroup.getPaddingLeft(), dimensionPixelSize2, viewGroup.getPaddingRight(), dimensionPixelSize2);
            viewGroup.requestLayout();
        }
    }

    public final void L2() {
        int i;
        if (W()) {
            i = 0;
        } else {
            i = i1(true);
        }
        if (i != this.O) {
            ViewGroup viewGroup = this.G;
            if (viewGroup != null) {
                viewGroup.setPadding(0, 0, 0, i);
            }
            this.O = i;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        int i;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.G = (ViewGroup) view.findViewById(R$id.preview_selected_bottom_outside_layout);
        this.H = (ViewGroup) view.findViewById(R$id.preview_selected_bottom_layout);
        this.E = (TextView) view.findViewById(R$id.btn_preview_selected_items);
        this.F = (Button) view.findViewById(R$id.btn_save);
        ViewGroup viewGroup2 = this.H;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
        }
        TextView textView = this.E;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        Button button = this.F;
        if (button != null) {
            button.setOnClickListener(this);
        }
        J2().setDataModel(com.oplus.gallery.framework.abilities.data.model.b.c);
        J2().enterSelectionMode(I2().getSelectionDataId());
        J2().registerOnSelectionListener(this);
        if (I2().getSelectMulti() && (viewGroup = this.G) != null) {
            viewGroup.addOnLayoutChangeListener(new a(this));
        }
        ViewGroup viewGroup3 = this.G;
        if (viewGroup3 != null) {
            if (I2().getSelectMulti()) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup3.setVisibility(i);
        }
        G2();
        if (getActivity() instanceof SelectionActivity) {
            view.post(new ct(this, 4));
        } else {
            L2();
        }
        K2();
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        L2();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_preview_btn;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        COUIButton cOUIButton;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (bVar.j.b()) {
            Button button = this.F;
            if (button instanceof COUIButton) {
                cOUIButton = (COUIButton) button;
            } else {
                cOUIButton = null;
            }
            if (cOUIButton != null) {
                cOUIButton.refresh();
            }
        }
        if (bVar.f14055a.b() || bVar.b.b()) {
            K2();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new b(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean k2() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "v");
        if (!e8k.h(500) && (activity = getActivity()) != null) {
            int id = view.getId();
            SelectionPanelDialog selectionPanelDialog = null;
            Bundle bundle = null;
            SelectionActivity selectionActivity = null;
            if (id == R$id.btn_preview_selected_items) {
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                Bundle arguments = getArguments();
                if (arguments != null) {
                    arguments.putString("request_key", "selectionPreviewSave.requestKey");
                    bundle = arguments;
                }
                PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, bundle, new pkh("router://main/selection_preview_panel_dialog"), 8);
                if (panelDialog != null) {
                    FragmentKt.setFragmentResultListener(panelDialog, "selectionPreviewSave.requestKey", new c(this));
                }
            } else if (id != R$id.btn_save) {
                kg8.e("SelectionPreviewBtnFragment", "onClick: no response " + view, null);
            } else if (Intrinsics.areEqual(I2().getFromWhere(), "from_external")) {
                if (activity instanceof SelectionActivity) {
                    selectionActivity = (SelectionActivity) activity;
                }
                if (selectionActivity != null) {
                    selectionActivity.u0();
                }
            } else {
                Fragment parentFragment = getParentFragment();
                if (parentFragment instanceof SelectionPanelDialog) {
                    selectionPanelDialog = (SelectionPanelDialog) parentFragment;
                }
                if (selectionPanelDialog != null) {
                    selectionPanelDialog.U1(true);
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SelectInputData selectInputData = null;
        ((SelectionBottomBarViewModel) this.D.getValue()).f13427a.setValue(null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key");
        }
        Intrinsics.checkNotNull(selectInputData);
        Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
        this.P = selectInputData;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        J2().exitSelectionMode();
        super.onDestroy();
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
    }

    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(Object obj, NotifyState notifyState) {
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        G2();
        H2(J2().getSelectedItemCount());
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
    }
}
