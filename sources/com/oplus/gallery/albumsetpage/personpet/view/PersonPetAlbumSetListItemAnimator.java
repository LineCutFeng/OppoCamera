package com.oplus.gallery.albumsetpage.personpet.view;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nze;
import com.oplus.aiunit.vision.oze;
import com.oplus.aiunit.vision.pze;
import com.oplus.aiunit.vision.qze;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetAlbumSetListItemAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetListItemAnimator;", "Landroidx/recyclerview/widget/SimpleItemAnimator;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PersonPetAlbumSetListItemAnimator extends SimpleItemAnimator {
    public static final TimeInterpolator h = new ValueAnimator().getInterpolator();
    public static final PathInterpolator i = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final PathInterpolator j = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator k = new PathInterpolator(0.31f, 0.0f, 0.11f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public Function0<Unit> f13373a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    /* compiled from: PersonPetAlbumSetListItemAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f13374a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public a(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(viewHolder, "holder");
            this.f13374a = viewHolder;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13374a, aVar.f13374a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, this.f13374a.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MoveInfo(holder=");
            sb.append(this.f13374a);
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

    public PersonPetAlbumSetListItemAnimator() {
        setAddDuration(400);
        setRemoveDuration(167);
        setMoveDuration(500);
        setSupportsChangeAnimations(false);
    }

    public static final void a(PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator) {
        if (!personPetAlbumSetListItemAnimator.isRunning()) {
            kg8.c("PersonPetAlbumSetListItemAnimator", 3, qze.INSTANCE);
            personPetAlbumSetListItemAnimator.dispatchAnimationsFinished();
            Function0<Unit> function0 = personPetAlbumSetListItemAnimator.f13373a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.animate().setInterpolator(h);
        endAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        viewHolder.itemView.setScaleX(0.8f);
        viewHolder.itemView.setScaleY(0.8f);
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
                if (((a) arrayList.get(size)).f13374a == viewHolder) {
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
            View view = aVar.f13374a.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(aVar.f13374a);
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
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
            viewHolder.setIsRecyclable(true);
            View view = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ViewPropertyAnimator animate = view.animate();
            this.g.add(viewHolder);
            animate.setDuration(getRemoveDuration()).alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setInterpolator(i).setListener(new pze(view, animate, viewHolder, this)).start();
        }
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            a aVar = (a) it2.next();
            RecyclerView.ViewHolder viewHolder2 = aVar.f13374a;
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
            animate2.setDuration(getMoveDuration()).setInterpolator(k).setListener(new oze(this, viewHolder2, i2, view2, i3, animate2)).start();
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.b;
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            RecyclerView.ViewHolder viewHolder3 = (RecyclerView.ViewHolder) it3.next();
            View view3 = viewHolder3.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            ViewPropertyAnimator animate3 = view3.animate();
            this.e.add(viewHolder3);
            animate3.setDuration(getAddDuration()).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(j).setListener(new nze(view3, animate3, viewHolder3, this)).start();
        }
        arrayList3.clear();
    }
}
