package com.oplus.gallery.foundation.ui.animation;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.jq1;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kxe;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lu0;
import com.oplus.aiunit.vision.mu0;
import com.oplus.aiunit.vision.zzb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseItemAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/ui/animation/BaseItemAnimator;", "Landroidx/recyclerview/widget/SimpleItemAnimator;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class BaseItemAnimator extends SimpleItemAnimator {
    public TimeInterpolator h;
    public TimeInterpolator i;
    public TimeInterpolator j;
    public TimeInterpolator k;
    public TimeInterpolator l;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f13996a = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> b = new ArrayList<>();
    public final ArrayList<b> c = new ArrayList<>();
    public final ArrayList<a> d = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> e = new ArrayList<>();
    public final ArrayList<ArrayList<b>> f = new ArrayList<>();
    public final ArrayList<ArrayList<a>> g = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> m = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> n = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> o = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> p = new ArrayList<>();
    public final boolean q = true;
    public final boolean r = true;

    /* compiled from: BaseItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.ViewHolder f13997a;
        public RecyclerView.ViewHolder b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this.f13997a = viewHolder;
            this.b = viewHolder2;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13997a, aVar.f13997a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            RecyclerView.ViewHolder viewHolder = this.f13997a;
            int i2 = 0;
            if (viewHolder == null) {
                i = 0;
            } else {
                i = viewHolder.hashCode();
            }
            int i3 = i * 31;
            RecyclerView.ViewHolder viewHolder2 = this.b;
            if (viewHolder2 != null) {
                i2 = viewHolder2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "ChangeInfo(oldHolder=" + this.f13997a + ", newHolder=" + this.b + ')';
        }
    }

    /* compiled from: BaseItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f13998a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public b(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            this.f13998a = viewHolder;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13998a, bVar.f13998a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            RecyclerView.ViewHolder viewHolder = this.f13998a;
            if (viewHolder == null) {
                i = 0;
            } else {
                i = viewHolder.hashCode();
            }
            return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, i * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MoveInfo(holder=");
            sb.append(this.f13998a);
            sb.append(", fromX=");
            sb.append(this.b);
            sb.append(", fromY=");
            sb.append(this.c);
            sb.append(", toX=");
            sb.append(this.d);
            sb.append(", toY=");
            return kj1.a(sb, this.e, ')');
        }
    }

    public final boolean a(a aVar, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (aVar.b == viewHolder) {
            aVar.b = null;
        } else if (aVar.f13997a != viewHolder) {
            return false;
        } else {
            aVar.f13997a = null;
            z = true;
        }
        View view = viewHolder.itemView;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        b(viewHolder, 1);
        if (viewHolder != null) {
            viewHolder.itemView.setAlpha(0.0f);
            this.b.add(viewHolder);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        if (viewHolder != null) {
            float translationX = viewHolder.itemView.getTranslationX();
            float translationY = viewHolder.itemView.getTranslationY();
            float alpha = viewHolder.itemView.getAlpha();
            b(viewHolder, 4);
            int i5 = (int) (((float) (i3 - i)) - translationX);
            int i6 = (int) (((float) (i4 - i2)) - translationY);
            View view = viewHolder.itemView;
            view.setTranslationX(translationX);
            view.setTranslationY(translationY);
            view.setAlpha(alpha);
            if (viewHolder2 != null) {
                b(viewHolder2, 4);
                View view2 = viewHolder2.itemView;
                view2.setTranslationX(-((float) i5));
                view2.setTranslationY(-((float) i6));
                view2.setAlpha(0.0f);
            }
        }
        this.d.add(new a(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view;
        if (viewHolder != null) {
            view = viewHolder.itemView;
        } else {
            view = null;
        }
        if (view != null) {
            i += (int) view.getTranslationX();
            i2 += (int) view.getTranslationY();
        }
        b(viewHolder, 3);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        if (!(i5 == 0 || view == null)) {
            view.setTranslationX(-((float) i5));
        }
        if (!(i6 == 0 || view == null)) {
            view.setTranslationY(-((float) i6));
        }
        this.c.add(new b(viewHolder, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        b(viewHolder, 2);
        if (viewHolder == null) {
            return true;
        }
        this.f13996a.add(viewHolder);
        return true;
    }

    public final void b(RecyclerView.ViewHolder viewHolder, int i) {
        ViewPropertyAnimator viewPropertyAnimator;
        TimeInterpolator timeInterpolator;
        View view;
        if (this.h == null) {
            this.h = new ValueAnimator().getInterpolator();
        }
        if (viewHolder == null || (view = viewHolder.itemView) == null) {
            viewPropertyAnimator = null;
        } else {
            viewPropertyAnimator = view.animate();
        }
        if (viewPropertyAnimator != null) {
            if (i == 1) {
                timeInterpolator = this.i;
                if (timeInterpolator == null) {
                    timeInterpolator = this.h;
                }
            } else if (i == 2) {
                timeInterpolator = this.j;
                if (timeInterpolator == null) {
                    timeInterpolator = this.h;
                }
            } else if (i == 3) {
                timeInterpolator = this.k;
                if (timeInterpolator == null) {
                    timeInterpolator = this.h;
                }
            } else if (i != 4) {
                timeInterpolator = this.h;
            } else {
                TimeInterpolator timeInterpolator2 = this.l;
                timeInterpolator = this.h;
            }
            viewPropertyAnimator.setInterpolator(timeInterpolator);
        }
        if (viewHolder != null) {
            endAnimation(viewHolder);
        }
    }

    public final void c(PathInterpolator pathInterpolator, int i) {
        Intrinsics.checkNotNullParameter(pathInterpolator, "interpolator");
        if (i == 1) {
            this.i = pathInterpolator;
        } else if (i == 2) {
            this.j = pathInterpolator;
        } else if (i == 3) {
            this.k = pathInterpolator;
        } else if (i == 4) {
            this.l = pathInterpolator;
        }
    }

    public final void cancelAll(List<? extends RecyclerView.ViewHolder> list) {
        View view;
        ViewPropertyAnimator animate;
        Intrinsics.checkNotNullParameter(list, "viewHolders");
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) list.get(size);
                if (!(viewHolder == null || (view = viewHolder.itemView) == null || (animate = view.animate()) == null)) {
                    animate.cancel();
                }
                if (i >= 0) {
                    size = i;
                } else {
                    return;
                }
            }
        }
    }

    public final void dispatchFinishedWhenDone() {
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, MapController.ITEM_LAYER_TAG);
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        view.animate().cancel();
        ArrayList<b> arrayList = this.c;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (arrayList.get(size).f13998a == viewHolder) {
                    View view2 = viewHolder.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(viewHolder);
                    arrayList.remove(size);
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        endChangeAnimation(this.d, viewHolder);
        if (this.f13996a.remove(viewHolder)) {
            zzb.c(view);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.b.remove(viewHolder)) {
            zzb.c(view);
            dispatchAddFinished(viewHolder);
        }
        ArrayList<ArrayList<a>> arrayList2 = this.g;
        int size2 = arrayList2.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                ArrayList<a> arrayList3 = arrayList2.get(size2);
                Intrinsics.checkNotNullExpressionValue(arrayList3, "get(...)");
                ArrayList<a> arrayList4 = arrayList3;
                endChangeAnimation(arrayList4, viewHolder);
                if (arrayList4.isEmpty()) {
                    arrayList2.remove(size2);
                }
                if (i2 < 0) {
                    break;
                }
                size2 = i2;
            }
        }
        ArrayList<ArrayList<b>> arrayList5 = this.f;
        int size3 = arrayList5.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i3 = size3 - 1;
                ArrayList<b> arrayList6 = arrayList5.get(size3);
                int size4 = arrayList6.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i4 = size4 - 1;
                        b bVar = arrayList6.get(size4);
                        Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
                        if (bVar.f13998a == viewHolder) {
                            View view3 = viewHolder.itemView;
                            view3.setTranslationY(0.0f);
                            view3.setTranslationX(0.0f);
                            dispatchMoveFinished(viewHolder);
                            arrayList6.remove(size4);
                            if (arrayList6.isEmpty()) {
                                arrayList5.remove(size3);
                            }
                        } else if (i4 < 0) {
                            break;
                        } else {
                            size4 = i4;
                        }
                    }
                }
                if (i3 < 0) {
                    break;
                }
                size3 = i3;
            }
        }
        ArrayList<ArrayList<RecyclerView.ViewHolder>> arrayList7 = this.e;
        int size5 = arrayList7.size() - 1;
        if (size5 >= 0) {
            while (true) {
                int i5 = size5 - 1;
                ArrayList<RecyclerView.ViewHolder> arrayList8 = arrayList7.get(size5);
                Intrinsics.checkNotNullExpressionValue(arrayList8, "get(...)");
                ArrayList<RecyclerView.ViewHolder> arrayList9 = arrayList8;
                if (arrayList9.remove(viewHolder)) {
                    zzb.c(view);
                    dispatchAddFinished(viewHolder);
                    if (arrayList9.isEmpty()) {
                        arrayList7.remove(size5);
                    }
                }
                if (i5 < 0) {
                    break;
                }
                size5 = i5;
            }
        }
        this.o.remove(viewHolder);
        this.m.remove(viewHolder);
        this.p.remove(viewHolder);
        this.n.remove(viewHolder);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        View view;
        View view2;
        ArrayList<b> arrayList = this.c;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            b bVar = arrayList.get(size);
            Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
            b bVar2 = bVar;
            RecyclerView.ViewHolder viewHolder = bVar2.f13998a;
            if (!(viewHolder == null || (view2 = viewHolder.itemView) == null)) {
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
            }
            dispatchMoveFinished(bVar2.f13998a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList2 = this.f13996a;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            RecyclerView.ViewHolder viewHolder2 = arrayList2.get(size2);
            Intrinsics.checkNotNullExpressionValue(viewHolder2, "get(...)");
            dispatchRemoveFinished(viewHolder2);
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList3 = this.b;
        for (int size3 = arrayList3.size() - 1; -1 < size3; size3--) {
            RecyclerView.ViewHolder viewHolder3 = arrayList3.get(size3);
            Intrinsics.checkNotNullExpressionValue(viewHolder3, "get(...)");
            RecyclerView.ViewHolder viewHolder4 = viewHolder3;
            View view3 = viewHolder4.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            zzb.c(view3);
            dispatchAddFinished(viewHolder4);
            arrayList3.remove(size3);
        }
        ArrayList<a> arrayList4 = this.d;
        for (int size4 = arrayList4.size() - 1; -1 < size4; size4--) {
            a aVar = arrayList4.get(size4);
            Intrinsics.checkNotNullExpressionValue(aVar, "get(...)");
            a aVar2 = aVar;
            RecyclerView.ViewHolder viewHolder5 = aVar2.f13997a;
            if (viewHolder5 != null) {
                a(aVar2, viewHolder5);
            }
            RecyclerView.ViewHolder viewHolder6 = aVar2.b;
            if (viewHolder6 != null) {
                a(aVar2, viewHolder6);
            }
        }
        arrayList4.clear();
        if (isRunning()) {
            ArrayList<ArrayList<b>> arrayList5 = this.f;
            for (int size5 = arrayList5.size() - 1; -1 < size5; size5--) {
                ArrayList<b> arrayList6 = arrayList5.get(size5);
                Intrinsics.checkNotNullExpressionValue(arrayList6, "get(...)");
                ArrayList<b> arrayList7 = arrayList6;
                for (int size6 = arrayList7.size() - 1; -1 < size6; size6--) {
                    b bVar3 = arrayList7.get(size6);
                    Intrinsics.checkNotNullExpressionValue(bVar3, "get(...)");
                    b bVar4 = bVar3;
                    RecyclerView.ViewHolder viewHolder7 = bVar4.f13998a;
                    if (!(viewHolder7 == null || (view = viewHolder7.itemView) == null)) {
                        view.setTranslationY(0.0f);
                        view.setTranslationX(0.0f);
                    }
                    dispatchMoveFinished(bVar4.f13998a);
                    arrayList7.remove(size6);
                    if (arrayList7.isEmpty()) {
                        arrayList5.remove(arrayList7);
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.ViewHolder>> arrayList8 = this.e;
            for (int size7 = arrayList8.size() - 1; -1 < size7; size7--) {
                ArrayList<RecyclerView.ViewHolder> arrayList9 = arrayList8.get(size7);
                Intrinsics.checkNotNullExpressionValue(arrayList9, "get(...)");
                ArrayList<RecyclerView.ViewHolder> arrayList10 = arrayList9;
                for (int size8 = arrayList10.size() - 1; -1 < size8; size8--) {
                    RecyclerView.ViewHolder viewHolder8 = arrayList10.get(size8);
                    Intrinsics.checkNotNullExpressionValue(viewHolder8, "get(...)");
                    RecyclerView.ViewHolder viewHolder9 = viewHolder8;
                    View view4 = viewHolder9.itemView;
                    Intrinsics.checkNotNullExpressionValue(view4, "itemView");
                    view4.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder9);
                    arrayList10.remove(size8);
                    if (arrayList10.isEmpty()) {
                        arrayList8.remove(arrayList10);
                    }
                }
            }
            ArrayList<ArrayList<a>> arrayList11 = this.g;
            for (int size9 = arrayList11.size() - 1; -1 < size9; size9--) {
                ArrayList<a> arrayList12 = arrayList11.get(size9);
                Intrinsics.checkNotNullExpressionValue(arrayList12, "get(...)");
                ArrayList<a> arrayList13 = arrayList12;
                for (int size10 = arrayList13.size() - 1; -1 < size10; size10--) {
                    a aVar3 = arrayList13.get(size10);
                    Intrinsics.checkNotNullExpressionValue(aVar3, "get(...)");
                    a aVar4 = aVar3;
                    RecyclerView.ViewHolder viewHolder10 = aVar4.f13997a;
                    if (viewHolder10 != null) {
                        a(aVar4, viewHolder10);
                    }
                    RecyclerView.ViewHolder viewHolder11 = aVar4.b;
                    if (viewHolder11 != null) {
                        a(aVar4, viewHolder11);
                    }
                    if (arrayList13.isEmpty()) {
                        arrayList11.remove(arrayList13);
                    }
                }
            }
            cancelAll(this.o);
            cancelAll(this.n);
            cancelAll(this.m);
            cancelAll(this.p);
            dispatchAnimationsFinished();
        }
    }

    public final void endChangeAnimation(List<a> list, RecyclerView.ViewHolder viewHolder) {
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                a aVar = list.get(size);
                if (a(aVar, viewHolder) && aVar.f13997a == null && aVar.b == null) {
                    list.remove(aVar);
                }
                if (i >= 0) {
                    size = i;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.b.isEmpty()) || (!this.d.isEmpty()) || (!this.c.isEmpty()) || (!this.f13996a.isEmpty()) || (!this.n.isEmpty()) || (!this.o.isEmpty()) || (!this.m.isEmpty()) || (!this.p.isEmpty()) || (!this.f.isEmpty()) || (!this.e.isEmpty()) || (!this.g.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        long j;
        long j2;
        long j3;
        long j4;
        View view;
        View view2;
        long j5;
        ArrayList<RecyclerView.ViewHolder> arrayList = this.f13996a;
        boolean z = !arrayList.isEmpty();
        ArrayList<b> arrayList2 = this.c;
        boolean z2 = !arrayList2.isEmpty();
        ArrayList<a> arrayList3 = this.d;
        boolean z3 = !arrayList3.isEmpty();
        ArrayList<RecyclerView.ViewHolder> arrayList4 = this.b;
        boolean z4 = !arrayList4.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.ViewHolder> it = arrayList.iterator();
            while (it.hasNext()) {
                RecyclerView.ViewHolder next = it.next();
                Intrinsics.checkNotNull(next);
                Intrinsics.checkNotNullParameter(next, "holder");
                View view3 = next.itemView;
                Intrinsics.checkNotNullExpressionValue(view3, "itemView");
                ViewPropertyAnimator animate = view3.animate();
                this.o.add(next);
                animate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new jq1(this, next, view3)).start();
            }
            arrayList.clear();
            if (z2) {
                ArrayList<b> arrayList5 = new ArrayList<>();
                arrayList5.addAll(arrayList2);
                this.f.add(arrayList5);
                arrayList2.clear();
                mu0 mu0 = new mu0(1, arrayList5, this);
                if (z) {
                    RecyclerView.ViewHolder viewHolder = arrayList5.get(0).f13998a;
                    if (viewHolder != null) {
                        view2 = viewHolder.itemView;
                    } else {
                        view2 = null;
                    }
                    if (view2 != null) {
                        if (this.r) {
                            j5 = getRemoveDuration();
                        } else {
                            j5 = 0;
                        }
                        Intrinsics.checkNotNullParameter(view2, "itemView");
                        Intrinsics.checkNotNullParameter(mu0, "runnable");
                        ViewCompat.postOnAnimationDelayed(view2, mu0, j5);
                    }
                } else {
                    mu0.run();
                }
            }
            if (z3) {
                ArrayList<a> arrayList6 = new ArrayList<>();
                arrayList6.addAll(arrayList3);
                this.g.add(arrayList6);
                arrayList3.clear();
                lu0 lu0 = new lu0(1, arrayList6, this);
                if (z) {
                    RecyclerView.ViewHolder viewHolder2 = arrayList6.get(0).f13997a;
                    if (!(viewHolder2 == null || (view = viewHolder2.itemView) == null)) {
                        long removeDuration = getRemoveDuration();
                        Intrinsics.checkNotNullParameter(view, "itemView");
                        Intrinsics.checkNotNullParameter(lu0, "runnable");
                        ViewCompat.postOnAnimationDelayed(view, lu0, removeDuration);
                    }
                } else {
                    lu0.run();
                }
            }
            if (z4) {
                ArrayList<RecyclerView.ViewHolder> arrayList7 = new ArrayList<>();
                arrayList7.addAll(arrayList4);
                this.e.add(arrayList7);
                arrayList4.clear();
                kxe kxe = new kxe(1, arrayList7, this);
                if (z || z2 || z3) {
                    if (z) {
                        j = getRemoveDuration();
                    } else {
                        j = 0;
                    }
                    if (z2) {
                        j2 = getMoveDuration();
                    } else {
                        j2 = 0;
                    }
                    if (z3) {
                        j3 = getChangeDuration();
                    } else {
                        j3 = 0;
                    }
                    if (this.q) {
                        j4 = Math.max(j2, j3) + j;
                    } else {
                        j4 = 0;
                    }
                    View view4 = arrayList7.get(0).itemView;
                    Intrinsics.checkNotNullExpressionValue(view4, "itemView");
                    Intrinsics.checkNotNullParameter(view4, "itemView");
                    Intrinsics.checkNotNullParameter(kxe, "runnable");
                    ViewCompat.postOnAnimationDelayed(view4, kxe, j4);
                    return;
                }
                kxe.run();
            }
        }
    }
}
