package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.am2;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.cbb;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.htj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mj5;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.xtj;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.viewmodel.SelectionPreviewViewModel;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseSelectionPreviewPartFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u0005B\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/BaseSelectionPreviewPartFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "", "Lcom/oplus/aiunit/vision/cbb;", "Lcom/oplus/aiunit/vision/vbb;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseSelectionPreviewPartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSelectionPreviewPartFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/BaseSelectionPreviewPartFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n56#2,3:154\n1#3:157\n*S KotlinDebug\n*F\n+ 1 BaseSelectionPreviewPartFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/BaseSelectionPreviewPartFragment\n*L\n50#1:154,3\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseSelectionPreviewPartFragment extends TemplateFragment implements hbe<fue>, cbb<vbb> {
    public static final /* synthetic */ int l0 = 0;
    public SelectionPreviewFragment.a d0;
    public SelectionPreviewRecyclerView e0;
    public BaseListAdapter<vbb> f0;
    public final Lazy g0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionPreviewViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment$special$$inlined$viewModels$default$2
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
    }, null);
    public int h0 = -1;
    public int i0 = -1;
    public final am2 j0 = new am2(this, 4);
    public final Lazy k0 = LazyKt.lazy(new a(this));

    /* compiled from: BaseSelectionPreviewPartFragment.kt */
    @SourceDebugExtension({"SMAP\nBaseSelectionPreviewPartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSelectionPreviewPartFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/BaseSelectionPreviewPartFragment$diffUpdateListener$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<mj5<BaseListViewHolder<vbb>>> {
        final /* synthetic */ BaseSelectionPreviewPartFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseSelectionPreviewPartFragment baseSelectionPreviewPartFragment) {
            super(0);
            this.this$0 = baseSelectionPreviewPartFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final mj5<BaseListViewHolder<vbb>> invoke() {
            BaseListAdapter<vbb> baseListAdapter = this.this$0.f0;
            if (baseListAdapter != null) {
                return new mj5<>(baseListAdapter);
            }
            return null;
        }
    }

    /* compiled from: BaseSelectionPreviewPartFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<ListViewModel<qlc, vbb>.a, Unit> {
        final /* synthetic */ BaseSelectionPreviewPartFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseSelectionPreviewPartFragment baseSelectionPreviewPartFragment) {
            super(1);
            this.this$0 = baseSelectionPreviewPartFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<qlc, vbb>.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x006a  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x007b  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0085  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.vbb>.a r7) {
            /*
                r6 = this;
                com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment r0 = r6.this$0
                com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter<com.oplus.aiunit.vision.vbb> r0 = r0.f0
                r1 = 0
                if (r0 == 0) goto L_0x0010
                int r0 = r0.L()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L_0x0011
            L_0x0010:
                r0 = r1
            L_0x0011:
                com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment r2 = r6.this$0
                com.oplus.gallery.albumsetpage.selection.pictures.preview.viewmodel.SelectionPreviewViewModel r2 = r2.C3()
                int r2 = r2.getTotalSize()
                if (r2 == 0) goto L_0x0026
                if (r0 != 0) goto L_0x0020
                goto L_0x0026
            L_0x0020:
                int r3 = r0.intValue()
                if (r3 == r2) goto L_0x0063
            L_0x0026:
                com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment r3 = r6.this$0
                java.lang.String r3 = r3.B3()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "afterViewCreated. totalCount Changed.new="
                r4.<init>(r5)
                r4.append(r2)
                java.lang.String r5 = ",old="
                r4.append(r5)
                r4.append(r0)
                r0 = 44
                r4.append(r0)
                com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer<TData> r0 = r7.b
                r4.append(r0)
                java.lang.String r0 = r4.toString()
                com.oplus.aiunit.vision.kg8.e(r3, r0, r1)
                com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment r0 = r6.this$0
                com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter<com.oplus.aiunit.vision.vbb> r0 = r0.f0
                if (r0 != 0) goto L_0x0056
                goto L_0x0059
            L_0x0056:
                r0.T(r2)
            L_0x0059:
                com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer<TData> r0 = r7.b
                boolean r0 = com.oplus.aiunit.vision.mhc.e(r0)
                if (r0 == 0) goto L_0x0063
                r0 = 1
                goto L_0x0064
            L_0x0063:
                r0 = 0
            L_0x0064:
                com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment r1 = r6.this$0
                com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter<com.oplus.aiunit.vision.vbb> r1 = r1.f0
                if (r1 == 0) goto L_0x0079
                TViewData[] r2 = r7.f13734a
                java.util.List r2 = kotlin.collections.ArraysKt.asList(r2)
                com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer<TData> r3 = r7.b
                boolean r3 = com.oplus.aiunit.vision.mhc.e(r3)
                r1.R(r2, r3)
            L_0x0079:
                if (r0 == 0) goto L_0x0085
                com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment r6 = r6.this$0
                com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter<com.oplus.aiunit.vision.vbb> r6 = r6.f0
                if (r6 == 0) goto L_0x0096
                r6.notifyDataSetChanged()
                goto L_0x0096
            L_0x0085:
                com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer<TData> r7 = r7.b
                if (r7 == 0) goto L_0x0096
                com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment r6 = r6.this$0
                kotlin.Lazy r6 = r6.k0
                java.lang.Object r6 = r6.getValue()
                com.oplus.aiunit.vision.mj5 r6 = (com.oplus.aiunit.vision.mj5) r6
                r7.b(r6)
            L_0x0096:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.BaseSelectionPreviewPartFragment.b.invoke(com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$a):void");
        }
    }

    /* compiled from: BaseSelectionPreviewPartFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13389a;

        public c(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "function");
            this.f13389a = bVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13389a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13389a;
        }

        public final int hashCode() {
            return this.f13389a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13389a.invoke(obj);
        }
    }

    public abstract String B3();

    public final SelectionPreviewViewModel C3() {
        return (SelectionPreviewViewModel) this.g0.getValue();
    }

    public abstract void D3(SelectionPreviewRecyclerView selectionPreviewRecyclerView);

    /* renamed from: E3 */
    public void o(int i, vbb vbb, int i2, View view) {
        String B3 = B3();
        kg8.e(B3, "onItemClick: viewData: " + vbb + ", position:" + i, null);
        if (vbb != null) {
            if (ExtraMap.getBoolean$default(vbb.e, "isSelected", false, 2, null)) {
                boolean unused = C3().unselectItem(i, true);
            } else {
                boolean unused2 = C3().selectItem(i, true);
            }
        }
    }

    public abstract void F3(ListViewModel<qlc, vbb> listViewModel);

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        C3().registerOnSelectionListener(this);
        htj<fue> htj = C3().u;
        Fragment parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment");
        htj<fue> htj2 = ((SelectionPreviewFragment) parentFragment).C3().u;
        htj.getClass();
        Intrinsics.checkNotNullParameter(htj2, "selectionModel");
        htj.f5224a = htj2;
        C3().enterSelectionMode(this.h0);
        C3().setDataModel(new xtj(this.i0));
        C3().setVisibleRange(-1, -1);
        F3(C3());
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = (SelectionPreviewRecyclerView) view.findViewById(R$id.rv_list);
        this.e0 = selectionPreviewRecyclerView;
        if (selectionPreviewRecyclerView != null) {
            D3(selectionPreviewRecyclerView);
        }
        C3().getActiveInfoLiveData().observe(this, new c(new b(this)));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public int Z1() {
        return R$layout.album_fragment_selection_preview_top;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i2 = -1;
        if (arguments != null) {
            i = arguments.getInt("selectionId.key");
        } else {
            i = -1;
        }
        this.h0 = i;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i2 = arguments2.getInt("outSelectionId.key");
        }
        this.i0 = i2;
    }

    @Override // com.oplus.aiunit.vision.hbe
    public void onSelectItemChange(int i, boolean z) {
        BaseListAdapter<vbb> baseListAdapter;
        BaseListViewHolder baseListViewHolder;
        bob bob;
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.e0;
        if (selectionPreviewRecyclerView != null && (baseListAdapter = this.f0) != null) {
            int F = baseListAdapter.F() + i;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = selectionPreviewRecyclerView.findViewHolderForAdapterPosition(F);
            if (findViewHolderForAdapterPosition instanceof BaseListViewHolder) {
                baseListViewHolder = (BaseListViewHolder) findViewHolderForAdapterPosition;
            } else {
                baseListViewHolder = null;
            }
            if (baseListViewHolder != null) {
                bob = baseListViewHolder.c;
            } else {
                bob = null;
            }
            if (bob != null) {
                bob.m(z, !baseListAdapter.v);
            }
            if (findViewHolderForAdapterPosition == null || (bob == null && !selectionPreviewRecyclerView.isComputingLayout())) {
                kg8.o(B3(), "onSelectionChange. position=" + i + ", selected=" + z + ", viewHolder=" + findViewHolderForAdapterPosition + ", viewData=" + bob, null);
                baseListAdapter.notifyItemChanged(F);
            }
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
    }
}
