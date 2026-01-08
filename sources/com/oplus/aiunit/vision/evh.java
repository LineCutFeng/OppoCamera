package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.p8b;
import com.oplus.gallery.basebiz.transition.AnimateStyle;
import com.oplus.gallery.basebiz.transition.TransitionAnimStrategy;
import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PhotoPageTransition.kt */
@SourceDebugExtension({"SMAP\nPhotoPageTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageTransition.kt\ncom/oplus/gallery/basebiz/transition/PreviewTransition\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,676:1\n37#2,2:677\n37#2,2:683\n11065#3:679\n11400#3,3:680\n193#4,3:685\n*S KotlinDebug\n*F\n+ 1 PhotoPageTransition.kt\ncom/oplus/gallery/basebiz/transition/PreviewTransition\n*L\n336#1:677,2\n384#1:683,2\n376#1:679\n376#1:680,3\n428#1:685,3\n*E\n"})
/* loaded from: classes8.dex */
public final class evh implements com.oplus.gallery.basebiz.transition.c<Rect> {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoClipBoundTransitionView f3862a;
    public final TransitionAnimStrategy b;
    public float c;
    public float d = 1.0f;
    public final p8b<Rect> e;
    public final yii f;
    public final Rect g;
    public int h;
    public qia i;
    public float j;
    public float k;
    public Rect l;
    public volatile AnimateStyle m;
    public Integer n;
    public mc3 o;

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3863a;

        static {
            int[] iArr = new int[TransitionAnimStrategy.values().length];
            try {
                iArr[TransitionAnimStrategy.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransitionAnimStrategy.RENDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3863a = iArr;
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onStart;
        final /* synthetic */ evh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, evh evh) {
            super(1);
            this.$onStart = function0;
            this.this$0 = evh;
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
            evh.b(this.this$0);
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onEnd;
        final /* synthetic */ evh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(evh evh, Function0<Unit> function0) {
            super(1);
            this.this$0 = evh;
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
            this.this$0.e();
            this.$onEnd.invoke();
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onStart;
        final /* synthetic */ evh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0<Unit> function0, evh evh) {
            super(1);
            this.$onStart = function0;
            this.this$0 = evh;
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
            evh.b(this.this$0);
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onEnd;
        final /* synthetic */ evh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(evh evh, Function0<Unit> function0) {
            super(1);
            this.this$0 = evh;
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
            this.this$0.e();
            this.$onEnd.invoke();
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onCancel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0) {
            super(1);
            this.$onCancel = function0;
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
            this.$onCancel.invoke();
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onUpdate;

        /* compiled from: PhotoPageTransition.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> $onUpdate;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.$onUpdate = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$onUpdate.invoke();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0) {
            super(1);
            this.$onUpdate = function0;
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
            fw4.d(new a(this.$onUpdate));
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function2<Rect, Float, Unit> {
        final /* synthetic */ evh this$0;

        /* compiled from: PhotoPageTransition.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f3864a;

            static {
                int[] iArr = new int[AnimateStyle.values().length];
                try {
                    iArr[AnimateStyle.NONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnimateStyle.FADE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f3864a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(evh evh) {
            super(2);
            this.this$0 = evh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Rect rect, Float f) {
            invoke(rect, f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Rect rect, float f) {
            Rect rect2;
            Intrinsics.checkNotNullParameter(rect, "currentRect");
            evh evh = this.this$0;
            float f2 = evh.c;
            float a2 = kw5.a(evh.d, f2, f, f2);
            if (a.f3864a[evh.m.ordinal()] == 2) {
                evh evh2 = this.this$0;
                int i = 255;
                int i2 = (int) (((float) 255) * a2);
                Integer num = evh2.n;
                if (num != null) {
                    i = num.intValue();
                }
                evh2.f3862a.setImageAlpha(RangesKt.coerceAtMost(i2, i));
            }
            evh evh3 = this.this$0;
            evh3.f3862a.setDestinationCornerRadiusX(evh3.j * f);
            evh evh4 = this.this$0;
            evh4.f3862a.setDestinationCornerRadiusY(evh4.k * f);
            Drawable d = this.this$0.d();
            if (d == null || (rect2 = this.this$0.i.a(d, rect.width(), rect.height(), a2)) == null) {
                rect2 = new Rect();
            }
            this.this$0.f3862a.setSourceBound(rect2);
            this.this$0.f3862a.setDestinationBound(rect);
            long e = this.this$0.e.e();
            mc3 mc3 = this.this$0.o;
            if (mc3 != null) {
                mc3.e = e;
                Intrinsics.checkNotNullParameter(rect2, "rect");
                mc3.d.set(rect2);
                Intrinsics.checkNotNullParameter(rect, "rect");
                mc3.c.set(rect);
                Iterator<ypa> it = mc3.b.iterator();
                while (it.hasNext()) {
                    it.next().onUpdate();
                }
            }
            if (this.this$0.h > 0 && f < 1.0f) {
                float a3 = rgc.a(rect.exactCenterX(), rect.exactCenterY(), this.this$0.g.exactCenterX(), this.this$0.g.exactCenterY());
                evh evh5 = this.this$0;
                if (a3 < ((float) evh5.h)) {
                    evh5.e.c();
                    kg8.e("PreviewTransition", "[onRectProgressChanged] interrupt animation", null);
                }
            }
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$postDelayed$runnable$1\n+ 2 PhotoPageTransition.kt\ncom/oplus/gallery/basebiz/transition/PreviewTransition\n*L\n1#1,432:1\n429#2,3:433\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ evh f3865a;

        public i(evh evh) {
            this.f3865a = evh;
        }

        @Override // java.lang.Runnable
        public final void run() {
            evh evh = this.f3865a;
            evh.f3862a.resetOutlineToNone();
            evh.f3862a.resetAnimStrategy();
        }
    }

    public evh(PhotoClipBoundTransitionView photoClipBoundTransitionView, TransitionAnimStrategy transitionAnimStrategy) {
        p8b<Rect> p8b;
        Intrinsics.checkNotNullParameter(photoClipBoundTransitionView, "preview");
        Intrinsics.checkNotNullParameter(transitionAnimStrategy, "animStrategy");
        this.f3862a = photoClipBoundTransitionView;
        this.b = transitionAnimStrategy;
        h hVar = new h(this);
        int i2 = a.f3863a[transitionAnimStrategy.ordinal()];
        if (i2 == 1) {
            p8b = new vii(hVar);
        } else if (i2 == 2) {
            p8b = new dri<>(photoClipBoundTransitionView, new Rect(), "photo.positionAnim", hVar);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.e = p8b;
        this.f = new yii();
        this.g = new Rect();
        this.i = new d65();
        this.l = new Rect();
        this.m = AnimateStyle.NONE;
    }

    public static final void b(evh evh) {
        PhotoClipBoundTransitionView photoClipBoundTransitionView = evh.f3862a;
        if (photoClipBoundTransitionView.getAlpha() < 1.0f) {
            photoClipBoundTransitionView.setAlpha(1.0f);
        }
        photoClipBoundTransitionView.setAnimStrategy(evh.b);
        if (evh.e instanceof dri) {
            photoClipBoundTransitionView.setClipToOutline(true);
            photoClipBoundTransitionView.backupPivotXY();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
    @Override // com.oplus.gallery.basebiz.transition.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.xx0<android.graphics.Rect> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30) {
        /*
        // Method dump skipped, instructions count: 340
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.evh.a(com.oplus.aiunit.vision.xx0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    public final void c(long j, long j2, Interpolator interpolator, Rect rect, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(rect, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(function0, "onStart");
        Intrinsics.checkNotNullParameter(function02, "onEnd");
        p8b<Rect> p8b = this.e;
        if (p8b.a().isEmpty()) {
            this.f3862a.setAlpha(0.0f);
            p8b.f();
            function0.invoke();
            e();
            function02.invoke();
            return;
        }
        p8b.a.a(this.e, new xx0(j, j2, CollectionsKt.listOf((Object[]) new Rect[]{p8b.a(), rect}).toArray(new Rect[0]), null, interpolator, null, null, 0.0f, 0.0f, 0, 1000), this.f, new b(function0, this), new c(this, function02), null, 48);
    }

    public final Drawable d() {
        return this.f3862a.getDrawable();
    }

    public final void e() {
        if (this.e instanceof dri) {
            this.f3862a.postDelayed(new i(this), 30);
            if (this.m == AnimateStyle.FADE) {
                this.f3862a.resetViewAlpha();
            }
        }
    }

    public final void f(Drawable drawable) {
        Integer num;
        mc3 mc3;
        if (drawable != null) {
            num = Integer.valueOf(drawable.getAlpha());
        } else {
            num = null;
        }
        this.n = num;
        this.f3862a.setImageDrawable(drawable);
        if (drawable != null && (mc3 = this.o) != null) {
            Size size = new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            Intrinsics.checkNotNullParameter(size, "value");
            if (!Intrinsics.areEqual(mc3.f, size)) {
                mc3.f = size;
                Iterator<ypa> it = mc3.b.iterator();
                while (it.hasNext()) {
                    it.next().onUpdate();
                }
            }
        }
    }
}
