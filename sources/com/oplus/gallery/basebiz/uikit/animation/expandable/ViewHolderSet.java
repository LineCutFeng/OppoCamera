package com.oplus.gallery.basebiz.uikit.animation.expandable;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.hmn;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderSet.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/animation/expandable/ViewHolderSet;", "Ljava/util/TreeSet;", "Lcom/oplus/gallery/basebiz/uikit/animation/expandable/ViewHolderStateOperator;", "()V", "removeViewHolder", "", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ViewHolderSet extends TreeSet<ViewHolderStateOperator> {
    public ViewHolderSet() {
        super(new hmn());
    }

    /* access modifiers changed from: private */
    public static final int _init_$lambda$0(ViewHolderStateOperator viewHolderStateOperator, ViewHolderStateOperator viewHolderStateOperator2) {
        int i;
        int i2;
        int top = viewHolderStateOperator.f13491a.itemView.getTop();
        int top2 = viewHolderStateOperator2.f13491a.itemView.getTop();
        RecyclerView.ViewHolder viewHolder = viewHolderStateOperator.f13491a;
        RecyclerView.ViewHolder viewHolder2 = viewHolderStateOperator2.f13491a;
        if (top == top2) {
            i2 = viewHolder.itemView.getLeft();
            i = viewHolder2.itemView.getLeft();
        } else {
            i2 = viewHolder.itemView.getTop();
            i = viewHolder2.itemView.getTop();
        }
        return i2 - i;
    }

    public /* bridge */ boolean contains(ViewHolderStateOperator viewHolderStateOperator) {
        return super.contains((Object) viewHolderStateOperator);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ boolean remove(ViewHolderStateOperator viewHolderStateOperator) {
        return super.remove((Object) viewHolderStateOperator);
    }

    public final void removeViewHolder(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Iterator<ViewHolderStateOperator> it = iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ViewHolderStateOperator next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ViewHolderStateOperator viewHolderStateOperator = next;
            if (Intrinsics.areEqual(viewHolderStateOperator.f13491a, viewHolder)) {
                viewHolderStateOperator.c();
                it.remove();
                return;
            }
        }
    }

    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof ViewHolderStateOperator)) {
            return false;
        }
        return contains((ViewHolderStateOperator) obj);
    }

    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof ViewHolderStateOperator)) {
            return false;
        }
        return remove((ViewHolderStateOperator) obj);
    }
}
