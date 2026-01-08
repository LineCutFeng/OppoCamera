package com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim;

import android.animation.Animator;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.yge;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NormalFuncItemAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/anim/NormalFuncItemAnimator;", "Landroidx/recyclerview/widget/SimpleItemAnimator;", com.baidu.mapauto.auth.net.a.b, "b", "c", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nNormalFuncItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalFuncItemAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/anim/NormalFuncItemAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,399:1\n1855#2,2:400\n1855#2,2:402\n1855#2,2:406\n1855#2,2:408\n1855#2,2:410\n1855#2,2:412\n1855#2,2:414\n215#3,2:404\n*S KotlinDebug\n*F\n+ 1 NormalFuncItemAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/anim/NormalFuncItemAnimator\n*L\n243#1:400,2\n249#1:402,2\n266#1:406,2\n311#1:408,2\n312#1:410,2\n313#1:412,2\n314#1:414,2\n258#1:404,2\n*E\n"})
/* loaded from: classes9.dex */
public final class NormalFuncItemAnimator extends SimpleItemAnimator {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView f14398a;
    public final LinkedHashSet b = new LinkedHashSet();
    public final LinkedHashSet c = new LinkedHashSet();
    public final LinkedHashMap d = new LinkedHashMap();
    public final ArrayList e = new ArrayList();
    public final LinkedHashSet f = new LinkedHashSet();
    public final LinkedHashSet g = new LinkedHashSet();
    public final LinkedHashSet h = new LinkedHashSet();
    public final LinkedHashSet i = new LinkedHashSet();

    /* compiled from: NormalFuncItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static abstract class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f14399a;
        public final String b = "NormalFuncItemAnimator";
        public final String c;

        public a(RecyclerView.ViewHolder viewHolder, String str) {
            Intrinsics.checkNotNullParameter(viewHolder, "holder");
            Intrinsics.checkNotNullParameter("NormalFuncItemAnimator", TriggerEvent.NOTIFICATION_TAG);
            Intrinsics.checkNotNullParameter(str, "type");
            this.f14399a = viewHolder;
            this.c = str;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            if (bi8.D()) {
                kg8.e(this.b, this.c + " animation end for " + this.f14399a, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            if (bi8.D()) {
                kg8.e(this.b, this.c + " animation start for " + this.f14399a, null);
            }
        }
    }

    /* compiled from: NormalFuncItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.ViewHolder f14400a;
        public RecyclerView.ViewHolder b;
        public final int c;
        public final int d;

        public b(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2) {
            this.f14400a = viewHolder;
            this.b = viewHolder2;
            this.c = i;
            this.d = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f14400a, bVar.f14400a) && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            RecyclerView.ViewHolder viewHolder = this.f14400a;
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
            return Integer.hashCode(this.d) + l65.a(this.c, (i3 + i2) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChangeInfo(oldHolder=");
            sb.append(this.f14400a);
            sb.append(", newHolder=");
            sb.append(this.b);
            sb.append(", fromTop=");
            sb.append(this.c);
            sb.append(", toTop=");
            return kj1.a(sb, this.d, ')');
        }
    }

    /* compiled from: NormalFuncItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f14401a;
        public final int b;

        public c(int i, int i2) {
            this.f14401a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f14401a == (cVar = (c) obj).f14401a && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f14401a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MoveInfo(fromY=");
            sb.append(this.f14401a);
            sb.append(", toY=");
            return kj1.a(sb, this.b, ')');
        }
    }

    public NormalFuncItemAnimator(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f14398a = recyclerView;
    }

    public static void a(View view) {
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
        view.setClipToOutline(false);
        view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        endAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        viewHolder.itemView.setTranslationY((float) this.f14398a.getHeight());
        this.b.add(viewHolder);
        if (!bi8.D()) {
            return true;
        }
        kg8.e("NormalFuncItemAnimator", "animateAdd " + viewHolder, null);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "oldHolder");
        if (viewHolder == viewHolder2) {
            endAnimation(viewHolder);
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        float translationY = ((float) (i4 - i2)) - view.getTranslationY();
        endAnimation(viewHolder);
        view.setAlpha(1.0f);
        view.setPivotY(0.0f);
        if (viewHolder2 != null) {
            endAnimation(viewHolder2);
            View view2 = viewHolder2.itemView;
            view2.setAlpha(0.0f);
            view2.setTranslationY(-translationY);
        }
        this.e.add(new b(viewHolder, viewHolder2, i2, i4));
        if (!bi8.D()) {
            return true;
        }
        StringBuilder sb = new StringBuilder("animateChange, old:");
        sb.append(viewHolder);
        sb.append(", new:");
        sb.append(viewHolder2);
        sb.append(", fromTop:");
        kg8.e("NormalFuncItemAnimator", yge.a(sb, i2, ", toTop:", i4), null);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        int translationY = ((int) view.getTranslationY()) + i2;
        endAnimation(viewHolder);
        int i5 = i4 - translationY;
        if (i5 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        view.setTranslationY(-((float) i5));
        this.d.put(viewHolder, new c(translationY, i4));
        if (!bi8.D()) {
            return true;
        }
        StringBuilder sb = new StringBuilder("animateMove ");
        sb.append(viewHolder);
        sb.append(", fromY:");
        sb.append(i2);
        sb.append(", toY:");
        d3c.a(sb, i4, "NormalFuncItemAnimator", null);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        endAnimation(viewHolder);
        this.c.add(viewHolder);
        if (!bi8.D()) {
            return true;
        }
        kg8.e("NormalFuncItemAnimator", "animateRemove " + viewHolder, null);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, MapController.ITEM_LAYER_TAG);
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        view.animate().cancel();
        if (((c) this.d.remove(viewHolder)) != null) {
            a(view);
            dispatchMoveFinished(viewHolder);
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                b bVar = (b) arrayList.get(size);
                if (Intrinsics.areEqual(bVar.f14400a, viewHolder) || Intrinsics.areEqual(bVar.b, viewHolder)) {
                    bVar.f14400a = null;
                    bVar.b = null;
                    arrayList.remove(bVar);
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        if (this.c.remove(viewHolder)) {
            a(view);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.b.remove(viewHolder)) {
            a(view);
            dispatchAddFinished(viewHolder);
        }
        this.g.remove(viewHolder);
        this.f.remove(viewHolder);
        this.h.remove(viewHolder);
        this.i.remove(viewHolder);
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        if (bi8.D()) {
            kg8.e("NormalFuncItemAnimator", "endAnimations", null);
        }
        if (isRunning()) {
            this.d.clear();
            this.c.clear();
            this.b.clear();
            this.e.clear();
            for (RecyclerView.ViewHolder viewHolder : CollectionsKt.toSet(this.g)) {
                viewHolder.itemView.animate().cancel();
            }
            for (RecyclerView.ViewHolder viewHolder2 : CollectionsKt.toSet(this.f)) {
                viewHolder2.itemView.animate().cancel();
            }
            for (RecyclerView.ViewHolder viewHolder3 : CollectionsKt.toSet(this.h)) {
                viewHolder3.itemView.animate().cancel();
            }
            for (RecyclerView.ViewHolder viewHolder4 : CollectionsKt.toSet(this.i)) {
                viewHolder4.itemView.animate().cancel();
            }
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.c.isEmpty()) || (!this.b.isEmpty()) || (!this.d.isEmpty()) || (!this.e.isEmpty()) || (!this.f.isEmpty()) || (!this.g.isEmpty()) || (!this.h.isEmpty()) || (!this.i.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        View view;
        View view2;
        ViewPropertyAnimator animate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator alpha;
        ViewPropertyAnimator translationY;
        ViewPropertyAnimator listener;
        View view3;
        ViewPropertyAnimator animate2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        ViewPropertyAnimator alpha2;
        Number number;
        ViewPropertyAnimator listener2;
        LinkedHashSet<RecyclerView.ViewHolder> linkedHashSet = this.c;
        if (!linkedHashSet.isEmpty()) {
            for (RecyclerView.ViewHolder viewHolder : linkedHashSet) {
                View view4 = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view4, "itemView");
                view4.animate().setDuration(450).setInterpolator(new COUIMoveEaseInterpolator()).translationY((float) view4.getHeight()).alpha(0.0f).setListener(new e(viewHolder, this, view4)).start();
                this.g.add(viewHolder);
                if (bi8.D()) {
                    kg8.e("NormalFuncItemAnimator", "animateRemoveImpl " + viewHolder, null);
                }
            }
            linkedHashSet.clear();
        }
        LinkedHashSet<RecyclerView.ViewHolder> linkedHashSet2 = this.b;
        if (!linkedHashSet2.isEmpty()) {
            for (RecyclerView.ViewHolder viewHolder2 : linkedHashSet2) {
                viewHolder2.itemView.setTranslationY((float) this.f14398a.getHeight());
                viewHolder2.itemView.animate().setDuration(450).setInterpolator(new COUIMoveEaseInterpolator()).translationY(0.0f).alpha(1.0f).setListener(new a(viewHolder2, this)).start();
                this.f.add(viewHolder2);
                if (bi8.D()) {
                    kg8.e("NormalFuncItemAnimator", "animateAddImpl " + viewHolder2, null);
                }
            }
            linkedHashSet2.clear();
        }
        LinkedHashMap linkedHashMap = this.d;
        if (!linkedHashMap.isEmpty()) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                RecyclerView.ViewHolder viewHolder3 = (RecyclerView.ViewHolder) entry.getKey();
                c cVar = (c) entry.getValue();
                viewHolder3.itemView.animate().setDuration(450).setInterpolator(new COUIMoveEaseInterpolator()).translationY(0.0f).setListener(new d(viewHolder3, this)).start();
                this.h.add(viewHolder3);
                if (bi8.D()) {
                    kg8.e("NormalFuncItemAnimator", "animateMoveImpl start " + viewHolder3, null);
                }
            }
            linkedHashMap.clear();
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                RecyclerView.ViewHolder viewHolder4 = bVar.f14400a;
                RecyclerView.ViewHolder viewHolder5 = bVar.b;
                if (viewHolder5 != null) {
                    view = viewHolder5.itemView;
                } else {
                    view = null;
                }
                if (!(viewHolder4 == null || (view3 = viewHolder4.itemView) == null || (animate2 = view3.animate()) == null || (duration2 = animate2.setDuration(450)) == null || (interpolator2 = duration2.setInterpolator(new COUIMoveEaseInterpolator())) == null || (alpha2 = interpolator2.alpha(0.0f)) == null)) {
                    if (view != null) {
                        number = Float.valueOf(view.getTranslationY());
                    } else {
                        number = 0;
                    }
                    ViewPropertyAnimator translationY2 = alpha2.translationY(-number.floatValue());
                    if (!(translationY2 == null || (listener2 = translationY2.setListener(new b(viewHolder4, this))) == null)) {
                        listener2.start();
                    }
                }
                if (!(viewHolder5 == null || (view2 = viewHolder5.itemView) == null || (animate = view2.animate()) == null || (duration = animate.setDuration(450)) == null || (interpolator = duration.setInterpolator(new COUIMoveEaseInterpolator())) == null || (alpha = interpolator.alpha(1.0f)) == null || (translationY = alpha.translationY(0.0f)) == null || (listener = translationY.setListener(new c(viewHolder5, this))) == null)) {
                    listener.start();
                }
                if (bi8.D()) {
                    kg8.e("NormalFuncItemAnimator", "animateChangeImpl " + bVar, null);
                }
            }
            arrayList.clear();
        }
    }
}
