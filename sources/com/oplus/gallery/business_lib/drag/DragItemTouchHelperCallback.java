package com.oplus.gallery.business_lib.drag;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.gei;
import com.oplus.aiunit.vision.hei;
import com.oplus.aiunit.vision.lei;
import com.oplus.aiunit.vision.w8a;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DragItemTouchHelperCallback.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/drag/DragItemTouchHelperCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class DragItemTouchHelperCallback extends ItemTouchHelper.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final w8a f13553a;
    public final gei b;
    public BaseListViewHolder<?> c;
    public int d = -1;

    public DragItemTouchHelperCallback(DraggableListAdapter draggableListAdapter, gei gei) {
        Intrinsics.checkNotNullParameter(draggableListAdapter, "draggable");
        Intrinsics.checkNotNullParameter(gei, "rvDragSortAnimationHelper");
        this.f13553a = draggableListAdapter;
        this.b = gei;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder viewHolder, List<? extends RecyclerView.ViewHolder> list, int i, int i2) {
        int bottom;
        int abs;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        Intrinsics.checkNotNullParameter(viewHolder, "selected");
        Intrinsics.checkNotNullParameter(list, "dropTargets");
        int width = viewHolder.itemView.getWidth() + i;
        int height = viewHolder.itemView.getHeight() + i2;
        int left2 = i - viewHolder.itemView.getLeft();
        int top = i2 - viewHolder.itemView.getTop();
        int size = list.size();
        RecyclerView.ViewHolder viewHolder2 = null;
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView.ViewHolder viewHolder3 = (RecyclerView.ViewHolder) list.get(i4);
            if (left2 > 0 && (right = viewHolder3.itemView.getRight() - width) < 0 && viewHolder3.itemView.getRight() > viewHolder.itemView.getRight() && (abs4 = Math.abs(right)) > i3) {
                viewHolder2 = viewHolder3;
                i3 = abs4;
            }
            if (left2 < 0 && (left = viewHolder3.itemView.getLeft() - i) > 0 && viewHolder3.itemView.getLeft() < viewHolder.itemView.getLeft() && (abs3 = Math.abs(left)) > i3) {
                viewHolder2 = viewHolder3;
                i3 = abs3;
            }
            if (top < 0) {
                int height2 = ((viewHolder3.itemView.getHeight() / 2) + viewHolder3.itemView.getTop()) - i2;
                if (height2 > 0) {
                    if ((viewHolder3.itemView.getHeight() / 2) + viewHolder3.itemView.getTop() < viewHolder.itemView.getTop() && (abs2 = Math.abs(height2)) > i3) {
                        viewHolder2 = viewHolder3;
                        i3 = abs2;
                    }
                }
            }
            if (top > 0 && (bottom = (viewHolder3.itemView.getBottom() - (viewHolder3.itemView.getHeight() / 2)) - height) < 0 && viewHolder3.itemView.getBottom() - (viewHolder3.itemView.getHeight() / 2) > viewHolder.itemView.getBottom() && (abs = Math.abs(bottom)) > i3) {
                viewHolder2 = viewHolder3;
                i3 = abs;
            }
        }
        return viewHolder2;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean isLongPressDragEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        View view;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(viewHolder2, TypedValues.AttributesType.S_TARGET);
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        BaseListViewHolder<?> baseListViewHolder = this.c;
        if (baseListViewHolder == null || (view = baseListViewHolder.f15517a) == null) {
            return true;
        }
        view.performHapticFeedback(302);
        this.f13553a.k(viewHolder.getBindingAdapterPosition(), viewHolder2.getBindingAdapterPosition(), view);
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        AnimatorSet animatorSet;
        boolean z2;
        AnimatorSet animatorSet2;
        gei gei = this.b;
        w8a w8a = this.f13553a;
        if (i == 0) {
            BaseListViewHolder<?> baseListViewHolder = this.c;
            if (baseListViewHolder != null) {
                int i2 = this.d;
                int bindingAdapterPosition = baseListViewHolder.getBindingAdapterPosition();
                View view = baseListViewHolder.f15517a;
                w8a.u(i2, bindingAdapterPosition, view, null);
                this.d = -1;
                if (view == null) {
                    gei.getClass();
                    return;
                }
                AnimatorSet animatorSet3 = gei.f4553a;
                if (animatorSet3 == null || !animatorSet3.isRunning()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && (animatorSet = gei.f4553a) != null) {
                    animatorSet.end();
                }
                gei.f = ObjectAnimator.ofFloat(view, "scaleX", gei.j, 1.0f);
                gei.g = ObjectAnimator.ofFloat(view, "scaleY", gei.j, 1.0f);
                gei.h = ObjectAnimator.ofFloat(view, "elevation", 16.0f, 0.0f);
                AnimatorSet animatorSet4 = new AnimatorSet();
                animatorSet4.setDuration(400L);
                animatorSet4.setInterpolator(gei.k);
                animatorSet4.play(gei.h).with(gei.g).with(gei.f);
                animatorSet4.addListener(new hei(view, gei));
                animatorSet4.start();
                gei.e = animatorSet4;
            }
        } else if (viewHolder instanceof BaseListViewHolder) {
            BaseListViewHolder<?> baseListViewHolder2 = (BaseListViewHolder) viewHolder;
            this.d = baseListViewHolder2.getBindingAdapterPosition();
            View view2 = baseListViewHolder2.f15517a;
            w8a.w(view2, null);
            this.c = baseListViewHolder2;
            if (view2 == null) {
                gei.getClass();
                return;
            }
            AnimatorSet animatorSet5 = gei.e;
            if (animatorSet5 == null || !animatorSet5.isRunning()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && (animatorSet2 = gei.e) != null) {
                animatorSet2.end();
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, "elevation", 0.0f, 16.0f);
            ofFloat.setDuration(300L);
            ofFloat.setInterpolator(gei.l);
            gei.b = ofFloat;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, gei.j);
            ofFloat2.setDuration(300L);
            Interpolator interpolator = gei.k;
            ofFloat2.setInterpolator(interpolator);
            gei.c = ofFloat2;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, gei.j);
            ofFloat3.setDuration(300L);
            ofFloat3.setInterpolator(interpolator);
            gei.d = ofFloat3;
            AnimatorSet animatorSet6 = new AnimatorSet();
            animatorSet6.play(gei.b).with(gei.d).with(gei.c);
            animatorSet6.addListener(new lei(view2, gei));
            animatorSet6.start();
            gei.f4553a = animatorSet6;
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }
}
