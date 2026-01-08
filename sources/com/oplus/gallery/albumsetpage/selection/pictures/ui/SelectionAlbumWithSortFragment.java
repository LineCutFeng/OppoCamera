package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.cl1;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.en0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gsj;
import com.oplus.aiunit.vision.hsj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.tt;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zuj;
import com.oplus.gallery.albumsetpage.R$plurals;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionAlbumWithSortViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionSortPreviewViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionAlbumWithSortFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumWithSortFragment;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionAlbumWithSortFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumWithSortFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n56#2,3:181\n79#2,4:184\n162#3,8:188\n215#4,2:196\n1864#5,3:198\n766#5:202\n857#5,2:203\n1603#5,9:205\n1855#5:214\n1856#5:216\n1612#5:217\n1855#5,2:218\n1#6:201\n1#6:215\n*S KotlinDebug\n*F\n+ 1 SelectionAlbumWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionAlbumWithSortFragment\n*L\n48#1:181,3\n50#1:184,4\n75#1:188,8\n78#1:196,2\n80#1:198,3\n118#1:202\n118#1:203,2\n118#1:205,9\n118#1:214\n118#1:216\n118#1:217\n122#1:218,2\n118#1:215\n*E\n"})
/* loaded from: classes8.dex */
public class SelectionAlbumWithSortFragment extends SelectionAlbumFragment {
    public static final /* synthetic */ int X1 = 0;
    public final Lazy V1 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionAlbumWithSortViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumWithSortFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumWithSortFragment$special$$inlined$viewModels$default$2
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
    }, new k(this));
    public final Lazy W1 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionSortPreviewViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumWithSortFragment$special$$inlined$activityViewModels$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new j(this));

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13407a;

        static {
            int[] iArr = new int[SelectLimitType.values().length];
            try {
                iArr[SelectLimitType.LIMIT_MAX_COUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13407a = iArr;
        }
    }

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<List<? extends fue>, Unit> {
        public b(Object obj) {
            super(1, obj, SelectionAlbumWithSortFragment.class, "onSelectedOrderedPathsChanged", "onSelectedOrderedPathsChanged(Ljava/util/List;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
            invoke((List<fue>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<fue> list) {
            Intrinsics.checkNotNullParameter(list, "p0");
            SelectionAlbumWithSortFragment selectionAlbumWithSortFragment = (SelectionAlbumWithSortFragment) this.receiver;
            int i = SelectionAlbumWithSortFragment.X1;
            selectionAlbumWithSortFragment.getClass();
            kg8.c("SelectionAlbumWithSortFragment", 3, new gsj(list));
            RecyclerView recyclerView = selectionAlbumWithSortFragment.j0;
            if (recyclerView != null) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), selectionAlbumWithSortFragment.Q3());
            }
            for (Map.Entry entry : selectionAlbumWithSortFragment.m5().v.entrySet()) {
                selectionAlbumWithSortFragment.n5(-1, (fue) entry.getKey());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                fue fue = (fue) obj;
                linkedHashMap.put(fue, Integer.valueOf(i2));
                selectionAlbumWithSortFragment.n5(i3, fue);
                i2 = i3;
            }
            LinkedHashMap linkedHashMap2 = selectionAlbumWithSortFragment.m5().v;
            linkedHashMap2.clear();
            linkedHashMap2.putAll(linkedHashMap);
        }
    }

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ SelectionAlbumWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionAlbumWithSortFragment selectionAlbumWithSortFragment) {
            super(0);
            this.this$0 = selectionAlbumWithSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
            if (listViewModel != 0) {
                return listViewModel.getUniqueInstanceId();
            }
            return null;
        }
    }

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SelectionAlbumWithSortFragment selectionAlbumWithSortFragment) {
            super(0);
            this.this$0 = selectionAlbumWithSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SelectionAlbumWithSortFragment selectionAlbumWithSortFragment = this.this$0;
            int i = SelectionAlbumWithSortFragment.X1;
            return Boolean.valueOf(selectionAlbumWithSortFragment.Z3() ? selectionAlbumWithSortFragment.O3().w : false);
        }
    }

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SelectionAlbumWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SelectionAlbumWithSortFragment selectionAlbumWithSortFragment) {
            super(0);
            this.this$0 = selectionAlbumWithSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            this.this$0.getClass();
            return Boolean.FALSE;
        }
    }

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ fue $item;
        final /* synthetic */ NotifyState $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(fue fue, NotifyState notifyState) {
            super(0);
            this.$item = fue;
            this.$state = notifyState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSelectionChange] path=" + this.$item + " state=" + this.$state;
        }
    }

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13408a;

        public i(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "function");
            this.f13408a = bVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13408a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13408a;
        }

        public final int hashCode() {
            return this.f13408a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13408a.invoke(obj);
        }
    }

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<ViewModelProvider.Factory> {
        final /* synthetic */ SelectionAlbumWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(SelectionAlbumWithSortFragment selectionAlbumWithSortFragment) {
            super(0);
            this.this$0 = selectionAlbumWithSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.this$0.getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: SelectionAlbumWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<ViewModelProvider.Factory> {
        final /* synthetic */ SelectionAlbumWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(SelectionAlbumWithSortFragment selectionAlbumWithSortFragment) {
            super(0);
            this.this$0 = selectionAlbumWithSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.this$0.getDefaultViewModelProviderFactory();
        }
    }

    public static final boolean j5(SelectionAlbumWithSortFragment selectionAlbumWithSortFragment, fue fue) {
        selectionAlbumWithSortFragment.getClass();
        kg8.c("SelectionAlbumWithSortFragment", 3, new hsj(fue));
        SelectionAlbumWithSortViewModel m5 = selectionAlbumWithSortFragment.m5();
        String fue2 = fue.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
        int I = m5.I(fue2);
        if (I < 0 || !selectionAlbumWithSortFragment.m5().unselectItem(I, true)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean A4() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final List<dbb<vbb>> F3() {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        return CollectionsKt.listOf(new dbb(vbb.class, new en0(requireContext, this.k0, new BaseAlbumFragment.p(this), new cl1(this), this.v1, new d(this), new e(this), new f(this))));
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean L2() {
        return true;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int Q3() {
        List<fue> value = l5().b.getValue();
        boolean z = false;
        if (value != null && !value.isEmpty()) {
            z = true;
        }
        if (!z) {
            return super.Q3();
        }
        if (!i5().getSelectMulti()) {
            return super.Q3();
        }
        return getResources().getDimensionPixelSize(R$dimen.main_selection_timeline_for_video_editor_padding_bottom) + getResources().getDimensionPixelSize(R$dimen.main_selection_album_set_fragment_padding_bottom_append);
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        SelectionSortPreviewViewModel l5 = l5();
        l5.b.observe(getViewLifecycleOwner(), new i(new b(this)));
        c cVar = new Function1<fue, Boolean>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumWithSortFragment.c
            public final Boolean invoke(fue fue) {
                Intrinsics.checkNotNullParameter(fue, "p0");
                return Boolean.valueOf(SelectionAlbumWithSortFragment.j5((SelectionAlbumWithSortFragment) this.receiver, fue));
            }
        };
        Intrinsics.checkNotNullParameter(cVar, "handler");
        ArrayList arrayList = l5.c;
        if (!arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
        SelectionAlbumWithSortViewModel m5 = m5();
        List<fue> list = l5().f13430a;
        LinkedHashSet linkedHashSet = m5.w;
        linkedHashSet.clear();
        if (list != null) {
            linkedHashSet.addAll(list);
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void d4(SelectLimitType selectLimitType) {
        String str;
        Intrinsics.checkNotNullParameter(selectLimitType, "selectLimitType");
        if (a.f13407a[selectLimitType.ordinal()] == 1) {
            String quantityString = getResources().getQuantityString(R$plurals.videoeditor_import_tip, 50, 50);
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            kim.h(quantityString);
            FragmentActivity activity = getActivity();
            String fromWhere = i5().getFromWhere();
            Intrinsics.checkNotNullParameter("4", "toastType");
            if (activity != null) {
                if (Intrinsics.areEqual(fromWhere, "from_gallery")) {
                    str = activity.getPackageName();
                } else {
                    str = tt.b(activity);
                }
                ynm.c(kom.b, "2006019002", "2006019", null, false, new zuj(activity, str, "4"), 12);
                return;
            }
            return;
        }
        super.d4(selectLimitType);
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<qlc, vbb> e4() {
        return m5();
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    /* renamed from: j4 */
    public final void onSelectionChange(fue fue, NotifyState notifyState) {
        boolean z;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        super.onSelectionChange(fue, notifyState);
        kg8.c("SelectionAlbumWithSortFragment", 3, new h(fue, notifyState));
        if (fue != null) {
            SelectionAlbumWithSortViewModel m5 = m5();
            String fue2 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            Integer valueOf = Integer.valueOf(m5.I(fue2));
            if (valueOf.intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                k5(SetsKt.setOf(Integer.valueOf(intValue)), m5().u.i(fue));
            }
        }
    }

    public final void k5(Set<Integer> set, boolean z) {
        obb<qlc> obb;
        qlc qlc;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (true) {
            boolean z3 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) next).intValue() < 0) {
                z3 = false;
            }
            if (z3) {
                arrayList.add(next);
            }
        }
        ArrayList<fue> arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            fue fue = null;
            if (!it2.hasNext()) {
                break;
            }
            int intValue = ((Number) it2.next()).intValue();
            obb<qlc>[] obbArr = m5().j.c;
            int length = obbArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    obb = null;
                    break;
                }
                obb = obbArr[i2];
                if (obb == null || obb.f7968a != intValue) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    break;
                }
                i2++;
            }
            if (!(obb == null || (qlc = obb.b) == null)) {
                fue = qlc.b;
            }
            if (fue != null) {
                arrayList2.add(fue);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return;
        }
        if (z) {
            l5().y(arrayList2);
            return;
        }
        for (fue fue2 : arrayList2) {
            m5().V(-1, fue2);
        }
        l5().z(arrayList2);
    }

    public final SelectionSortPreviewViewModel l5() {
        return (SelectionSortPreviewViewModel) this.W1.getValue();
    }

    public final SelectionAlbumWithSortViewModel m5() {
        return (SelectionAlbumWithSortViewModel) this.V1.getValue();
    }

    public final void n5(int i2, fue fue) {
        boolean z;
        m5().V(i2, fue);
        SelectionAlbumWithSortViewModel m5 = m5();
        String fue2 = fue.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
        Integer valueOf = Integer.valueOf(m5.I(fue2));
        if (valueOf.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            O3().notifyItemChanged(valueOf.intValue());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        SelectionSortPreviewViewModel l5 = l5();
        g gVar = new Function1<fue, Boolean>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumWithSortFragment.g
            public final Boolean invoke(fue fue) {
                Intrinsics.checkNotNullParameter(fue, "p0");
                return Boolean.valueOf(SelectionAlbumWithSortFragment.j5((SelectionAlbumWithSortFragment) this.receiver, fue));
            }
        };
        l5.getClass();
        Intrinsics.checkNotNullParameter(gVar, "handler");
        l5.c.remove(gVar);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i2, boolean z) {
        super.onSelectItemChange(i2, z);
        k5(SetsKt.setOf(Integer.valueOf(i2)), z);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set, "positions");
        k5(set, z);
    }
}
