package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView;
import com.oplus.gallery.framework.abilities.draganddrop.R$dimen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DragDropAnimationHelper.kt */
@SourceDebugExtension({"SMAP\nDragDropAnimationHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragDropAnimationHelper.kt\ncom/oplus/gallery/business_lib/util/draganddrop/animation/DragDropAnimationHelper\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,308:1\n32#2:309\n95#2,14:310\n43#2:324\n95#2,14:325\n32#2:339\n95#2,14:340\n43#2:354\n95#2,14:355\n32#2:369\n95#2,14:370\n43#2:384\n95#2,14:385\n1549#3:399\n1620#3,3:400\n1549#3:403\n1620#3,3:404\n1855#3,2:409\n36#4:407\n36#4:408\n*S KotlinDebug\n*F\n+ 1 DragDropAnimationHelper.kt\ncom/oplus/gallery/business_lib/util/draganddrop/animation/DragDropAnimationHelper\n*L\n104#1:309\n104#1:310,14\n115#1:324\n115#1:325,14\n156#1:339\n156#1:340,14\n160#1:354\n160#1:355,14\n202#1:369\n202#1:370,14\n206#1:384\n206#1:385,14\n229#1:399\n229#1:400,3\n230#1:403\n230#1:404,3\n294#1:409,2\n275#1:407\n284#1:408\n*E\n"})
/* loaded from: classes8.dex */
public final class qu5 {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f9168a;
    public final ku5 b;
    public final int c;
    public final Function2<Context, List<Integer>, List<Rect>> d;
    public boolean e;
    public final ViewGroup f;
    public ValueAnimator g;
    public ValueAnimator h;
    public List<Pair<Integer, Pair<String, Bitmap>>> k;
    public final DragAnimationView l;
    public float i = -1.0f;
    public float j = -1.0f;
    public final pu5 m = new pu5(this);

    @JvmOverloads
    public qu5(FragmentActivity fragmentActivity, ku5 ku5, int i, Function2 function2) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(ku5, "dragData");
        Intrinsics.checkNotNullParameter(function2, "getRectByIndexCallback");
        this.f9168a = fragmentActivity;
        this.b = ku5;
        this.c = i;
        this.d = function2;
        View findViewById = fragmentActivity.findViewById(16908290);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.f = (ViewGroup) findViewById;
        this.l = new DragAnimationView(fragmentActivity, ku5, i, i);
    }

    public static final void a(qu5 qu5) {
        boolean z;
        ViewGroup viewGroup = qu5.f;
        DragAnimationView dragAnimationView = qu5.l;
        if (viewGroup.indexOfChild(dragAnimationView) != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            viewGroup.removeView(dragAnimationView);
        }
        viewGroup.addView(dragAnimationView);
    }

    public final void b(boolean z) {
        boolean z2;
        ViewGroup viewGroup = this.f;
        DragAnimationView dragAnimationView = this.l;
        if (viewGroup.indexOfChild(dragAnimationView) != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            viewGroup.removeView(dragAnimationView);
        }
        if (!z) {
            dv5.b(this.f9168a.getWindow(), this.b, this.c, true);
        }
    }

    public final ArrayList<Pair<Bitmap, Rect>> c(List<Pair<Integer, Pair<String, Bitmap>>> list) {
        List<Pair<Integer, Pair<String, Bitmap>>> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) ((Pair) it.next()).getFirst()).intValue()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add((Pair) ((Pair) it2.next()).getSecond());
        }
        List<Rect> invoke = this.d.invoke(this.f9168a, arrayList);
        ArrayList<Pair<Bitmap, Rect>> arrayList3 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList3.add(new Pair<>(((Pair) arrayList2.get(i)).getSecond(), invoke.get(i)));
        }
        return arrayList3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0025, code lost:
        if (r0 == false) goto L_0x0027;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(float r9, float r10) {
        /*
            r8 = this;
            android.animation.ValueAnimator r0 = r8.g
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x000e
            boolean r0 = r0.isRunning()
            if (r0 != r2) goto L_0x000e
            r0 = r2
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            if (r0 == 0) goto L_0x00ad
            float r0 = r8.i
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0019
            r0 = r2
            goto L_0x001a
        L_0x0019:
            r0 = r1
        L_0x001a:
            if (r0 == 0) goto L_0x0027
            float r0 = r8.j
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 != 0) goto L_0x0024
            r0 = r2
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            if (r0 != 0) goto L_0x00a9
        L_0x0027:
            com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView r0 = r8.l
            float r3 = r0.z
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r2 = r1
        L_0x0032:
            if (r2 == 0) goto L_0x0040
            java.lang.String r0 = r0.getTag()
            r1 = 0
            java.lang.String r2 = "updateTogetherMovePosition-progress = 0 return"
            com.oplus.aiunit.vision.kg8.e(r0, r2, r1)
            goto L_0x00a9
        L_0x0040:
            java.util.ArrayList r2 = r0.d(r9, r10)
            java.util.ArrayList<com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView$a> r3 = r0.e
            int r4 = r3.size()
            r5 = r1
        L_0x004b:
            if (r5 >= r4) goto L_0x00a5
            int r6 = r0.x
            if (r5 >= r6) goto L_0x0056
            java.lang.Object r6 = r2.get(r5)
            goto L_0x005a
        L_0x0056:
            java.lang.Object r6 = r2.get(r1)
        L_0x005a:
            android.graphics.RectF r6 = (android.graphics.RectF) r6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.Object r7 = r3.get(r5)
            com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView$a r7 = (com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView.a) r7
            android.graphics.RectF r7 = r7.d
            r7.set(r6)
            java.lang.Object r6 = r3.get(r5)
            com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView$a r6 = (com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView.a) r6
            android.graphics.RectF r6 = r6.l
            java.lang.Object r7 = r3.get(r5)
            com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView$a r7 = (com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView.a) r7
            android.graphics.RectF r7 = r7.e
            float r7 = r7.left
            r6.left = r7
            java.lang.Object r7 = r3.get(r5)
            com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView$a r7 = (com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView.a) r7
            android.graphics.RectF r7 = r7.e
            float r7 = r7.top
            r6.top = r7
            java.lang.Object r7 = r3.get(r5)
            com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView$a r7 = (com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView.a) r7
            android.graphics.RectF r7 = r7.e
            float r7 = r7.right
            r6.right = r7
            java.lang.Object r7 = r3.get(r5)
            com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView$a r7 = (com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView.a) r7
            android.graphics.RectF r7 = r7.e
            float r7 = r7.bottom
            r6.bottom = r7
            int r5 = r5 + 1
            goto L_0x004b
        L_0x00a5:
            float r1 = r0.z
            r0.w = r1
        L_0x00a9:
            r8.i = r9
            r8.j = r10
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qu5.d(float, float):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
        if ((!r0.isEmpty()) == false) goto L_0x002e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(float r4, float r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "startTogetherAnim come,dragStartX="
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = ",dragStartY="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "DragAnimationHelper"
            com.oplus.aiunit.vision.kg8.e(r2, r0, r1)
            java.util.List<kotlin.Pair<java.lang.Integer, kotlin.Pair<java.lang.String, android.graphics.Bitmap>>> r0 = r3.k
            r1 = 0
            if (r0 == 0) goto L_0x002d
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r2 = 1
            r0 = r0 ^ r2
            if (r0 != 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r2 = r1
        L_0x002e:
            if (r2 == 0) goto L_0x0031
            return
        L_0x0031:
            java.util.List<kotlin.Pair<java.lang.Integer, kotlin.Pair<java.lang.String, android.graphics.Bitmap>>> r0 = r3.k
            if (r0 == 0) goto L_0x006b
            java.util.ArrayList r0 = r3.c(r0)
            r3.h(r0, r4, r5)
            r0 = 450(0x1c2, float:6.3E-43)
            int[] r0 = new int[]{r1, r0}
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.oplus.aiunit.vision.qu5$a r2 = new com.oplus.aiunit.vision.qu5$a
            r2.<init>(r3)
            r0.addListener(r2)
            com.oplus.aiunit.vision.qu5$b r2 = new com.oplus.aiunit.vision.qu5$b
            r2.<init>(r3, r4, r5)
            r0.addListener(r2)
            r3.g = r0
            com.oplus.aiunit.vision.nu5 r4 = new com.oplus.aiunit.vision.nu5
            r4.<init>(r3, r1)
            r0.addUpdateListener(r4)
            r3 = 450(0x1c2, double:2.223E-321)
            r0.setDuration(r3)
            r0.start()
        L_0x006b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qu5.e(float, float):void");
    }

    public final void f(float f, float f2) {
        boolean z;
        List<Pair<Integer, Pair<String, Bitmap>>> list;
        ValueAnimator valueAnimator = this.g;
        boolean z2 = true;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.e("DragAnimationHelper", "stopAnmiationAndReverse come", null);
            ValueAnimator valueAnimator2 = this.g;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
                valueAnimator2.cancel();
            }
            DragAnimationView dragAnimationView = this.l;
            float f3 = (float) 450;
            float progress = dragAnimationView.getProgress() * f3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(dragAnimationView.getProgress() * f3, 0.0f);
            Intrinsics.checkNotNull(ofFloat);
            ofFloat.addListener(new tu5(this));
            ofFloat.addListener(new uu5(this));
            this.h = ofFloat;
            ofFloat.addUpdateListener(new mu5(this, 0));
            ofFloat.setDuration((long) (progress - ((float) 0)));
            ofFloat.start();
            return;
        }
        kg8.e("DragAnimationHelper", "startTogetherReverseAnimInternal come", null);
        List<Pair<Integer, Pair<String, Bitmap>>> list2 = this.k;
        if (list2 == null || (!list2.isEmpty())) {
            z2 = false;
        }
        if (!z2 && (list = this.k) != null) {
            h(c(list), f, f2);
            ValueAnimator ofInt = ValueAnimator.ofInt(450, 0);
            Intrinsics.checkNotNull(ofInt);
            ofInt.addListener(new ru5(this));
            ofInt.addListener(new su5(this));
            this.h = ofInt;
            ofInt.addUpdateListener(new ou5(this, 0));
            ofInt.setDuration(450L);
            ofInt.start();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        if (r0.isRunning() == true) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
            r3 = this;
            r0 = 0
            java.lang.String r1 = "DragAnimationHelper"
            java.lang.String r2 = "stopAnim"
            com.oplus.aiunit.vision.kg8.e(r1, r2, r0)
            android.animation.ValueAnimator r0 = r3.g
            r1 = 0
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isRunning()
            r2 = 1
            if (r0 != r2) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r2 = r1
        L_0x0017:
            if (r2 == 0) goto L_0x0023
            android.animation.ValueAnimator r0 = r3.g
            if (r0 == 0) goto L_0x0020
            r0.cancel()
        L_0x0020:
            r3.b(r1)
        L_0x0023:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qu5.g():void");
    }

    public final void h(ArrayList arrayList, float f, float f2) {
        int i;
        RectF rectF;
        DragAnimationView dragAnimationView = this.l;
        dragAnimationView.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "newSourceList");
        ArrayList<Bitmap> arrayList2 = dragAnimationView.d;
        arrayList2.clear();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add((Bitmap) ((Pair) it.next()).getFirst());
        }
        arrayList2.addAll(arrayList3);
        ArrayList<RectF> d = dragAnimationView.d(f, f2);
        ArrayList<DragAnimationView.a> arrayList4 = dragAnimationView.e;
        arrayList4.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 < d.size()) {
                rectF = d.get(i2);
            } else {
                rectF = d.get(0);
            }
            RectF rectF2 = rectF;
            Intrinsics.checkNotNull(rectF2);
            DragAnimationView.a aVar = new DragAnimationView.a();
            aVar.c.set((Rect) ((Pair) arrayList.get(i2)).getSecond());
            aVar.d.set(rectF2);
            aVar.h = 0.0f;
            aVar.i = (float) dragAnimationView.getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_photo_fillet_radius);
            arrayList4.add(aVar);
        }
        ku5 ku5 = dragAnimationView.f13719a;
        if (ku5.f6473a.size() < 10) {
            i = dragAnimationView.s;
        } else {
            i = dragAnimationView.t;
        }
        dragAnimationView.l = (String.valueOf(ku5.f6473a.size()).length() * i) + (dragAnimationView.r * 2);
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 DragDropAnimationHelper.kt\ncom/oplus/gallery/business_lib/util/draganddrop/animation/DragDropAnimationHelper\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n106#3,2:139\n105#3,10:141\n98#4:151\n97#5:152\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qu5 f9169a;

        public a(qu5 qu5) {
            this.f9169a = qu5;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x003e, code lost:
            if (r6.isRunning() == true) goto L_0x0042;
         */
        @Override // android.animation.Animator.AnimatorListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onAnimationEnd(android.animation.Animator r6) {
            /*
                r5 = this;
                com.oplus.aiunit.vision.qu5 r5 = r5.f9169a
                r5.getClass()
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r0 = "startTogetherAnim complete,progress="
                r6.<init>(r0)
                com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView r0 = r5.l
                float r1 = r0.getProgress()
                r6.append(r1)
                java.lang.String r1 = ",dragLocationX="
                r6.append(r1)
                float r1 = r5.i
                r6.append(r1)
                java.lang.String r1 = ",dragLocationY="
                r6.append(r1)
                float r1 = r5.j
                r6.append(r1)
                java.lang.String r6 = r6.toString()
                java.lang.String r1 = "DragAnimationHelper"
                r2 = 0
                com.oplus.aiunit.vision.kg8.e(r1, r6, r2)
                android.animation.ValueAnimator r6 = r5.h
                r3 = 0
                if (r6 == 0) goto L_0x0041
                boolean r6 = r6.isRunning()
                r4 = 1
                if (r6 != r4) goto L_0x0041
                goto L_0x0042
            L_0x0041:
                r4 = r3
            L_0x0042:
                if (r4 != 0) goto L_0x004d
                java.lang.String r6 = "startTogetherAnim animationComplete"
                com.oplus.aiunit.vision.kg8.e(r1, r6, r2)
                r5.b(r3)
            L_0x004d:
                r0.f()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qu5.a.onAnimationEnd(android.animation.Animator):void");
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
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 DragDropAnimationHelper.kt\ncom/oplus/gallery/business_lib/util/draganddrop/animation/DragDropAnimationHelper\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n116#5,4:141\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qu5 f9170a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;

        public b(qu5 qu5, float f, float f2) {
            this.f9170a = qu5;
            this.b = f;
            this.c = f2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            float f = this.b;
            float f2 = this.c;
            qu5 qu5 = this.f9170a;
            qu5.d(f, f2);
            qu5.a(qu5);
            qu5.l.f();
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
