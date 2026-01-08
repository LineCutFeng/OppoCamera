package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import com.oplus.aiunit.vision.p8b;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorImageTransition.kt */
@SourceDebugExtension({"SMAP\nEditorImageTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorImageTransition.kt\ncom/oplus/gallery/photoeditor/widget/animation/EditorImageTransition\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,233:1\n37#2,2:234\n37#2,2:240\n11065#3:236\n11400#3,3:237\n*S KotlinDebug\n*F\n+ 1 EditorImageTransition.kt\ncom/oplus/gallery/photoeditor/widget/animation/EditorImageTransition\n*L\n111#1:234,2\n146#1:240,2\n138#1:236\n138#1:237,3\n*E\n"})
/* loaded from: classes10.dex */
public final class hk6 {

    /* renamed from: a  reason: collision with root package name */
    public final ClipBoundTransitionView f5119a;
    public final Rect b;
    public Function1<? super Float, Unit> c;
    public mc3 d;
    public final vii e = new vii(new c(this));
    public final yii f = new yii();

    /* compiled from: EditorImageTransition.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(1);
            this.$onStart = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
            invoke(animator);
            return Unit.INSTANCE;
        }

        public final void invoke(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "it");
            this.$onStart.invoke();
        }
    }

    /* compiled from: EditorImageTransition.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onEnd;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0) {
            super(1);
            this.$onEnd = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
            invoke(animator);
            return Unit.INSTANCE;
        }

        public final void invoke(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "it");
            this.$onEnd.invoke();
        }
    }

    /* compiled from: EditorImageTransition.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function2<Rect, Float, Unit> {
        final /* synthetic */ hk6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(hk6 hk6) {
            super(2);
            this.this$0 = hk6;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Rect rect, Float f) {
            invoke(rect, f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Rect rect, float f) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            this.this$0.f5119a.setDestinationBound(rect);
            mc3 mc3 = this.this$0.d;
            if (mc3 != null) {
                Intrinsics.checkNotNullParameter(rect, "rect");
                mc3.c.set(rect);
                Iterator<ypa> it = mc3.b.iterator();
                while (it.hasNext()) {
                    it.next().onUpdate();
                }
            }
            Function1<? super Float, Unit> function1 = this.this$0.c;
            if (function1 != null) {
                function1.invoke(Float.valueOf(f));
            }
        }
    }

    /* compiled from: EditorImageTransition.kt */
    /* loaded from: classes10.dex */
    public static final class d {
        public static Rect a(int i, int i2, Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "limitRect");
            if (i <= 0 || i2 <= 0) {
                return rect;
            }
            float f = (float) i;
            float f2 = (float) i2;
            float j = oya.j(f, f2, (float) rect.width(), (float) rect.height(), 2);
            float f3 = (float) 2;
            float f4 = (f * j) / f3;
            float f5 = (f2 * j) / f3;
            Rect rect2 = new Rect((int) (((float) rect.centerX()) - f4), (int) (((float) rect.centerY()) - f5), (int) (((float) rect.centerX()) + f4), (int) (((float) rect.centerY()) + f5));
            kg8.e("PreviewTransition", "[calculationBySizeAndLimit] rect: " + rect2, null);
            return rect2;
        }
    }

    public hk6(ClipBoundTransitionView clipBoundTransitionView, Rect rect) {
        Intrinsics.checkNotNullParameter(clipBoundTransitionView, "transitionView");
        Intrinsics.checkNotNullParameter(rect, "constraintRect");
        this.f5119a = clipBoundTransitionView;
        this.b = rect;
    }

    public final void a(xx0<Rect> xx0, Function0<Unit> function0, Function0<Unit> function02) {
        int i;
        int i2;
        xx0<Rect> xx02 = xx0;
        Intrinsics.checkNotNullParameter(xx02, "transition");
        Intrinsics.checkNotNullParameter(function0, "onStart");
        Intrinsics.checkNotNullParameter(function02, "onEnd");
        long j = xx02.f12306a;
        if (j == 0) {
            function0.invoke();
            function02.invoke();
            return;
        }
        vii vii = this.e;
        long j2 = xx02.b;
        Interpolator interpolator = xx02.e;
        Rect[] rectArr = xx02.c;
        ArrayList arrayList = new ArrayList(rectArr.length);
        int length = rectArr.length;
        int i3 = 0;
        while (i3 < length) {
            Rect rect = rectArr[i3];
            if (rect.isEmpty()) {
                Drawable drawable = xx02.g;
                if (drawable != null) {
                    i = drawable.getIntrinsicWidth();
                } else {
                    i = 0;
                }
                if (drawable != null) {
                    i2 = drawable.getIntrinsicHeight();
                } else {
                    i2 = 0;
                }
                rect = d.a(i, i2, this.b);
            }
            arrayList.add(rect);
            i3++;
            xx02 = xx0;
        }
        p8b.a.a(vii, new xx0(j, j2, (Rect[]) arrayList.toArray(new Rect[0]), null, interpolator, null, null, 0.0f, 0.0f, 0, 1000), this.f, new a(function0), new b(function02), null, 48);
    }
}
