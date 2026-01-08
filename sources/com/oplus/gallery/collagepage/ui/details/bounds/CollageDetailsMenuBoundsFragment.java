package com.oplus.gallery.collagepage.ui.details.bounds;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.a84;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oj1;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.w74;
import com.oplus.aiunit.vision.y74;
import com.oplus.aiunit.vision.z74;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsViewBinder;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import com.oplus.gallery.foundation.ui.BaseUiFragment;
import com.oplus.gallery.foundation.util.R$dimen;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CollageDetailsMenuBoundsFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsFragment;", "Lcom/oplus/gallery/foundation/ui/BaseUiFragment;", "<init>", "()V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollageDetailsMenuBoundsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageDetailsMenuBoundsFragment.kt\ncom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,57:1\n78#2,5:58\n*S KotlinDebug\n*F\n+ 1 CollageDetailsMenuBoundsFragment.kt\ncom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsFragment\n*L\n34#1:58,5\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageDetailsMenuBoundsFragment extends BaseUiFragment {
    public final Lazy e = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(CollageViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.fragment_collage_details_menu_bounds, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        boolean z;
        List<oj1> list;
        CollageDetailsMenuBoundsViewBinder$bind$colorListLayoutManager$1 collageDetailsMenuBoundsViewBinder$bind$colorListLayoutManager$1;
        RecyclerView.ItemDecoration itemDecoration;
        boolean z2;
        Resources resources;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CollageDetailsMenuBoundsViewBinder collageDetailsMenuBoundsViewBinder = new CollageDetailsMenuBoundsViewBinder();
        CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel = (CollageDetailsMenuBoundsViewModel) ((CollageViewModel) this.e.getValue()).m.getValue();
        FragmentActivity activity = getActivity();
        boolean z3 = false;
        if (activity == null || (resources = activity.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            i = 0;
        } else {
            i = displayMetrics.widthPixels;
        }
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(collageDetailsMenuBoundsViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Rect rect = ogj.f8043a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i >= context.getResources().getDimensionPixelSize(R$dimen.common_middle_screen_width)) {
            z = true;
        } else {
            z = false;
        }
        a84 a84 = collageDetailsMenuBoundsViewModel.c.getValue().f13878a;
        if (a84 == null || (list = a84.f1824a) == null) {
            list = CollectionsKt.emptyList();
        }
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CollageColorListAdapter collageColorListAdapter = new CollageColorListAdapter(context2, list);
        Iterator<oj1> it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            oj1 next = it.next();
            if (a84 == null || next.f8079a != a84.b) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                break;
            }
            i2++;
        }
        collageColorListAdapter.L(i2);
        collageColorListAdapter.f = new w74(collageDetailsMenuBoundsViewModel);
        collageColorListAdapter.l = false;
        if (z) {
            collageDetailsMenuBoundsViewBinder$bind$colorListLayoutManager$1 = new GridLayoutManager(view.getContext()) { // from class: com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsViewBinder$bind$colorListLayoutManager$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            };
        } else {
            collageDetailsMenuBoundsViewBinder$bind$colorListLayoutManager$1 = new LinearLayoutManager(view.getContext(), 0, false);
        }
        if (z) {
            itemDecoration = new CollageDetailsMenuBoundsViewBinder.ColorGridItemDecoration();
        } else {
            itemDecoration = new CollageDetailsMenuBoundsViewBinder.ColorListItemDecoration();
        }
        CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter = new CollageDetailsMenuBoundsAdapter(collageColorListAdapter, collageDetailsMenuBoundsViewModel.c.getValue().b, collageDetailsMenuBoundsViewBinder$bind$colorListLayoutManager$1, itemDecoration, new z74(collageDetailsMenuBoundsViewModel));
        EditorLinearListView editorLinearListView = (EditorLinearListView) view.findViewById(R$id.bounds_list);
        editorLinearListView.setAdapter(collageDetailsMenuBoundsAdapter);
        editorLinearListView.setLayoutManager(new LinearLayoutManager(editorLinearListView.getContext(), 1, false));
        if (editorLinearListView.computeVerticalScrollRange() > editorLinearListView.getHeight()) {
            z3 = true;
        }
        editorLinearListView.setOverScrollEnable(z3);
        editorLinearListView.addItemDecoration(new CollageDetailsMenuBoundsViewBinder.BoundsListItemDecoration());
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new y74(this, collageDetailsMenuBoundsViewModel, collageColorListAdapter, list, collageDetailsMenuBoundsViewBinder, collageDetailsMenuBoundsAdapter, editorLinearListView, null), 3, null);
    }
}
