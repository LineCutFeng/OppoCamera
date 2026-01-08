package com.oplus.gallery.sharepage.moreshare;

import android.animation.AnimatorSet;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zbb;
import com.oplus.gallery.sharepage.moreshare.adaptor.EditItemAdapter;
import com.oplus.gallery.sharepage.moreshare.widget.ItemViewHolder;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: PinnedItemTouchHelperCallback.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/PinnedItemTouchHelperCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPinnedItemTouchHelperCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinnedItemTouchHelperCallback.kt\ncom/oplus/gallery/sharepage/moreshare/PinnedItemTouchHelperCallback\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,149:1\n302#2:150\n302#2:151\n302#2:152\n*S KotlinDebug\n*F\n+ 1 PinnedItemTouchHelperCallback.kt\ncom/oplus/gallery/sharepage/moreshare/PinnedItemTouchHelperCallback\n*L\n40#1:150\n52#1:151\n103#1:152\n*E\n"})
/* loaded from: classes10.dex */
public final class PinnedItemTouchHelperCallback extends ItemTouchHelper.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final EditItemAdapter f15471a;
    public ItemViewHolder b;

    public PinnedItemTouchHelperCallback(EditItemAdapter editItemAdapter) {
        Intrinsics.checkNotNullParameter(editItemAdapter, "adapter");
        this.f15471a = editItemAdapter;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder viewHolder, List<RecyclerView.ViewHolder> list, int i, int i2) {
        int bottom;
        int abs;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        boolean z;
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
            RecyclerView.ViewHolder viewHolder3 = list.get(i4);
            if (viewHolder3 instanceof ItemViewHolder) {
                if (((ItemViewHolder) viewHolder3).d.getVisibility() == 8) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                }
            }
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
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof ItemViewHolder) {
            if (((ItemViewHolder) viewHolder).d.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
            }
        }
        return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean isLongPressDragEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        View view;
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(viewHolder2, TypedValues.AttributesType.S_TARGET);
        if (viewHolder2 instanceof ItemViewHolder) {
            if (((ItemViewHolder) viewHolder2).d.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return false;
            }
        }
        ItemViewHolder itemViewHolder = this.b;
        if (!(itemViewHolder == null || (view = itemViewHolder.itemView) == null)) {
            view.performHapticFeedback(302, 0);
        }
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        int bindingAdapterPosition2 = viewHolder2.getBindingAdapterPosition();
        EditItemAdapter editItemAdapter = this.f15471a;
        Collections.swap(editItemAdapter.b, bindingAdapterPosition, bindingAdapterPosition2);
        editItemAdapter.notifyItemMoved(bindingAdapterPosition, bindingAdapterPosition2);
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        ItemViewHolder itemViewHolder;
        AnimatorSet animatorSet;
        boolean z;
        AnimatorSet animatorSet2;
        super.onSelectedChanged(viewHolder, i);
        boolean z2 = false;
        if (i != 0 && (viewHolder instanceof ItemViewHolder)) {
            ItemViewHolder itemViewHolder2 = (ItemViewHolder) viewHolder;
            this.b = itemViewHolder2;
            if (itemViewHolder2 != null) {
                AnimatorSet animatorSet3 = itemViewHolder2.l;
                if (animatorSet3 != null) {
                    if (animatorSet3.isRunning()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && (animatorSet2 = itemViewHolder2.l) != null) {
                        animatorSet2.end();
                    }
                }
                AnimatorSet animatorSet4 = itemViewHolder2.k;
                if (animatorSet4 != null) {
                    animatorSet4.start();
                }
            }
            int bindingAdapterPosition = itemViewHolder2.getBindingAdapterPosition();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("onSelectedChanged: bindingAdapterPosition=%d", Arrays.copyOf(new Object[]{Integer.valueOf(bindingAdapterPosition)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kg8.b("PinnedAppTouchHelperCallback", 3, format);
        }
        if (i == 0 && (itemViewHolder = this.b) != null) {
            AnimatorSet animatorSet5 = itemViewHolder.k;
            if (animatorSet5 != null) {
                if (animatorSet5.isRunning()) {
                    z2 = true;
                }
                if (z2 && (animatorSet = itemViewHolder.k) != null) {
                    animatorSet.end();
                }
            }
            AnimatorSet animatorSet6 = itemViewHolder.l;
            if (animatorSet6 != null) {
                animatorSet6.addListener(new zbb(itemViewHolder));
            }
            AnimatorSet animatorSet7 = itemViewHolder.l;
            if (animatorSet7 != null) {
                animatorSet7.start();
            }
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        kg8.b("PinnedAppTouchHelperCallback", 3, "onSwiped: ");
    }
}
