package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.muj;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.ntj;
import com.oplus.aiunit.vision.ouj;
import com.oplus.aiunit.vision.p35;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.R$string;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPanelDialog;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SortPreviewAdapter;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionSortPreviewViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.helper.itemtouch.ItemTouchHelperCallback;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionSortPreviewFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionSortPreviewFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionSortPreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionSortPreviewFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionSortPreviewFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,258:1\n79#2,4:259\n1#3:263\n1726#4,3:264\n*S KotlinDebug\n*F\n+ 1 SelectionSortPreviewFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionSortPreviewFragment\n*L\n70#1:259,4\n156#1:264,3\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionSortPreviewFragment extends BaseFragment {
    public static final /* synthetic */ int R = 0;
    public er4 P;
    public final Lazy C = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionSortPreviewViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment$special$$inlined$activityViewModels$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new k(this));
    public final a D = new a(this);
    public final Lazy E = LazyKt.lazy(new j(this));
    public final Lazy F = LazyKt.lazy(new f(this));
    public final Lazy G = LazyKt.lazy(new g(this));
    public final Lazy H = LazyKt.lazy(new b(this));
    public final Lazy O = LazyKt.lazy(new e(this));
    public final Lazy Q = LazyKt.lazy(new i(this));

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a implements p35 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SelectionSortPreviewFragment f13414a;

        public a(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            this.f13414a = selectionSortPreviewFragment;
        }

        @Override // com.oplus.aiunit.vision.p35
        public final void d(fue fue) {
            boolean z;
            Boolean bool;
            Intrinsics.checkNotNullParameter(fue, "path");
            int i = SelectionSortPreviewFragment.R;
            SelectionSortPreviewViewModel H2 = this.f13414a.H2();
            H2.getClass();
            Intrinsics.checkNotNullParameter(fue, "path");
            List<fue> value = H2.b.getValue();
            boolean z2 = true;
            if (value == null || !value.contains(fue)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Iterator it = CollectionsKt.asReversedMutable(H2.c).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Function1 function1 = (Function1) it.next();
                    try {
                        Result.Companion companion = Result.Companion;
                        bool = Result.m99constructorimpl(Boolean.valueOf(((Boolean) function1.invoke(fue)).booleanValue()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        bool = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Boolean bool2 = Boolean.FALSE;
                    if (Result.m105isFailureimpl(bool)) {
                        bool = bool2;
                    }
                    if (((Boolean) bool).booleanValue()) {
                        break;
                    }
                }
                if (!z2) {
                    H2.z(CollectionsKt.listOf(fue));
                    kg8.H("SelectionSortPreviewViewModel", 3, new puj(fue));
                }
            }
        }

        @Override // com.oplus.aiunit.vision.p35
        public final void e(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "data");
            int i = SelectionSortPreviewFragment.R;
            SelectionSortPreviewViewModel H2 = this.f13414a.H2();
            H2.getClass();
            Intrinsics.checkNotNullParameter(arrayList, "paths");
            H2.b.setValue(arrayList);
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Button> {
        final /* synthetic */ SelectionSortPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            super(0);
            this.this$0 = selectionSortPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Button invoke() {
            return (Button) this.this$0.requireView().findViewById(R$id.btn_save);
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<List<? extends fue>, Unit> {
        public c(Object obj) {
            super(1, obj, SelectionSortPreviewFragment.class, "onSelectedOrderedPaths", "onSelectedOrderedPaths(Ljava/util/List;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
            invoke((List<fue>) list);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00bf, code lost:
            if (r9 != false) goto L_0x00c3;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(java.util.List<com.oplus.aiunit.vision.fue> r10) {
            /*
            // Method dump skipped, instructions count: 250
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment.c.invoke(java.util.List):void");
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends n58 {
        public final /* synthetic */ SelectionSortPreviewFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            super(selectionSortPreviewFragment);
            this.b = selectionSortPreviewFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            SelectionSortPreviewFragment selectionSortPreviewFragment = this.b;
            selectionSortPreviewFragment.O1(!(selectionSortPreviewFragment.getParentFragment() instanceof PanelFragment));
            selectionSortPreviewFragment.y(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            SelectionSortPreviewFragment selectionSortPreviewFragment = this.b;
            int i = 0;
            selectionSortPreviewFragment.y(0);
            if (!(selectionSortPreviewFragment.getParentFragment() instanceof PanelDialog)) {
                selectionSortPreviewFragment.q(!COUIDarkModeUtil.isNightMode(selectionSortPreviewFragment.getContext()));
                Insets d = qol.d(windowInsetsCompat, true);
                if (selectionSortPreviewFragment.W()) {
                    i = d.bottom;
                }
                selectionSortPreviewFragment.I0(d.left, d.top, d.right, i);
            }
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<ConstraintLayout> {
        final /* synthetic */ SelectionSortPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            super(0);
            this.this$0 = selectionSortPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConstraintLayout invoke() {
            return (ConstraintLayout) this.this$0.requireView().findViewById(R$id.cl_real_view);
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<View> {
        final /* synthetic */ SelectionSortPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            super(0);
            this.this$0 = selectionSortPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.requireView().findViewById(R$id.cl_sort_preview_root);
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<AlbumRecycleView> {
        final /* synthetic */ SelectionSortPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            super(0);
            this.this$0 = selectionSortPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AlbumRecycleView invoke() {
            return (AlbumRecycleView) this.this$0.requireView().findViewById(R$id.rv_sort_preview);
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13415a;

        public h(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "function");
            this.f13415a = cVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13415a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13415a;
        }

        public final int hashCode() {
            return this.f13415a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13415a.invoke(obj);
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<SortPreviewAdapter> {
        final /* synthetic */ SelectionSortPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            super(0);
            this.this$0 = selectionSortPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SortPreviewAdapter invoke() {
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            return new SortPreviewAdapter(requireContext, this.this$0.D);
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ SelectionSortPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            super(0);
            this.this$0 = selectionSortPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            TypedValue typedValue = new TypedValue();
            SelectionSortPreviewFragment selectionSortPreviewFragment = this.this$0;
            return Integer.valueOf(selectionSortPreviewFragment.requireContext().getTheme().resolveAttribute(R$attr.couiColorContainerTheme, typedValue, true) ? typedValue.data : selectionSortPreviewFragment.requireContext().getColor(R$color.base_timeline_sort_preview_orange));
        }
    }

    /* compiled from: SelectionSortPreviewFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<ViewModelProvider.Factory> {
        final /* synthetic */ SelectionSortPreviewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(SelectionSortPreviewFragment selectionSortPreviewFragment) {
            super(0);
            this.this$0 = selectionSortPreviewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.this$0.getDefaultViewModelProviderFactory();
        }
    }

    public final void G2() {
        int i2;
        Object[] objArr;
        Button l;
        Object[] objArr2;
        List<fue> value = H2().b.getValue();
        if (value != null) {
            i2 = value.size();
        } else {
            i2 = 0;
        }
        SelectionPanelDialog selectionPanelDialog = null;
        er4 er4 = null;
        if (i2 > 0) {
            String string = getString(R$string.videoeditor_confirm_abandon_selected_items);
            String string2 = getString(R$string.videoeditor_joint_abandon);
            String string3 = getString(com.oplus.gallery.basebiz.R$string.common_cancel);
            Integer valueOf = Integer.valueOf(((Number) this.E.getValue()).intValue());
            ouj ouj = new ouj(this);
            er4 er42 = this.P;
            boolean z = true;
            if (er42 == null || !er42.f()) {
                objArr = null;
            } else {
                objArr = 1;
            }
            if (objArr != null) {
                kg8.G(3, "SelectionSortPreviewFragment", "showDialogAndNotWarning: center dialog is showing");
                return;
            }
            muj muj = new muj(ouj, 0);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (string2 == null || string2.length() == 0) {
                    objArr2 = 1;
                } else {
                    objArr2 = null;
                }
                if (objArr2 == null) {
                    if (!(string3 == null || string3.length() == 0)) {
                        z = false;
                    }
                    if (!z && !activity.isFinishing() && !activity.isDestroyed()) {
                        er4.a aVar = new er4.a(activity);
                        aVar.j(string);
                        aVar.m(null);
                        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                        cOUIAlertDialogBuilder.setButtonLayoutDynamicLayout(false);
                        aVar.o(string2, muj);
                        cOUIAlertDialogBuilder.setNegativeButton((CharSequence) string3, (DialogInterface.OnClickListener) muj);
                        aVar.f(false);
                        er4 = aVar.a();
                        er4.k();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.P = er4;
            if (er4 != null && (l = er4.l(-2)) != null && valueOf != null) {
                l.setTextColor(valueOf.intValue());
                return;
            }
            return;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof SelectionPanelDialog) {
            selectionPanelDialog = (SelectionPanelDialog) parentFragment;
        }
        if (selectionPanelDialog != null) {
            selectionPanelDialog.dismiss();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final SelectionSortPreviewViewModel H2() {
        return (SelectionSortPreviewViewModel) this.C.getValue();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        SelectionPanelDialog selectionPanelDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        Object value = this.G.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        AlbumRecycleView albumRecycleView = (AlbumRecycleView) value;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(albumRecycleView.getContext());
        linearLayoutManager.setOrientation(0);
        albumRecycleView.setLayoutManager(linearLayoutManager);
        SortPreviewAdapter sortPreviewAdapter = (SortPreviewAdapter) this.Q.getValue();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        new ItemTouchHelper(new ItemTouchHelperCallback(sortPreviewAdapter, null)).attachToRecyclerView(albumRecycleView);
        albumRecycleView.setAdapter(sortPreviewAdapter);
        Object value2 = this.H.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((Button) value2).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kuj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelectionPanelDialog selectionPanelDialog2;
                int i2 = SelectionSortPreviewFragment.R;
                SelectionSortPreviewFragment selectionSortPreviewFragment = SelectionSortPreviewFragment.this;
                selectionSortPreviewFragment.getClass();
                if (!e8k.h(500)) {
                    ArrayList arrayList = ((SortPreviewAdapter) selectionSortPreviewFragment.Q.getValue()).c;
                    Fragment parentFragment = selectionSortPreviewFragment.getParentFragment();
                    if (parentFragment instanceof SelectionPanelDialog) {
                        selectionPanelDialog2 = (SelectionPanelDialog) parentFragment;
                    } else {
                        selectionPanelDialog2 = null;
                    }
                    if (selectionPanelDialog2 != null) {
                        Intrinsics.checkNotNullParameter(arrayList, "selectData");
                        FragmentActivity activity = selectionPanelDialog2.getActivity();
                        if (activity != null) {
                            Lifecycle lifecycle = selectionPanelDialog2.getLifecycle();
                            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                            Bundle arguments = selectionPanelDialog2.getArguments();
                            Resources resources = selectionPanelDialog2.getResources();
                            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                            SelectInputData selectInputData = selectionPanelDialog2.r;
                            if (selectInputData == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("selectInputData");
                                selectInputData = null;
                            }
                            selectionPanelDialog2.y.b(new ntj.a(activity, lifecycle, arguments, resources, selectInputData, null, arrayList), ktj.INSTANCE, new ltj(selectionPanelDialog2, true));
                        }
                    }
                }
            }
        });
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof SelectionPanelDialog) {
            selectionPanelDialog = (SelectionPanelDialog) parentFragment;
        } else {
            selectionPanelDialog = null;
        }
        if (selectionPanelDialog != null) {
            selectionPanelDialog.setDialogOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.luj
                /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
                    if (r3.getAction() == 1) goto L_0x0016;
                 */
                @Override // android.content.DialogInterface.OnKeyListener
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final boolean onKey(android.content.DialogInterface r1, int r2, android.view.KeyEvent r3) {
                    /*
                        r0 = this;
                        int r1 = com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment.R
                        java.lang.String r1 = "this$0"
                        com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment r0 = com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment.this
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                        r1 = 4
                        if (r2 != r1) goto L_0x0015
                        int r1 = r3.getAction()
                        r2 = 1
                        if (r1 != r2) goto L_0x0015
                        goto L_0x0016
                    L_0x0015:
                        r2 = 0
                    L_0x0016:
                        if (r2 == 0) goto L_0x001b
                        r0.G2()
                    L_0x001b:
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.luj.onKey(android.content.DialogInterface, int, android.view.KeyEvent):boolean");
                }
            });
        }
        H2().b.observe(getViewLifecycleOwner(), new h(new c(this)));
        if (!W()) {
            Lazy lazy = this.O;
            Object value3 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ViewGroup.LayoutParams layoutParams = ((ConstraintLayout) value3).getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, i1(true));
                Object value4 = lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                ((ConstraintLayout) value4).setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_selection_sort_preview;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new d(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean k2() {
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    @SuppressLint({"SourceLockedOrientationActivity"})
    public final void onCreate(Bundle bundle) {
        SelectInputData selectInputData;
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        Bundle arguments = getArguments();
        if (arguments != null) {
            selectInputData = (SelectInputData) arguments.getParcelable("selectionData.key", SelectInputData.class);
        } else {
            selectInputData = null;
        }
        if (selectInputData != null) {
            Intrinsics.checkNotNullParameter(selectInputData, "<set-?>");
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        H2().clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (menuItem.getItemId() != com.oplus.gallery.business_lib.R$id.cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        G2();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem findItem;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        super.onPrepareOptionsMenu(menu);
        if (getContext() != null && (findItem = menu.findItem(com.oplus.gallery.business_lib.R$id.cancel)) != null) {
            Intrinsics.checkNotNull(findItem);
            SpannableString spannableString = new SpannableString(findItem.getTitle());
            spannableString.setSpan(new ForegroundColorSpan(((Number) this.E.getValue()).intValue()), 0, spannableString.length(), 0);
            findItem.setTitle(spannableString);
        }
    }
}
