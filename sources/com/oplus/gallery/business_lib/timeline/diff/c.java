package com.oplus.gallery.business_lib.timeline.diff;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m07;
import com.oplus.aiunit.vision.q8d;
import com.oplus.aiunit.vision.u4c;
import com.oplus.gallery.business_lib.timeline.diff.ElementHolder;
import com.oplus.gallery.business_lib.timeline.diff.c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: DiffAnimator.kt */
@SourceDebugExtension({"SMAP\nDiffAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiffAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/DiffAnimator\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n43#2:194\n95#2,14:195\n32#2:209\n95#2,14:210\n43#2:224\n95#2,14:225\n32#2:239\n95#2,14:240\n43#2:254\n95#2,14:255\n32#2:269\n95#2,14:270\n1855#3,2:284\n1855#3,2:286\n*S KotlinDebug\n*F\n+ 1 DiffAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/DiffAnimator\n*L\n58#1:194\n58#1:195,14\n61#1:209\n61#1:210,14\n82#1:224\n82#1:225,14\n85#1:239\n85#1:240,14\n105#1:254\n105#1:255,14\n108#1:269\n108#1:270,14\n139#1:284,2\n149#1:286,2\n*E\n"})
/* loaded from: classes8.dex */
public final class c<T extends ElementHolder> {
    public static final COUIMoveEaseInterpolator l = new COUIMoveEaseInterpolator();
    public static final COUIEaseInterpolator m = new COUIEaseInterpolator();
    public static final COUIMoveEaseInterpolator n = new COUIMoveEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Unit> f13626a;
    public final long b = 400;
    public final long c = 167;
    public final long d = 483;
    public final COUIMoveEaseInterpolator e = l;
    public final COUIEaseInterpolator f = m;
    public final COUIMoveEaseInterpolator g = n;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public a<T> k;

    /* compiled from: DiffAnimator.kt */
    /* loaded from: classes8.dex */
    public interface a<T extends ElementHolder> {
        void a();

        void b(T t, float f);

        void c(T t);

        void d(T t);

        void e(T t);

        void f(T t);

        void g(T t);

        void h(T t);

        void i(T t, float f);

        void j(T t, float f);
    }

    /* compiled from: DiffAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        public static void a(Rect rect, Rect rect2, float f, Rect rect3) {
            Intrinsics.checkNotNullParameter(rect, "start");
            Intrinsics.checkNotNullParameter(rect2, "end");
            Intrinsics.checkNotNullParameter(rect3, "outRect");
            COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = c.l;
            int i = rect.left;
            rect3.left = MathKt.roundToInt((((float) (rect2.left - i)) * f) + ((float) i));
            int i2 = rect.top;
            rect3.top = MathKt.roundToInt((((float) (rect2.top - i2)) * f) + ((float) i2));
            int i3 = rect.right;
            rect3.right = MathKt.roundToInt((((float) (rect2.right - i3)) * f) + ((float) i3));
            int i4 = rect.bottom;
            rect3.bottom = MathKt.roundToInt((((float) (rect2.bottom - i4)) * f) + ((float) i4));
        }
    }

    public c(m07 m07) {
        Intrinsics.checkNotNullParameter(m07, "requestInvalidate");
        this.f13626a = m07;
    }

    public final void a(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
        t.b(ElementHolder.DiffAnimateState.INSERT);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.b);
        this.h.add(t);
        duration.setInterpolator(this.e);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(t) { // from class: com.oplus.aiunit.vision.ii5
            public final /* synthetic */ ElementHolder b;

            {
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c cVar = c.this;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                ElementHolder elementHolder = this.b;
                Intrinsics.checkNotNullParameter(elementHolder, "$holder");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                c.a<T> aVar = cVar.k;
                if (aVar != 0) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    aVar.b(elementHolder, ((Float) animatedValue).floatValue());
                }
                cVar.f13626a.invoke();
            }
        });
        Intrinsics.checkNotNull(duration);
        duration.addListener(new d(this, t));
        duration.addListener(new C0672c(this, t));
        duration.start();
        t.j = duration;
    }

    public final void b(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
        t.b(ElementHolder.DiffAnimateState.MOVE);
        q8d q8d = new q8d();
        q8d.f8863a = 0.0f;
        q8d.b = 1.0f;
        q8d.setFloatValues(0.0f, 1.0f);
        this.j.add(t);
        q8d.setDuration(this.d);
        q8d.setInterpolator(this.g);
        q8d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(t) { // from class: com.oplus.aiunit.vision.ji5
            public final /* synthetic */ ElementHolder b;

            {
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c cVar = c.this;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                ElementHolder elementHolder = this.b;
                Intrinsics.checkNotNullParameter(elementHolder, "$holder");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                c.a<T> aVar = cVar.k;
                if (aVar != 0) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    aVar.j(elementHolder, ((Float) animatedValue).floatValue());
                }
                cVar.f13626a.invoke();
            }
        });
        q8d.addListener(new f(this, t));
        q8d.addListener(new e(this, t));
        q8d.start();
        t.j = q8d;
    }

    public final void c(T t) {
        Intrinsics.checkNotNullParameter(t, "holder");
        t.b(ElementHolder.DiffAnimateState.REMOVE);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.c);
        this.i.add(t);
        duration.setInterpolator(this.f);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(t) { // from class: com.oplus.aiunit.vision.hi5
            public final /* synthetic */ ElementHolder b;

            {
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c cVar = c.this;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                ElementHolder elementHolder = this.b;
                Intrinsics.checkNotNullParameter(elementHolder, "$holder");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                c.a<T> aVar = cVar.k;
                if (aVar != 0) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    aVar.i(elementHolder, ((Float) animatedValue).floatValue());
                }
                cVar.f13626a.invoke();
            }
        });
        Intrinsics.checkNotNull(duration);
        duration.addListener(new h(this, t));
        duration.addListener(new g(this, t));
        duration.start();
        t.j = duration;
    }

    public final void d() {
        kg8.e("DiffAnimator", "cancelAnimations. " + this, null);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.h);
        arrayList.addAll(this.i);
        arrayList.addAll(this.j);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ValueAnimator valueAnimator = ((ElementHolder) it.next()).j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
    }

    public final boolean e() {
        if (!this.h.isEmpty() || !this.i.isEmpty() || !this.j.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean f(ElementHolder elementHolder) {
        Intrinsics.checkNotNullParameter(elementHolder, "holder");
        if (CollectionsKt.contains(this.h, elementHolder) || CollectionsKt.contains(this.i, elementHolder) || CollectionsKt.contains(this.j, elementHolder)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiffAnimator: insert[");
        u4c.b(this.h, sb, "], remove[");
        u4c.b(this.i, sb, "], move[");
        sb.append(this.j.size());
        sb.append(']');
        return sb.toString();
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 DiffAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/DiffAnimator\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n62#3,5:139\n98#4:144\n97#5:145\n*E\n"})
    /* renamed from: com.oplus.gallery.business_lib.timeline.diff.c$c  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0672c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ElementHolder f13627a;
        public final /* synthetic */ c b;

        public C0672c(c cVar, ElementHolder elementHolder) {
            this.f13627a = elementHolder;
            this.b = cVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: com.oplus.gallery.business_lib.timeline.diff.c$a<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            a<T> aVar;
            ElementHolder.DiffAnimateState diffAnimateState = ElementHolder.DiffAnimateState.NONE;
            ElementHolder elementHolder = this.f13627a;
            elementHolder.b(diffAnimateState);
            c cVar = this.b;
            a<T> aVar2 = cVar.k;
            if (aVar2 != 0) {
                aVar2.c(elementHolder);
            }
            cVar.h.remove(elementHolder);
            if (!cVar.e() && (aVar = cVar.k) != null) {
                aVar.a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 DiffAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/DiffAnimator\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n59#5,2:141\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f13628a;
        public final /* synthetic */ ElementHolder b;

        public d(c cVar, ElementHolder elementHolder) {
            this.f13628a = cVar;
            this.b = elementHolder;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.oplus.gallery.business_lib.timeline.diff.c$a<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            a<T> aVar = this.f13628a.k;
            if (aVar != 0) {
                aVar.g(this.b);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 DiffAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/DiffAnimator\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n109#3,5:139\n98#4:144\n97#5:145\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ElementHolder f13629a;
        public final /* synthetic */ c b;

        public e(c cVar, ElementHolder elementHolder) {
            this.f13629a = elementHolder;
            this.b = cVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: com.oplus.gallery.business_lib.timeline.diff.c$a<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            a<T> aVar;
            ElementHolder.DiffAnimateState diffAnimateState = ElementHolder.DiffAnimateState.NONE;
            ElementHolder elementHolder = this.f13629a;
            elementHolder.b(diffAnimateState);
            c cVar = this.b;
            a<T> aVar2 = cVar.k;
            if (aVar2 != 0) {
                aVar2.h(elementHolder);
            }
            cVar.j.remove(elementHolder);
            if (!cVar.e() && (aVar = cVar.k) != null) {
                aVar.a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 DiffAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/DiffAnimator\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n106#5,2:141\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f13630a;
        public final /* synthetic */ ElementHolder b;

        public f(c cVar, ElementHolder elementHolder) {
            this.f13630a = cVar;
            this.b = elementHolder;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.oplus.gallery.business_lib.timeline.diff.c$a<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            a<T> aVar = this.f13630a.k;
            if (aVar != 0) {
                aVar.e(this.b);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 DiffAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/DiffAnimator\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n86#3,5:139\n98#4:144\n97#5:145\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class g implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ElementHolder f13631a;
        public final /* synthetic */ c b;

        public g(c cVar, ElementHolder elementHolder) {
            this.f13631a = elementHolder;
            this.b = cVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: com.oplus.gallery.business_lib.timeline.diff.c$a<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            a<T> aVar;
            ElementHolder.DiffAnimateState diffAnimateState = ElementHolder.DiffAnimateState.NONE;
            ElementHolder elementHolder = this.f13631a;
            elementHolder.b(diffAnimateState);
            c cVar = this.b;
            a<T> aVar2 = cVar.k;
            if (aVar2 != 0) {
                aVar2.d(elementHolder);
            }
            cVar.i.remove(elementHolder);
            if (!cVar.e() && (aVar = cVar.k) != null) {
                aVar.a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 DiffAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/DiffAnimator\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n83#5,2:141\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f13632a;
        public final /* synthetic */ ElementHolder b;

        public h(c cVar, ElementHolder elementHolder) {
            this.f13632a = cVar;
            this.b = elementHolder;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.oplus.gallery.business_lib.timeline.diff.c$a<T extends com.oplus.gallery.business_lib.timeline.diff.ElementHolder> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            a<T> aVar = this.f13632a.k;
            if (aVar != 0) {
                aVar.f(this.b);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
