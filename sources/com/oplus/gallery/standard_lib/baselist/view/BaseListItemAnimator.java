package com.oplus.gallery.standard_lib.baselist.view;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.d9e;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lr1;
import com.oplus.aiunit.vision.mr1;
import com.oplus.aiunit.vision.nr1;
import com.oplus.aiunit.vision.or1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseListItemAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/standard_lib/baselist/view/BaseListItemAnimator;", "Landroidx/recyclerview/widget/SimpleItemAnimator;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseListItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseListItemAnimator.kt\ncom/oplus/gallery/standard_lib/baselist/view/BaseListItemAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,366:1\n1855#2,2:367\n1855#2,2:369\n*S KotlinDebug\n*F\n+ 1 BaseListItemAnimator.kt\ncom/oplus/gallery/standard_lib/baselist/view/BaseListItemAnimator\n*L\n82#1:367,2\n346#1:369,2\n*E\n"})
/* loaded from: classes10.dex */
public final class BaseListItemAnimator extends SimpleItemAnimator {
    public static final TimeInterpolator h = new ValueAnimator().getInterpolator();
    public static final PathInterpolator i = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final PathInterpolator j = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator k = new PathInterpolator(0.31f, 0.0f, 0.11f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15515a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    /* compiled from: BaseListItemAnimator.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f15516a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public a(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(viewHolder, "holder");
            this.f15516a = viewHolder;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    public BaseListItemAnimator() {
        setAddDuration(400);
        setRemoveDuration(167);
        setMoveDuration(500);
        setSupportsChangeAnimations(false);
    }

    public static final void a(BaseListItemAnimator baseListItemAnimator) {
        if (!baseListItemAnimator.isRunning()) {
            kg8.c("BaseListItemAnimator", 3, or1.INSTANCE);
            baseListItemAnimator.dispatchAnimationsFinished();
            Iterator it = baseListItemAnimator.f15515a.iterator();
            while (it.hasNext()) {
                ((d9e) it.next()).a();
            }
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.animate().setInterpolator(h);
        endAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        viewHolder.itemView.setScaleX(0.7f);
        viewHolder.itemView.setScaleY(0.7f);
        this.b.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(viewHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(viewHolder2, "newHolder");
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i2, i3, i4, i5);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        int translationX = i2 + ((int) viewHolder.itemView.getTranslationX());
        int translationY = i3 + ((int) viewHolder.itemView.getTranslationY());
        viewHolder.itemView.animate().setInterpolator(h);
        endAnimation(viewHolder);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-((float) i6));
        }
        if (i7 != 0) {
            view.setTranslationY(-((float) i7));
        }
        this.d.add(new a(viewHolder, translationX, translationY, i4, i5));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.animate().setInterpolator(h);
        endAnimation(viewHolder);
        this.c.add(viewHolder);
        return true;
    }

    public final void b(d9e d9e) {
        Intrinsics.checkNotNullParameter(d9e, "listener");
        this.f15515a.add(d9e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, MapController.ITEM_LAYER_TAG);
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        view.animate().cancel();
        ArrayList arrayList = this.d;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                if (((a) arrayList.get(size)).f15516a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(viewHolder);
                    arrayList.remove(size);
                }
                if (i2 < 0) {
                    break;
                }
                size = i2;
            }
        }
        if (this.c.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.b.remove(viewHolder)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            dispatchAddFinished(viewHolder);
        }
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            a aVar = (a) arrayList.get(size);
            View view = aVar.f15516a.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(aVar.f15516a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.c;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            dispatchRemoveFinished((RecyclerView.ViewHolder) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.b;
        for (int size3 = arrayList3.size() - 1; -1 < size3; size3--) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) arrayList3.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            viewHolder.itemView.setScaleX(1.0f);
            viewHolder.itemView.setScaleY(1.0f);
            dispatchAddFinished(viewHolder);
            arrayList3.remove(size3);
        }
        if (isRunning()) {
            ArrayList arrayList4 = this.g;
            int size4 = arrayList4.size() - 1;
            if (size4 >= 0) {
                while (true) {
                    int i2 = size4 - 1;
                    ((RecyclerView.ViewHolder) arrayList4.get(size4)).itemView.animate().cancel();
                    if (i2 < 0) {
                        break;
                    }
                    size4 = i2;
                }
            }
            ArrayList arrayList5 = this.f;
            int size5 = arrayList5.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i3 = size5 - 1;
                    ((RecyclerView.ViewHolder) arrayList5.get(size5)).itemView.animate().cancel();
                    if (i3 < 0) {
                        break;
                    }
                    size5 = i3;
                }
            }
            ArrayList arrayList6 = this.e;
            int size6 = arrayList6.size() - 1;
            if (size6 >= 0) {
                while (true) {
                    int i4 = size6 - 1;
                    ((RecyclerView.ViewHolder) arrayList6.get(size6)).itemView.animate().cancel();
                    if (i4 < 0) {
                        break;
                    }
                    size6 = i4;
                }
            }
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.b.isEmpty()) || (!this.d.isEmpty()) || (!this.c.isEmpty()) || (!this.f.isEmpty()) || (!this.g.isEmpty()) || (!this.e.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        Iterator it = this.f15515a.iterator();
        while (it.hasNext()) {
            ((d9e) it.next()).onAnimationStart();
        }
        ArrayList arrayList = this.c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it2.next();
            viewHolder.setIsRecyclable(true);
            View view = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ViewPropertyAnimator animate = view.animate();
            this.g.add(viewHolder);
            animate.setDuration(getRemoveDuration()).alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setInterpolator(i).setListener(new nr1(view, animate, viewHolder, this)).start();
        }
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            a aVar = (a) it3.next();
            RecyclerView.ViewHolder viewHolder2 = aVar.f15516a;
            View view2 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            int i2 = aVar.d - aVar.b;
            int i3 = aVar.e - aVar.c;
            if (i2 != 0) {
                view2.animate().translationX(0.0f);
            }
            if (i3 != 0) {
                view2.animate().translationY(0.0f);
            }
            ViewPropertyAnimator animate2 = view2.animate();
            this.f.add(viewHolder2);
            animate2.setDuration(getMoveDuration()).setInterpolator(k).setListener(new mr1(this, viewHolder2, i2, view2, i3, animate2)).start();
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.b;
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            RecyclerView.ViewHolder viewHolder3 = (RecyclerView.ViewHolder) it4.next();
            View view3 = viewHolder3.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            ViewPropertyAnimator animate3 = view3.animate();
            this.e.add(viewHolder3);
            animate3.setDuration(getAddDuration()).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(j).setListener(new lr1(view3, animate3, viewHolder3, this)).start();
        }
        arrayList3.clear();
    }
}
