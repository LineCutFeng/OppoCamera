package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionSortPreviewViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionMainAlbumSetTabWithSortFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMainAlbumSetTabWithSortFragment;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMainAlbumSetTabFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionMainAlbumSetTabWithSortFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMainAlbumSetTabWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMainAlbumSetTabWithSortFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,62:1\n79#2,4:63\n162#3,8:67\n*S KotlinDebug\n*F\n+ 1 SelectionMainAlbumSetTabWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMainAlbumSetTabWithSortFragment\n*L\n35#1:63,4\n60#1:67,8\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionMainAlbumSetTabWithSortFragment extends SelectionMainAlbumSetTabFragment {
    public static final /* synthetic */ int K0 = 0;
    public final Lazy J0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SelectionSortPreviewViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionMainAlbumSetTabWithSortFragment$special$$inlined$activityViewModels$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new c(this));

    /* compiled from: SelectionMainAlbumSetTabWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<List<? extends fue>, Unit> {
        public a(Object obj) {
            super(1, obj, SelectionMainAlbumSetTabWithSortFragment.class, "onSelectedOrderedPathsChanged", "onSelectedOrderedPathsChanged(Ljava/util/List;)V", 0);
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
            SelectionMainAlbumSetTabWithSortFragment selectionMainAlbumSetTabWithSortFragment = (SelectionMainAlbumSetTabWithSortFragment) this.receiver;
            int i = SelectionMainAlbumSetTabWithSortFragment.K0;
            RecyclerView recyclerView = selectionMainAlbumSetTabWithSortFragment.j0;
            if (recyclerView != null) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), selectionMainAlbumSetTabWithSortFragment.Q3());
            }
        }
    }

    /* compiled from: SelectionMainAlbumSetTabWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13411a;

        public b(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f13411a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13411a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13411a;
        }

        public final int hashCode() {
            return this.f13411a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13411a.invoke(obj);
        }
    }

    /* compiled from: SelectionMainAlbumSetTabWithSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ViewModelProvider.Factory> {
        final /* synthetic */ SelectionMainAlbumSetTabWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SelectionMainAlbumSetTabWithSortFragment selectionMainAlbumSetTabWithSortFragment) {
            super(0);
            this.this$0 = selectionMainAlbumSetTabWithSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return this.this$0.getDefaultViewModelProviderFactory();
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionMainAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int Q3() {
        boolean z;
        List<fue> value = ((SelectionSortPreviewViewModel) this.J0.getValue()).b.getValue();
        if (value == null || value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return super.Q3();
        }
        if (!this.C0.getSelectMulti()) {
            return getResources().getDimensionPixelSize(R$dimen.main_all_album_fragment_padding_bottom);
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.main_selection_timeline_for_video_editor_padding_bottom) + getResources().getDimensionPixelSize(R$dimen.main_selection_album_set_fragment_padding_bottom_append);
        if (!W()) {
            return dimensionPixelSize + i1(true);
        }
        return dimensionPixelSize;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionMainAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ((SelectionSortPreviewViewModel) this.J0.getValue()).b.observe(getViewLifecycleOwner(), new b(new a(this)));
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionMainAlbumSetTabFragment
    public final pkh z4() {
        return new pkh("router://base/selection_album_for_video_editor_fragment");
    }
}
