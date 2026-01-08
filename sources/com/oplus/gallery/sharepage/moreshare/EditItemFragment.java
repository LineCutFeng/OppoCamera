package com.oplus.gallery.sharepage.moreshare;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bv5;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.m26;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n26;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.x6k;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.moreshare.adaptor.EditItemAdapter;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditItemFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/EditItemFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Lcom/oplus/aiunit/vision/bv5;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditItemFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditItemFragment.kt\ncom/oplus/gallery/sharepage/moreshare/EditItemFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n78#2,5:128\n262#3,2:133\n262#3,2:136\n1#4:135\n*S KotlinDebug\n*F\n+ 1 EditItemFragment.kt\ncom/oplus/gallery/sharepage/moreshare/EditItemFragment\n*L\n45#1:128,5\n75#1:133,2\n119#1:136,2\n*E\n"})
/* loaded from: classes10.dex */
public final class EditItemFragment extends BaseFragment implements bv5 {
    public EditItemAdapter C;
    public EditItemAdapter D;
    public LinearLayout E;
    public ItemTouchHelper F;
    public final Lazy G = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ShareInnerViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharepage.moreshare.EditItemFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharepage.moreshare.EditItemFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    public static final void G2(EditItemFragment editItemFragment) {
        int i;
        LinearLayout linearLayout = editItemFragment.E;
        if (linearLayout != null) {
            if (!((ShareInnerViewModel) editItemFragment.G.getValue()).e0.isEmpty()) {
                i = 0;
            } else {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
        EditItemAdapter editItemAdapter = editItemFragment.C;
        if (editItemAdapter != null) {
            editItemAdapter.notifyDataSetChanged();
        }
        EditItemAdapter editItemAdapter2 = editItemFragment.D;
        if (editItemAdapter2 != null) {
            editItemAdapter2.notifyDataSetChanged();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        LinearLayout linearLayout;
        COUIRecyclerView cOUIRecyclerView;
        COUIRecyclerView cOUIRecyclerView2;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        View view2 = this.v;
        if (view2 != null) {
            linearLayout = (LinearLayout) view2.findViewById(R$id.pinnable_item_layout);
        } else {
            linearLayout = null;
        }
        this.E = linearLayout;
        ShareInnerViewModel shareInnerViewModel = (ShareInnerViewModel) this.G.getValue();
        shareInnerViewModel.d0.clear();
        shareInnerViewModel.e0.clear();
        kwi value = shareInnerViewModel.Y().b.getValue();
        if (value != null) {
            ArrayList arrayList = shareInnerViewModel.d0;
            arrayList.addAll(shareInnerViewModel.b0);
            ArrayList arrayList2 = shareInnerViewModel.e0;
            arrayList2.addAll(shareInnerViewModel.c0);
            Context context = getContext();
            if (context != null) {
                x6k x6k = new x6k(value.f6500a, null, null, new n26(shareInnerViewModel, this), this, 1, 22);
                Intrinsics.checkNotNull(context);
                this.C = new EditItemAdapter(context, arrayList, x6k);
                this.D = new EditItemAdapter(context, arrayList2, new x6k(value.f6500a, null, new m26(shareInnerViewModel, this), null, null, 2, 58));
                LinearLayout linearLayout2 = this.E;
                if (linearLayout2 != null) {
                    if (!arrayList2.isEmpty()) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    linearLayout2.setVisibility(i);
                }
            }
        }
        View view3 = this.v;
        if (view3 != null) {
            cOUIRecyclerView = (COUIRecyclerView) view3.findViewById(R$id.pinned_recycler_view);
        } else {
            cOUIRecyclerView = null;
        }
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setLayoutManager(new COUILinearLayoutManager(cOUIRecyclerView.getContext(), 1, false));
            cOUIRecyclerView.setAdapter(this.C);
            cOUIRecyclerView.setNestedScrollingEnabled(false);
            cOUIRecyclerView.addItemDecoration(new COUIRecyclerView.COUIRecyclerViewItemDecoration(cOUIRecyclerView.getContext()));
            cOUIRecyclerView.setForceDarkAllowed(false);
        }
        EditItemAdapter editItemAdapter = this.C;
        if (editItemAdapter != null) {
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new PinnedItemTouchHelperCallback(editItemAdapter));
            this.F = itemTouchHelper;
            itemTouchHelper.attachToRecyclerView(cOUIRecyclerView);
        }
        View view4 = this.v;
        if (view4 != null) {
            cOUIRecyclerView2 = (COUIRecyclerView) view4.findViewById(R$id.pinnable_recycler_view);
        } else {
            cOUIRecyclerView2 = null;
        }
        if (cOUIRecyclerView2 != null) {
            cOUIRecyclerView2.setLayoutManager(new COUILinearLayoutManager(cOUIRecyclerView2.getContext(), 1, false));
            cOUIRecyclerView2.setAdapter(this.D);
            cOUIRecyclerView2.setNestedScrollingEnabled(false);
            cOUIRecyclerView2.addItemDecoration(new COUIRecyclerView.COUIRecyclerViewItemDecoration(cOUIRecyclerView2.getContext()));
            cOUIRecyclerView2.setForceDarkAllowed(false);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_edit_item;
    }

    @Override // com.oplus.aiunit.vision.bv5
    public final void i0(RecyclerView.ViewHolder viewHolder) {
        ItemTouchHelper itemTouchHelper;
        if (viewHolder != null && (itemTouchHelper = this.F) != null) {
            itemTouchHelper.startDrag(viewHolder);
        }
    }
}
