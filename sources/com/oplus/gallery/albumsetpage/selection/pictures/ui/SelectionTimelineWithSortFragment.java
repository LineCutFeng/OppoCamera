package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g1l;
import com.oplus.aiunit.vision.glb;
import com.oplus.aiunit.vision.hza;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.suj;
import com.oplus.aiunit.vision.tt;
import com.oplus.aiunit.vision.tuj;
import com.oplus.aiunit.vision.uuj;
import com.oplus.aiunit.vision.vuj;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wuj;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zuj;
import com.oplus.gallery.albumsetpage.R$plurals;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionSortPreviewViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionTimelineTabViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionTimelineWithSortViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SelectionTimelineWithSortFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineWithSortFragment;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineTabFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionTimelineWithSortFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionTimelineWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineWithSortFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n56#2,3:188\n79#2,4:191\n1864#3,3:195\n766#3:198\n857#3,2:199\n1603#3,9:201\n1855#3:210\n1856#3:212\n1612#3:213\n1855#3,2:215\n1#4:211\n1#4:214\n*S KotlinDebug\n*F\n+ 1 SelectionTimelineWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineWithSortFragment\n*L\n54#1:188,3\n56#1:191,4\n92#1:195,3\n123#1:198\n123#1:199,2\n123#1:201,9\n123#1:210\n123#1:212\n123#1:213\n127#1:215,2\n123#1:211\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionTimelineWithSortFragment extends SelectionTimelineTabFragment {
    public static final /* synthetic */ int q1 = 0;
    public final Lazy o1 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionTimelineWithSortViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment$special$$inlined$viewModels$default$2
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
    }, new h(this));
    public final Lazy p1 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionSortPreviewViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment$special$$inlined$activityViewModels$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new g(this));

    /* compiled from: SelectionTimelineWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13421a;

        static {
            int[] iArr = new int[SelectLimitType.values().length];
            try {
                iArr[SelectLimitType.LIMIT_MAX_COUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13421a = iArr;
        }
    }

    /* compiled from: SelectionTimelineWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<List<? extends fue>, Unit> {
        public b(Object obj) {
            super(1, obj, SelectionTimelineWithSortFragment.class, "onSelectedOrderedPathsChanged", "onSelectedOrderedPathsChanged(Ljava/util/List;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
            invoke((List<fue>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<fue> list) {
            SelectionTimelineWithSortViewModel T4;
            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar;
            Intrinsics.checkNotNullParameter(list, "p0");
            SelectionTimelineWithSortFragment selectionTimelineWithSortFragment = (SelectionTimelineWithSortFragment) this.receiver;
            int i = SelectionTimelineWithSortFragment.q1;
            selectionTimelineWithSortFragment.getClass();
            kg8.c("SelectionTimelineWithSortFragment", 3, new tuj(list));
            selectionTimelineWithSortFragment.t4();
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SelectionTimelineWithSortViewModel T42 = selectionTimelineWithSortFragment.T4();
                String L = selectionTimelineWithSortFragment.T4().L();
                String fue = ((fue) obj).toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                int M = T42.M(L, fue);
                if (!(M == -1 || (eVar = (T4 = selectionTimelineWithSortFragment.T4()).p) == null)) {
                    eVar.a(new wuj(M, eVar, T4, i3));
                }
                i2 = i3;
            }
        }
    }

    /* compiled from: SelectionTimelineWithSortFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment$onDataReloadFinish$1", f = "SelectionTimelineWithSortFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSelectionTimelineWithSortFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionTimelineWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineWithSortFragment$onDataReloadFinish$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1855#2,2:188\n*S KotlinDebug\n*F\n+ 1 SelectionTimelineWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineWithSortFragment$onDataReloadFinish$1\n*L\n136#1:188,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SelectionTimelineWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SelectionTimelineWithSortFragment selectionTimelineWithSortFragment, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = selectionTimelineWithSortFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SelectionTimelineWithSortViewModel T4;
            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SelectionTimelineWithSortFragment selectionTimelineWithSortFragment = this.this$0;
                int i = SelectionTimelineWithSortFragment.q1;
                List<fue> list = selectionTimelineWithSortFragment.S4().f13430a;
                if (list != null) {
                    SelectionTimelineWithSortFragment selectionTimelineWithSortFragment2 = this.this$0;
                    for (fue fue : list) {
                        SelectionTimelineWithSortViewModel T42 = selectionTimelineWithSortFragment2.T4();
                        String L = selectionTimelineWithSortFragment2.T4().L();
                        String fue2 = fue.toString();
                        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
                        int M = T42.M(L, fue2);
                        if (M >= 0 && (eVar = (T4 = selectionTimelineWithSortFragment2.T4()).p) != null) {
                            eVar.a(new vuj(M, eVar, T4));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SelectionTimelineWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13422a;

        public f(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "function");
            this.f13422a = bVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13422a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13422a;
        }

        public final int hashCode() {
            return this.f13422a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13422a.invoke(obj);
        }
    }

    /* compiled from: SelectionTimelineWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<ViewModelProvider.Factory> {
        final /* synthetic */ SelectionTimelineWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SelectionTimelineWithSortFragment selectionTimelineWithSortFragment) {
            super(0);
            this.this$0 = selectionTimelineWithSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.this$0.getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: SelectionTimelineWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<ViewModelProvider.Factory> {
        final /* synthetic */ SelectionTimelineWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SelectionTimelineWithSortFragment selectionTimelineWithSortFragment) {
            super(0);
            this.this$0 = selectionTimelineWithSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.this$0.getDefaultViewModelProviderFactory();
        }
    }

    public static final boolean Q4(SelectionTimelineWithSortFragment selectionTimelineWithSortFragment, fue fue) {
        boolean z;
        selectionTimelineWithSortFragment.getClass();
        kg8.c("SelectionTimelineWithSortFragment", 3, new uuj(fue));
        SelectionTimelineWithSortViewModel T4 = selectionTimelineWithSortFragment.T4();
        String L = selectionTimelineWithSortFragment.T4().L();
        String fue2 = fue.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
        int M = T4.M(L, fue2);
        if (M != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            selectionTimelineWithSortFragment.T4().d0.r(M, fue, true);
        }
        return z;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineTabFragment
    public final void O4(SelectLimitType selectLimitType) {
        String str;
        Intrinsics.checkNotNullParameter(selectLimitType, "selectLimitType");
        if (a.f13421a[selectLimitType.ordinal()] == 1) {
            String quantityString = getResources().getQuantityString(R$plurals.videoeditor_import_tip, 50, 50);
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            kim.h(quantityString);
            FragmentActivity activity = getActivity();
            String fromWhere = N4().getFromWhere();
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
        super.O4(selectLimitType);
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineTabFragment
    public final SelectionTimelineTabViewModel P4() {
        return T4();
    }

    public final void R4(Set<Integer> set, boolean z) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) next).intValue() < 0) {
                z2 = false;
            }
            if (z2) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            fue S = T4().S(((Number) it2.next()).intValue());
            if (S != null) {
                arrayList2.add(S);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return;
        }
        if (z) {
            S4().y(arrayList2);
            return;
        }
        for (Number number : set) {
            int intValue = number.intValue();
            SelectionTimelineWithSortViewModel T4 = T4();
            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = T4.p;
            if (eVar != null) {
                eVar.a(new wuj(intValue, eVar, T4, -1));
            }
        }
        S4().z(arrayList2);
    }

    public final SelectionSortPreviewViewModel S4() {
        return (SelectionSortPreviewViewModel) this.p1.getValue();
    }

    public final SelectionTimelineWithSortViewModel T4() {
        return (SelectionTimelineWithSortViewModel) this.o1.getValue();
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineTabFragment, com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        ArrayList<String> stringArrayList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        Bundle arguments = getArguments();
        if (!(arguments == null || (stringArrayList = arguments.getStringArrayList("selected_paths")) == null)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new suj(stringArrayList, this, null), 2, null);
        }
        SelectionSortPreviewViewModel S4 = S4();
        S4.b.observe(getViewLifecycleOwner(), new f(new b(this)));
        c cVar = new Function1<fue, Boolean>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment.c
            public final Boolean invoke(fue fue) {
                Intrinsics.checkNotNullParameter(fue, "p0");
                return Boolean.valueOf(SelectionTimelineWithSortFragment.Q4((SelectionTimelineWithSortFragment) this.receiver, fue));
            }
        };
        Intrinsics.checkNotNullParameter(cVar, "handler");
        ArrayList arrayList = S4.c;
        if (!arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final List<jt1<?>> g4() {
        boolean z;
        Object obj;
        Lazy lazy = bbm.f2297a;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        glb b2 = bbm.b(S2(), requireContext);
        if (!this.N0 || !this.M0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            obj = new hza(b2, LifecycleOwnerKt.getLifecycleScope(this));
        } else {
            obj = new g1l(b2, LifecycleOwnerKt.getLifecycleScope(this));
        }
        return CollectionsKt.listOf(obj);
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineTabFragment, com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final TimelineViewModel i4() {
        return T4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void j4(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        super.j4(str);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new d(this, null), 2, null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        SelectionSortPreviewViewModel S4 = S4();
        e eVar = new Function1<fue, Boolean>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment.e
            public final Boolean invoke(fue fue) {
                Intrinsics.checkNotNullParameter(fue, "p0");
                return Boolean.valueOf(SelectionTimelineWithSortFragment.Q4((SelectionTimelineWithSortFragment) this.receiver, fue));
            }
        };
        S4.getClass();
        Intrinsics.checkNotNullParameter(eVar, "handler");
        S4.c.remove(eVar);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.hbe
    public final void onSelectItemChange(int i, boolean z) {
        super.onSelectItemChange(i, z);
        R4(SetsKt.setOf(Integer.valueOf(i)), z);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.aiunit.vision.hbe
    public final void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        super.onSelectItemsChange(set, z);
        R4(set, z);
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void t4() {
        boolean z;
        List<fue> value = S4().b.getValue();
        int i = 0;
        if (value == null || value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            super.t4();
        } else if (getActivity() != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.main_timeline_margin_top);
            if (N4().getSelectMulti()) {
                i = getResources().getDimensionPixelSize(R$dimen.main_selection_timeline_for_video_editor_padding_bottom) + getResources().getDimensionPixelSize(R$dimen.main_timeline_view_padding_bottom);
                if (!W()) {
                    i += i1(true);
                }
            }
            kg8.e(this.e0, bic.a("refreshTimelineViewPadding, timelineBottomPadding=", i), null);
            TimelineView P3 = P3();
            P3.setPadding(P3.getPaddingLeft(), dimensionPixelSize, P3.getPaddingRight(), i);
            FastScrollerButtonView fastScrollerButtonView = this.j0;
            if (fastScrollerButtonView != null) {
                zln.p(fastScrollerButtonView, 0, dimensionPixelSize, 0, i, 5);
            }
        }
    }
}
