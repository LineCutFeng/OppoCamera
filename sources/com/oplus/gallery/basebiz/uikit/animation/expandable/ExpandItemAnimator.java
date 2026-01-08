package com.oplus.gallery.basebiz.uikit.animation.expandable;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.bf8;
import com.oplus.aiunit.vision.kv0;
import com.oplus.aiunit.vision.nv0;
import com.oplus.aiunit.vision.oe7;
import com.oplus.aiunit.vision.pe7;
import com.oplus.aiunit.vision.smn;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExpandItemAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/animation/expandable/ExpandItemAnimator;", "Landroidx/recyclerview/widget/SimpleItemAnimator;", "<init>", "()V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nExpandItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandItemAnimator.kt\ncom/oplus/gallery/basebiz/uikit/animation/expandable/ExpandItemAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1855#2,2:258\n1855#2,2:260\n1855#2,2:262\n1855#2,2:264\n1855#2,2:266\n1855#2,2:268\n*S KotlinDebug\n*F\n+ 1 ExpandItemAnimator.kt\ncom/oplus/gallery/basebiz/uikit/animation/expandable/ExpandItemAnimator\n*L\n121#1:258,2\n130#1:260,2\n215#1:262,2\n220#1:264,2\n225#1:266,2\n136#1:268,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ExpandItemAnimator extends SimpleItemAnimator {
    public static final COUIMoveEaseInterpolator f = new COUIMoveEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final ViewHolderSet f13490a = new ViewHolderSet();
    public final ViewHolderSet b = new ViewHolderSet();
    public final ViewHolderSet c = new ViewHolderSet();
    public final ArrayList<ViewHolderStateOperator> d = new ArrayList<>();
    public Function0<Unit> e;

    /* compiled from: ExpandItemAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ViewHolderStateOperator, Boolean> {
        final /* synthetic */ RecyclerView.ViewHolder $item;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecyclerView.ViewHolder viewHolder) {
            super(1);
            this.$item = viewHolder;
        }

        public final Boolean invoke(ViewHolderStateOperator viewHolderStateOperator) {
            Intrinsics.checkNotNullParameter(viewHolderStateOperator, "it");
            return Boolean.valueOf(viewHolderStateOperator.f13491a == this.$item);
        }
    }

    public final void a(ViewHolderStateOperator viewHolderStateOperator, float f2) {
        this.d.add(viewHolderStateOperator);
        ViewPropertyAnimator animate = viewHolderStateOperator.f13491a.itemView.animate();
        ViewPropertyAnimator interpolator = animate.setDuration(300).setInterpolator(f);
        nv0 nv0 = viewHolderStateOperator.d;
        interpolator.translationX(nv0.c.b.floatValue()).translationY(nv0.d.b.floatValue()).setUpdateListener(new oe7(viewHolderStateOperator, 0)).setListener(new pe7(animate, this, viewHolderStateOperator));
        if (f2 > -1.0f) {
            animate.alpha(f2);
        }
        animate.start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.animate().cancel();
        viewHolder.itemView.setAlpha(0.0f);
        this.f13490a.add(new ViewHolderStateOperator(viewHolder));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(viewHolder2, "newHolder");
        if (viewHolder == viewHolder2) {
            animateMove(viewHolder, i, i2, i3, i4);
            return true;
        }
        viewHolder.itemView.animate().cancel();
        viewHolder2.itemView.animate().cancel();
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Float, T] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Float, T] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Float, T] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Float, T] */
    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.animate().cancel();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ViewHolderStateOperator viewHolderStateOperator = new ViewHolderStateOperator(viewHolder);
        nv0 nv0 = viewHolderStateOperator.d;
        kv0<Float> kv0 = nv0.c;
        smn smn = viewHolderStateOperator.c;
        kv0.f6478a = Float.valueOf(smn.c - ((float) i5));
        nv0.c.b = Float.valueOf(smn.c);
        nv0.d.f6478a = Float.valueOf(smn.d - ((float) i6));
        nv0.d.b = Float.valueOf(smn.d);
        this.c.add(viewHolderStateOperator);
        viewHolderStateOperator.b(ViewHolderStateOperator.AnimateType.MOVE, 0, 0);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.animate().cancel();
        this.b.add(new ViewHolderStateOperator(viewHolder));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, MapController.ITEM_LAYER_TAG);
        viewHolder.itemView.animate().cancel();
        CollectionsKt.removeAll((List) this.d, (Function1) new a(viewHolder));
        this.f13490a.removeViewHolder(viewHolder);
        this.c.removeViewHolder(viewHolder);
        this.b.removeViewHolder(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        ArrayList<ViewHolderStateOperator> arrayList = this.d;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                ViewHolderStateOperator viewHolderStateOperator = arrayList.get(size);
                Intrinsics.checkNotNullExpressionValue(viewHolderStateOperator, "get(...)");
                ViewHolderStateOperator viewHolderStateOperator2 = viewHolderStateOperator;
                viewHolderStateOperator2.f13491a.itemView.animate().cancel();
                viewHolderStateOperator2.c();
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        arrayList.clear();
        ViewHolderSet viewHolderSet = this.f13490a;
        for (ViewHolderStateOperator viewHolderStateOperator3 : viewHolderSet) {
            viewHolderStateOperator3.f13491a.itemView.animate().cancel();
            viewHolderStateOperator3.c();
        }
        viewHolderSet.clear();
        ViewHolderSet viewHolderSet2 = this.c;
        for (ViewHolderStateOperator viewHolderStateOperator4 : viewHolderSet2) {
            viewHolderStateOperator4.f13491a.itemView.animate().cancel();
            viewHolderStateOperator4.c();
        }
        viewHolderSet2.clear();
        ViewHolderSet viewHolderSet3 = this.b;
        for (ViewHolderStateOperator viewHolderStateOperator5 : viewHolderSet3) {
            viewHolderStateOperator5.f13491a.itemView.animate().cancel();
            viewHolderStateOperator5.c();
        }
        viewHolderSet3.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final long getAddDuration() {
        return 300;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final long getMoveDuration() {
        return 300;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final long getRemoveDuration() {
        return 300;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.f13490a.isEmpty()) || (!this.b.isEmpty()) || (!this.c.isEmpty()) || (!this.d.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        boolean z;
        long j;
        if (isRunning()) {
            ViewHolderSet viewHolderSet = this.b;
            boolean z2 = true;
            boolean z3 = !viewHolderSet.isEmpty();
            int i = 0;
            ViewHolderSet viewHolderSet2 = this.c;
            ViewHolderSet viewHolderSet3 = this.f13490a;
            if ((!z3 || !(!viewHolderSet2.isEmpty())) && (!(!viewHolderSet3.isEmpty()) || !(!viewHolderSet2.isEmpty()))) {
                z = false;
            } else {
                z = true;
            }
            if (viewHolderSet.size() > 0) {
                i = viewHolderSet.first().f13491a.itemView.getTop();
                viewHolderSet.first().getClass();
                Intrinsics.checkNotNullParameter(viewHolderSet, "viewHolderSet");
                ViewHolderStateOperator.a(viewHolderSet, ViewHolderStateOperator.AnimateType.REMOVE);
                Iterator<ViewHolderStateOperator> it = viewHolderSet.iterator();
                while (it.hasNext()) {
                    a(it.next(), 0.0f);
                }
                viewHolderSet.clear();
            } else {
                z2 = false;
            }
            if (viewHolderSet3.size() > 0) {
                viewHolderSet3.first().getClass();
                Intrinsics.checkNotNullParameter(viewHolderSet3, "viewHolderSet");
                ViewHolderStateOperator.a(viewHolderSet3, ViewHolderStateOperator.AnimateType.ADD);
                Iterator<ViewHolderStateOperator> it2 = viewHolderSet3.iterator();
                while (it2.hasNext()) {
                    a(it2.next(), 1.0f);
                }
                viewHolderSet3.clear();
            }
            bf8 bf8 = new bf8(this, 3);
            if (z) {
                View view = viewHolderSet2.first().f13491a.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                ViewHolderStateOperator first = viewHolderSet2.first();
                if (((float) first.f13491a.itemView.getTop()) - (first.d.d.b.floatValue() - first.d.d.f6478a.floatValue()) >= ((float) i) || !z2) {
                    j = 16;
                } else {
                    setMoveDuration(150);
                    j = 180;
                }
                ViewCompat.postOnAnimationDelayed(view, bf8, j);
                return;
            }
            bf8.run();
        }
    }
}
