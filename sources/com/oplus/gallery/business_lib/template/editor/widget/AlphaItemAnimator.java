package com.oplus.gallery.business_lib.template.editor.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.oplus.aiunit.vision.iq0;
import com.oplus.aiunit.vision.jq0;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kq0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class AlphaItemAnimator extends SimpleItemAnimator {
    public static final PathInterpolator l = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f13609a = new ArrayList<>();
    public final ArrayList<f> b = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> c = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> d = new ArrayList<>();
    public final ArrayList<g> e = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> f = new ArrayList<>();
    public final ArrayList<ArrayList<g>> g = new ArrayList<>();
    public final ArrayList<ArrayList<f>> h = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> i = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> j = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> k = new ArrayList<>();

    /* loaded from: classes8.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ArrayList f13610a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(ArrayList arrayList) {
            this.f13610a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f13610a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                AlphaItemAnimator alphaItemAnimator = AlphaItemAnimator.this;
                if (hasNext) {
                    g gVar = (g) it.next();
                    RecyclerView.ViewHolder viewHolder = gVar.f13616a;
                    alphaItemAnimator.getClass();
                    View view = viewHolder.itemView;
                    int i = gVar.d - gVar.b;
                    int i2 = gVar.e - gVar.c;
                    if (i != 0) {
                        view.animate().translationX(0.0f);
                    }
                    if (i2 != 0) {
                        view.animate().translationY(0.0f);
                    }
                    ViewPropertyAnimator animate = view.animate();
                    alphaItemAnimator.j.add(viewHolder);
                    animate.setDuration(alphaItemAnimator.getMoveDuration()).setListener(new kq0(alphaItemAnimator, viewHolder, i, view, i2, animate)).start();
                } else {
                    arrayList.clear();
                    alphaItemAnimator.g.remove(arrayList);
                    return;
                }
            }
        }
    }

    /* loaded from: classes8.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ArrayList f13611a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(ArrayList arrayList) {
            this.f13611a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f13611a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                AlphaItemAnimator alphaItemAnimator = AlphaItemAnimator.this;
                if (hasNext) {
                    alphaItemAnimator.a((f) it.next());
                } else {
                    arrayList.clear();
                    alphaItemAnimator.h.remove(arrayList);
                    return;
                }
            }
        }
    }

    /* loaded from: classes8.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ArrayList f13612a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c(ArrayList arrayList) {
            this.f13612a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f13612a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                AlphaItemAnimator alphaItemAnimator = AlphaItemAnimator.this;
                if (hasNext) {
                    RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
                    alphaItemAnimator.getClass();
                    View view = viewHolder.itemView;
                    ViewPropertyAnimator animate = view.animate();
                    alphaItemAnimator.i.add(viewHolder);
                    animate.alpha(1.0f).setDuration(alphaItemAnimator.getAddDuration()).setListener(new jq0(view, animate, viewHolder, alphaItemAnimator)).start();
                } else {
                    arrayList.clear();
                    alphaItemAnimator.f.remove(arrayList);
                    return;
                }
            }
        }
    }

    /* loaded from: classes8.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f13613a;
        public final /* synthetic */ ViewPropertyAnimator b;
        public final /* synthetic */ View c;

        public d(f fVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f13613a = fVar;
            this.b = viewPropertyAnimator;
            this.c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            View view = this.c;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            f fVar = this.f13613a;
            RecyclerView.ViewHolder viewHolder = fVar.f13615a;
            AlphaItemAnimator alphaItemAnimator = AlphaItemAnimator.this;
            alphaItemAnimator.dispatchChangeFinished(viewHolder, true);
            alphaItemAnimator.f13609a.remove(fVar.f13615a);
            alphaItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            AlphaItemAnimator.this.dispatchChangeStarting(this.f13613a.f13615a, true);
        }
    }

    /* loaded from: classes8.dex */
    public class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f13614a;
        public final /* synthetic */ ViewPropertyAnimator b;
        public final /* synthetic */ View c;

        public e(f fVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f13614a = fVar;
            this.b = viewPropertyAnimator;
            this.c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            View view = this.c;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            f fVar = this.f13614a;
            RecyclerView.ViewHolder viewHolder = fVar.b;
            AlphaItemAnimator alphaItemAnimator = AlphaItemAnimator.this;
            alphaItemAnimator.dispatchChangeFinished(viewHolder, false);
            alphaItemAnimator.f13609a.remove(fVar.b);
            alphaItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            AlphaItemAnimator.this.dispatchChangeStarting(this.f13614a.b, false);
        }
    }

    /* loaded from: classes8.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.ViewHolder f13615a;
        public RecyclerView.ViewHolder b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public f(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this.f13615a = viewHolder;
            this.b = viewHolder2;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
            sb.append(this.f13615a);
            sb.append(", newHolder=");
            sb.append(this.b);
            sb.append(", fromX=");
            sb.append(this.c);
            sb.append(", fromY=");
            sb.append(this.d);
            sb.append(", toX=");
            sb.append(this.e);
            sb.append(", toY=");
            return kj1.a(sb, this.f, '}');
        }
    }

    /* loaded from: classes8.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f13616a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public g(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            this.f13616a = viewHolder;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    public void a(f fVar) {
        View view;
        RecyclerView.ViewHolder viewHolder = fVar.f13615a;
        View view2 = null;
        if (viewHolder == null) {
            view = null;
        } else {
            view = viewHolder.itemView;
        }
        RecyclerView.ViewHolder viewHolder2 = fVar.b;
        if (viewHolder2 != null) {
            view2 = viewHolder2.itemView;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList = this.f13609a;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(getChangeDuration());
            arrayList.add(fVar.f13615a);
            duration.translationX((float) (fVar.e - fVar.c));
            duration.translationY((float) (fVar.f - fVar.d));
            duration.alpha(0.0f).setListener(new d(fVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(fVar.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(getChangeDuration()).alpha(1.0f).setListener(new e(fVar, animate, view2)).start();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.animate().setInterpolator(l);
        endAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.d.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        c(viewHolder, true);
        int i5 = (int) (((float) (i3 - i)) - translationX);
        int i6 = (int) (((float) (i4 - i2)) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            c(viewHolder2, false);
            viewHolder2.itemView.setTranslationX((float) (-i5));
            viewHolder2.itemView.setTranslationY((float) (-i6));
            viewHolder2.itemView.setAlpha(0.0f);
        }
        this.b.add(new f(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        viewHolder.itemView.animate().setInterpolator(l);
        endAnimation(viewHolder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX((float) (-i5));
        }
        if (i6 != 0) {
            view.setTranslationY((float) (-i6));
        }
        this.e.add(new g(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.animate().setInterpolator(l);
        endAnimation(viewHolder);
        this.c.add(viewHolder);
        return true;
    }

    public final boolean b(f fVar, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (fVar.b == viewHolder) {
            fVar.b = null;
        } else if (fVar.f13615a != viewHolder) {
            return false;
        } else {
            fVar.f13615a = null;
            z = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    public final void c(RecyclerView.ViewHolder viewHolder, boolean z) {
        long j;
        viewHolder.itemView.animate().setInterpolator(l);
        ViewPropertyAnimator animate = viewHolder.itemView.animate();
        if (z) {
            j = 150;
        } else {
            j = 280;
        }
        animate.setDuration(j);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull List<Object> list) {
        if (!list.isEmpty() || super.canReuseUpdatedViewHolder(viewHolder, list)) {
            return true;
        }
        return false;
    }

    public final void cancelAll(List<RecyclerView.ViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    public final void dispatchFinishedWhenDone() {
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        ArrayList<g> arrayList = this.e;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (arrayList.get(size).f13616a == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(viewHolder);
                arrayList.remove(size);
            }
        }
        endChangeAnimation(this.b, viewHolder);
        if (this.c.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.d.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
        }
        ArrayList<ArrayList<f>> arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<f> arrayList3 = arrayList2.get(size2);
            endChangeAnimation(arrayList3, viewHolder);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<g>> arrayList4 = this.g;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<g> arrayList5 = arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList5.get(size4).f13616a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(viewHolder);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.ViewHolder>> arrayList6 = this.f;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.ViewHolder> arrayList7 = arrayList6.get(size5);
            if (arrayList7.remove(viewHolder)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(viewHolder);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.k.remove(viewHolder);
        this.i.remove(viewHolder);
        this.f13609a.remove(viewHolder);
        this.j.remove(viewHolder);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimations() {
        ArrayList<g> arrayList = this.e;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            g gVar = arrayList.get(size);
            View view = gVar.f13616a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(gVar.f13616a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList2 = this.c;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            dispatchRemoveFinished(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList3 = this.d;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = arrayList3.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
            arrayList3.remove(size3);
        }
        ArrayList<f> arrayList4 = this.b;
        int size4 = arrayList4.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            f fVar = arrayList4.get(size4);
            RecyclerView.ViewHolder viewHolder2 = fVar.f13615a;
            if (viewHolder2 != null) {
                b(fVar, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = fVar.b;
            if (viewHolder3 != null) {
                b(fVar, viewHolder3);
            }
        }
        arrayList4.clear();
        if (isRunning()) {
            ArrayList<ArrayList<g>> arrayList5 = this.g;
            int size5 = arrayList5.size();
            while (true) {
                size5--;
                if (size5 < 0) {
                    break;
                }
                ArrayList<g> arrayList6 = arrayList5.get(size5);
                int size6 = arrayList6.size();
                while (true) {
                    size6--;
                    if (size6 >= 0) {
                        g gVar2 = arrayList6.get(size6);
                        View view2 = gVar2.f13616a.itemView;
                        view2.setTranslationY(0.0f);
                        view2.setTranslationX(0.0f);
                        dispatchMoveFinished(gVar2.f13616a);
                        arrayList6.remove(size6);
                        if (arrayList6.isEmpty()) {
                            arrayList5.remove(arrayList6);
                        }
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.ViewHolder>> arrayList7 = this.f;
            int size7 = arrayList7.size();
            while (true) {
                size7--;
                if (size7 < 0) {
                    break;
                }
                ArrayList<RecyclerView.ViewHolder> arrayList8 = arrayList7.get(size7);
                int size8 = arrayList8.size();
                while (true) {
                    size8--;
                    if (size8 >= 0) {
                        RecyclerView.ViewHolder viewHolder4 = arrayList8.get(size8);
                        viewHolder4.itemView.setAlpha(1.0f);
                        dispatchAddFinished(viewHolder4);
                        arrayList8.remove(size8);
                        if (arrayList8.isEmpty()) {
                            arrayList7.remove(arrayList8);
                        }
                    }
                }
            }
            ArrayList<ArrayList<f>> arrayList9 = this.h;
            int size9 = arrayList9.size();
            while (true) {
                size9--;
                if (size9 >= 0) {
                    ArrayList<f> arrayList10 = arrayList9.get(size9);
                    int size10 = arrayList10.size();
                    while (true) {
                        size10--;
                        if (size10 >= 0) {
                            f fVar2 = arrayList10.get(size10);
                            RecyclerView.ViewHolder viewHolder5 = fVar2.f13615a;
                            if (viewHolder5 != null) {
                                b(fVar2, viewHolder5);
                            }
                            RecyclerView.ViewHolder viewHolder6 = fVar2.b;
                            if (viewHolder6 != null) {
                                b(fVar2, viewHolder6);
                            }
                            if (arrayList10.isEmpty()) {
                                arrayList9.remove(arrayList10);
                            }
                        }
                    }
                } else {
                    cancelAll(this.k);
                    cancelAll(this.j);
                    cancelAll(this.i);
                    cancelAll(this.f13609a);
                    dispatchAnimationsFinished();
                    return;
                }
            }
        }
    }

    public final void endChangeAnimation(List<f> list, RecyclerView.ViewHolder viewHolder) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                f fVar = list.get(size);
                if (b(fVar, viewHolder) && fVar.f13615a == null && fVar.b == null) {
                    list.remove(fVar);
                }
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if (!this.d.isEmpty() || !this.b.isEmpty() || !this.e.isEmpty() || !this.c.isEmpty() || !this.j.isEmpty() || !this.k.isEmpty() || !this.i.isEmpty() || !this.f13609a.isEmpty() || !this.g.isEmpty() || !this.f.isEmpty() || !this.h.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        long j;
        long j2;
        ArrayList<RecyclerView.ViewHolder> arrayList = this.c;
        boolean z = !arrayList.isEmpty();
        ArrayList<g> arrayList2 = this.e;
        boolean z2 = !arrayList2.isEmpty();
        ArrayList<f> arrayList3 = this.b;
        boolean z3 = !arrayList3.isEmpty();
        ArrayList<RecyclerView.ViewHolder> arrayList4 = this.d;
        boolean z4 = !arrayList4.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.ViewHolder> it = arrayList.iterator();
            while (it.hasNext()) {
                RecyclerView.ViewHolder next = it.next();
                View view = next.itemView;
                ViewPropertyAnimator animate = view.animate();
                this.k.add(next);
                animate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new iq0(view, animate, next, this)).start();
            }
            arrayList.clear();
            if (z2) {
                ArrayList<g> arrayList5 = new ArrayList<>();
                arrayList5.addAll(arrayList2);
                this.g.add(arrayList5);
                arrayList2.clear();
                a aVar = new a(arrayList5);
                if (z) {
                    ViewCompat.postOnAnimationDelayed(arrayList5.get(0).f13616a.itemView, aVar, getRemoveDuration());
                } else {
                    aVar.run();
                }
            }
            if (z3) {
                ArrayList<f> arrayList6 = new ArrayList<>();
                arrayList6.addAll(arrayList3);
                this.h.add(arrayList6);
                arrayList3.clear();
                b bVar = new b(arrayList6);
                if (z) {
                    ViewCompat.postOnAnimationDelayed(arrayList6.get(0).f13615a.itemView, bVar, getRemoveDuration());
                } else {
                    bVar.run();
                }
            }
            if (z4) {
                ArrayList<RecyclerView.ViewHolder> arrayList7 = new ArrayList<>();
                arrayList7.addAll(arrayList4);
                this.f.add(arrayList7);
                arrayList4.clear();
                c cVar = new c(arrayList7);
                if (z || z2 || z3) {
                    long j3 = 0;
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
                    }
                    ViewCompat.postOnAnimationDelayed(arrayList7.get(0).itemView, cVar, Math.max(j2, j3) + j);
                    return;
                }
                cVar.run();
            }
        }
    }
}
