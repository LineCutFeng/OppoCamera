package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import com.oplus.aiunit.vision.p8b;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorImageTransition.kt */
@SourceDebugExtension({"SMAP\nEditorImageTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorImageTransition.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/EditorImageTransition\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,207:1\n37#2,2:208\n37#2,2:214\n11065#3:210\n11400#3,3:211\n*S KotlinDebug\n*F\n+ 1 EditorImageTransition.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/EditorImageTransition\n*L\n84#1:208,2\n119#1:214,2\n111#1:210\n111#1:211,3\n*E\n"})
/* loaded from: classes10.dex */
public final class ik6 {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f5532a;
    public ov0 b;
    public final vii c = new vii(new c(this));
    public final yii d = new yii();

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
        final /* synthetic */ ik6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ik6 ik6) {
            super(2);
            this.this$0 = ik6;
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
            ov0 ov0 = this.this$0.b;
            if (ov0 != null) {
                ov0.a(rect, f);
            }
        }
    }

    public ik6(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "constraintRect");
        this.f5532a = rect;
    }

    public final void a(xx0<Rect> xx0, Function0<Unit> function0, Function0<Unit> function02) {
        int i;
        Rect[] rectArr;
        int i2;
        int i3;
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
        long j2 = xx02.b;
        Interpolator interpolator = xx02.e;
        Rect[] rectArr2 = xx02.c;
        ArrayList arrayList = new ArrayList(rectArr2.length);
        int length = rectArr2.length;
        int i4 = 0;
        while (i4 < length) {
            Rect rect = rectArr2[i4];
            if (rect.isEmpty()) {
                Drawable drawable = xx02.g;
                if (drawable != null) {
                    i2 = drawable.getIntrinsicWidth();
                } else {
                    i2 = 0;
                }
                if (drawable != null) {
                    i3 = drawable.getIntrinsicHeight();
                } else {
                    i3 = 0;
                }
                Rect rect2 = this.f5532a;
                Intrinsics.checkNotNullParameter(rect2, "limitRect");
                if (i2 <= 0 || i3 <= 0) {
                    rectArr = rectArr2;
                    i = length;
                    rect = rect2;
                } else {
                    float f = (float) i2;
                    float f2 = (float) i3;
                    rectArr = rectArr2;
                    i = length;
                    float j3 = oya.j(f, f2, (float) rect2.width(), (float) rect2.height(), 2);
                    float f3 = (float) 2;
                    float f4 = (f * j3) / f3;
                    float f5 = (f2 * j3) / f3;
                    Rect rect3 = new Rect((int) (((float) rect2.centerX()) - f4), (int) (((float) rect2.centerY()) - f5), (int) (((float) rect2.centerX()) + f4), (int) (((float) rect2.centerY()) + f5));
                    kg8.e("PreviewTransition", "[calculationBySizeAndLimit] rect: " + rect3, null);
                    rect = rect3;
                }
            } else {
                rectArr = rectArr2;
                i = length;
            }
            arrayList.add(rect);
            i4++;
            xx02 = xx0;
            rectArr2 = rectArr;
            length = i;
        }
        p8b.a.a(this.c, new xx0(j, j2, (Rect[]) arrayList.toArray(new Rect[0]), null, interpolator, null, null, 0.0f, 0.0f, 0, 1000), this.d, new a(function0), new b(function02), null, 48);
    }
}
