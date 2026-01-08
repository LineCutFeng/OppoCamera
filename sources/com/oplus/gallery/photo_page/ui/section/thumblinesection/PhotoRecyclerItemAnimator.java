package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ltg;
import com.oplus.aiunit.vision.mtg;
import com.oplus.aiunit.vision.ntg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PhotoRecyclerItemAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoRecyclerItemAnimator;", "Landroidx/recyclerview/widget/SimpleItemAnimator;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoRecyclerItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoRecyclerItemAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoRecyclerItemAnimator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n"})
/* loaded from: classes9.dex */
public abstract class PhotoRecyclerItemAnimator extends SimpleItemAnimator {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f14486a = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> b = new ArrayList<>();
    public final ArrayList<c> c = new ArrayList<>();
    public final ArrayList<b> d = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> e = new ArrayList<>();
    public final ArrayList<ArrayList<c>> f = new ArrayList<>();
    public final ArrayList<ArrayList<b>> g = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> h = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> i = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> j = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> k = new ArrayList<>();

    /* compiled from: PhotoRecyclerItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static class a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
        }
    }

    /* compiled from: PhotoRecyclerItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.ViewHolder f14487a;
        public RecyclerView.ViewHolder b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(viewHolder, "oldHolder");
            Intrinsics.checkNotNullParameter(viewHolder2, "newHolder");
            this.f14487a = viewHolder;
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
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f14487a, bVar.f14487a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            RecyclerView.ViewHolder viewHolder = this.f14487a;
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
            StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
            sb.append(this.f14487a);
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

    /* compiled from: PhotoRecyclerItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f14488a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public c(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(viewHolder, "holder");
            this.f14488a = viewHolder;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f14488a, cVar.f14488a) && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, this.f14488a.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MoveInfo(holder=");
            sb.append(this.f14488a);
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

    /* compiled from: PhotoRecyclerItemAnimator.kt */
    /* loaded from: classes9.dex */
    public final class d {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f14489a;
        public final /* synthetic */ PhotoRecyclerItemAnimator b;

        public d(PhotoRecyclerItemAnimator photoRecyclerItemAnimator, RecyclerView.ViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            this.b = photoRecyclerItemAnimator;
            this.f14489a = viewHolder;
        }
    }

    /* compiled from: PhotoRecyclerItemAnimator.kt */
    /* loaded from: classes9.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f14490a;
        public final /* synthetic */ PhotoRecyclerItemAnimator b;

        public e(PhotoRecyclerItemAnimator photoRecyclerItemAnimator, RecyclerView.ViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            this.b = photoRecyclerItemAnimator;
            this.f14490a = viewHolder;
        }
    }

    /* compiled from: PhotoRecyclerItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoRecyclerItemAnimator f14491a;
        public final /* synthetic */ RecyclerView.ViewHolder b;
        public final /* synthetic */ View c;
        public final /* synthetic */ ViewPropertyAnimator d;

        public f(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, PhotoRecyclerItemAnimator photoRecyclerItemAnimator) {
            this.f14491a = photoRecyclerItemAnimator;
            this.b = viewHolder;
            this.c = view;
            this.d = viewPropertyAnimator;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator.a, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.c.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.d.setListener(null);
            PhotoRecyclerItemAnimator photoRecyclerItemAnimator = this.f14491a;
            RecyclerView.ViewHolder viewHolder = this.b;
            photoRecyclerItemAnimator.dispatchAddFinished(viewHolder);
            photoRecyclerItemAnimator.h.remove(viewHolder);
            photoRecyclerItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.f14491a.dispatchAddStarting(this.b);
        }
    }

    /* compiled from: PhotoRecyclerItemAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoRecyclerItemAnimator f14492a;
        public final /* synthetic */ RecyclerView.ViewHolder b;
        public final /* synthetic */ ViewPropertyAnimator c;
        public final /* synthetic */ View d;

        public g(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, PhotoRecyclerItemAnimator photoRecyclerItemAnimator) {
            this.f14492a = photoRecyclerItemAnimator;
            this.b = viewHolder;
            this.c = viewPropertyAnimator;
            this.d = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.c.setListener(null);
            this.d.setAlpha(1.0f);
            PhotoRecyclerItemAnimator photoRecyclerItemAnimator = this.f14492a;
            RecyclerView.ViewHolder viewHolder = this.b;
            photoRecyclerItemAnimator.dispatchRemoveFinished(viewHolder);
            photoRecyclerItemAnimator.j.remove(viewHolder);
            photoRecyclerItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.f14492a.dispatchRemoveStarting(this.b);
        }
    }

    public PhotoRecyclerItemAnimator() {
        setSupportsChangeAnimations(false);
    }

    public static void a(View view) {
        view.setAlpha(1.0f);
        view.setScaleY(1.0f);
        view.setScaleX(1.0f);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        view.setRotation(0.0f);
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setPivotY(((float) view.getMeasuredHeight()) / 2.0f);
        view.setPivotX(((float) view.getMeasuredWidth()) / 2.0f);
        view.animate().setInterpolator(null).setStartDelay(0);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        endAnimation(viewHolder);
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        a(view);
        c(viewHolder);
        this.b.add(viewHolder);
        return true;
    }

    public void animateAddImpl(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        ViewPropertyAnimator animate = view.animate();
        this.h.add(viewHolder);
        animate.alpha(1.0f).setDuration(getAddDuration()).setListener(new f(view, animate, viewHolder, this)).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(viewHolder2, "newHolder");
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        endAnimation(viewHolder);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        endAnimation(viewHolder2);
        viewHolder2.itemView.setTranslationX(-((float) ((int) (((float) (i3 - i)) - translationX))));
        viewHolder2.itemView.setTranslationY(-((float) ((int) (((float) (i4 - i2)) - translationY))));
        viewHolder2.itemView.setAlpha(0.0f);
        this.d.add(new b(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        int translationX = i + ((int) viewHolder.itemView.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        endAnimation(viewHolder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-((float) i5));
        }
        if (i6 != 0) {
            view.setTranslationY(-((float) i6));
        }
        this.c.add(new c(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        endAnimation(viewHolder);
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        a(view);
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        this.f14486a.add(viewHolder);
        return true;
    }

    public void animateRemoveImpl(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        ViewPropertyAnimator animate = view.animate();
        this.j.add(viewHolder);
        animate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new g(view, animate, viewHolder, this)).start();
    }

    public final boolean b(b bVar, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (bVar.b == viewHolder) {
            bVar.b = null;
        } else if (bVar.f14487a != viewHolder) {
            return false;
        } else {
            bVar.f14487a = null;
            z = true;
        }
        if (viewHolder != null) {
            viewHolder.itemView.setAlpha(1.0f);
            viewHolder.itemView.setTranslationX(0.0f);
            viewHolder.itemView.setTranslationY(0.0f);
        }
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    public void c(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
    }

    public final void cancelAll(List<? extends RecyclerView.ViewHolder> list) {
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                ((RecyclerView.ViewHolder) list.get(size)).itemView.animate().cancel();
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
    public void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, MapController.ITEM_LAYER_TAG);
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        view.animate().cancel();
        ArrayList<c> arrayList = this.c;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                c cVar = arrayList.get(size);
                Intrinsics.checkNotNullExpressionValue(cVar, "get(...)");
                if (cVar.f14488a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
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
        if (this.f14486a.remove(viewHolder)) {
            View view2 = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            a(view2);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.b.remove(viewHolder)) {
            View view3 = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            a(view3);
            dispatchAddFinished(viewHolder);
        }
        ArrayList<ArrayList<b>> arrayList2 = this.g;
        int size2 = arrayList2.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                ArrayList<b> arrayList3 = arrayList2.get(size2);
                Intrinsics.checkNotNullExpressionValue(arrayList3, "get(...)");
                ArrayList<b> arrayList4 = arrayList3;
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
        ArrayList<ArrayList<c>> arrayList5 = this.f;
        int size3 = arrayList5.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i3 = size3 - 1;
                ArrayList<c> arrayList6 = arrayList5.get(size3);
                Intrinsics.checkNotNullExpressionValue(arrayList6, "get(...)");
                ArrayList<c> arrayList7 = arrayList6;
                int size4 = arrayList7.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i4 = size4 - 1;
                        c cVar2 = arrayList7.get(size4);
                        Intrinsics.checkNotNullExpressionValue(cVar2, "get(...)");
                        if (cVar2.f14488a == viewHolder) {
                            view.setTranslationY(0.0f);
                            view.setTranslationX(0.0f);
                            dispatchMoveFinished(viewHolder);
                            arrayList7.remove(size4);
                            if (arrayList7.isEmpty()) {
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
        ArrayList<ArrayList<RecyclerView.ViewHolder>> arrayList8 = this.e;
        int size5 = arrayList8.size() - 1;
        if (size5 >= 0) {
            while (true) {
                int i5 = size5 - 1;
                ArrayList<RecyclerView.ViewHolder> arrayList9 = arrayList8.get(size5);
                Intrinsics.checkNotNullExpressionValue(arrayList9, "get(...)");
                ArrayList<RecyclerView.ViewHolder> arrayList10 = arrayList9;
                if (arrayList10.remove(viewHolder)) {
                    View view4 = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(view4, "itemView");
                    a(view4);
                    dispatchAddFinished(viewHolder);
                    if (arrayList10.isEmpty()) {
                        arrayList8.remove(size5);
                    }
                }
                if (i5 < 0) {
                    break;
                }
                size5 = i5;
            }
        }
        this.j.remove(viewHolder);
        this.h.remove(viewHolder);
        this.k.remove(viewHolder);
        this.i.remove(viewHolder);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimations() {
        ArrayList<c> arrayList = this.c;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            c cVar = arrayList.get(size);
            Intrinsics.checkNotNullExpressionValue(cVar, "get(...)");
            c cVar2 = cVar;
            View view = cVar2.f14488a.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(cVar2.f14488a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList2 = this.f14486a;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            RecyclerView.ViewHolder viewHolder = arrayList2.get(size2);
            Intrinsics.checkNotNullExpressionValue(viewHolder, "get(...)");
            dispatchRemoveFinished(viewHolder);
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList3 = this.b;
        for (int size3 = arrayList3.size() - 1; -1 < size3; size3--) {
            RecyclerView.ViewHolder viewHolder2 = arrayList3.get(size3);
            Intrinsics.checkNotNullExpressionValue(viewHolder2, "get(...)");
            RecyclerView.ViewHolder viewHolder3 = viewHolder2;
            View view2 = viewHolder3.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            a(view2);
            dispatchAddFinished(viewHolder3);
            arrayList3.remove(size3);
        }
        ArrayList<b> arrayList4 = this.d;
        for (int size4 = arrayList4.size() - 1; -1 < size4; size4--) {
            b bVar = arrayList4.get(size4);
            Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
            b bVar2 = bVar;
            RecyclerView.ViewHolder viewHolder4 = bVar2.f14487a;
            if (viewHolder4 != null) {
                b(bVar2, viewHolder4);
            }
            RecyclerView.ViewHolder viewHolder5 = bVar2.b;
            if (viewHolder5 != null) {
                b(bVar2, viewHolder5);
            }
        }
        arrayList4.clear();
        if (isRunning()) {
            ArrayList<ArrayList<c>> arrayList5 = this.f;
            for (int size5 = arrayList5.size() - 1; -1 < size5; size5--) {
                ArrayList<c> arrayList6 = arrayList5.get(size5);
                Intrinsics.checkNotNullExpressionValue(arrayList6, "get(...)");
                ArrayList<c> arrayList7 = arrayList6;
                for (int size6 = arrayList7.size() - 1; -1 < size6; size6--) {
                    c cVar3 = arrayList7.get(size6);
                    Intrinsics.checkNotNullExpressionValue(cVar3, "get(...)");
                    c cVar4 = cVar3;
                    View view3 = cVar4.f14488a.itemView;
                    Intrinsics.checkNotNullExpressionValue(view3, "itemView");
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    dispatchMoveFinished(cVar4.f14488a);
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
                    RecyclerView.ViewHolder viewHolder6 = arrayList10.get(size8);
                    Intrinsics.checkNotNullExpressionValue(viewHolder6, "get(...)");
                    RecyclerView.ViewHolder viewHolder7 = viewHolder6;
                    View view4 = viewHolder7.itemView;
                    Intrinsics.checkNotNullExpressionValue(view4, "itemView");
                    view4.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder7);
                    if (size8 < arrayList10.size()) {
                        arrayList10.remove(size8);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList8.remove(arrayList10);
                    }
                }
            }
            ArrayList<ArrayList<b>> arrayList11 = this.g;
            for (int size9 = arrayList11.size() - 1; -1 < size9; size9--) {
                ArrayList<b> arrayList12 = arrayList11.get(size9);
                Intrinsics.checkNotNullExpressionValue(arrayList12, "get(...)");
                ArrayList<b> arrayList13 = arrayList12;
                for (int size10 = arrayList13.size() - 1; -1 < size10; size10--) {
                    b bVar3 = arrayList13.get(size10);
                    Intrinsics.checkNotNullExpressionValue(bVar3, "get(...)");
                    b bVar4 = bVar3;
                    RecyclerView.ViewHolder viewHolder8 = bVar4.f14487a;
                    if (viewHolder8 != null) {
                        b(bVar4, viewHolder8);
                    }
                    RecyclerView.ViewHolder viewHolder9 = bVar4.b;
                    if (viewHolder9 != null) {
                        b(bVar4, viewHolder9);
                    }
                    if (arrayList13.isEmpty()) {
                        arrayList11.remove(arrayList13);
                    }
                }
            }
            cancelAll(this.j);
            cancelAll(this.i);
            cancelAll(this.h);
            cancelAll(this.k);
            dispatchAnimationsFinished();
        }
    }

    public final void endChangeAnimation(List<b> list, RecyclerView.ViewHolder viewHolder) {
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                b bVar = list.get(size);
                if (b(bVar, viewHolder) && bVar.f14487a == null && bVar.b == null) {
                    list.remove(bVar);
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
    public boolean isRunning() {
        if ((!this.b.isEmpty()) || (!this.d.isEmpty()) || (!this.c.isEmpty()) || (!this.f14486a.isEmpty()) || (!this.i.isEmpty()) || (!this.j.isEmpty()) || (!this.h.isEmpty()) || (!this.k.isEmpty()) || (!this.f.isEmpty()) || (!this.e.isEmpty()) || (!this.g.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        long j;
        long j2;
        View view;
        ArrayList<RecyclerView.ViewHolder> arrayList = this.f14486a;
        boolean z = !arrayList.isEmpty();
        ArrayList<c> arrayList2 = this.c;
        boolean z2 = !arrayList2.isEmpty();
        ArrayList<b> arrayList3 = this.d;
        boolean z3 = !arrayList3.isEmpty();
        ArrayList<RecyclerView.ViewHolder> arrayList4 = this.b;
        boolean z4 = !arrayList4.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.ViewHolder> it = arrayList.iterator();
            while (it.hasNext()) {
                RecyclerView.ViewHolder next = it.next();
                Intrinsics.checkNotNull(next);
                animateRemoveImpl(next);
            }
            arrayList.clear();
            if (z2) {
                ArrayList<c> arrayList5 = new ArrayList<>(arrayList2);
                this.f.add(arrayList5);
                arrayList2.clear();
                ltg ltg = new ltg(0, this, arrayList5);
                if (z) {
                    View view2 = arrayList5.get(0).f14488a.itemView;
                    Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                    view2.postOnAnimationDelayed(ltg, getRemoveDuration());
                } else {
                    ltg.run();
                }
            }
            if (z3) {
                ArrayList<b> arrayList6 = new ArrayList<>(arrayList3);
                this.g.add(arrayList6);
                arrayList3.clear();
                mtg mtg = new mtg(0, this, arrayList6);
                if (z) {
                    RecyclerView.ViewHolder viewHolder = arrayList6.get(0).f14487a;
                    if (!(viewHolder == null || (view = viewHolder.itemView) == null)) {
                        view.postOnAnimationDelayed(mtg, getRemoveDuration());
                    }
                } else {
                    mtg.run();
                }
            }
            if (z4) {
                ArrayList<RecyclerView.ViewHolder> arrayList7 = new ArrayList<>(arrayList4);
                this.e.add(arrayList7);
                arrayList4.clear();
                ntg ntg = new ntg(0, this, arrayList7);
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
                    View view3 = arrayList7.get(0).itemView;
                    Intrinsics.checkNotNullExpressionValue(view3, "itemView");
                    view3.postOnAnimationDelayed(ntg, RangesKt.coerceAtLeast(j2, j3) + j);
                    return;
                }
                ntg.run();
            }
        }
    }
}
