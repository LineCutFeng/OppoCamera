package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.p8b;
import com.oplus.gallery.basebiz.transition.PhotoBackgroundDrawable;
import com.oplus.gallery.basebiz.transition.TransitionAnimStrategy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPageTransition.kt */
@SourceDebugExtension({"SMAP\nPhotoPageTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageTransition.kt\ncom/oplus/gallery/basebiz/transition/BackgroundColorTransition\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,676:1\n37#2,2:677\n*S KotlinDebug\n*F\n+ 1 PhotoPageTransition.kt\ncom/oplus/gallery/basebiz/transition/BackgroundColorTransition\n*L\n623#1:677,2\n*E\n"})
/* loaded from: classes8.dex */
public final class pj1 implements com.oplus.gallery.basebiz.transition.c<Color> {

    /* renamed from: a  reason: collision with root package name */
    public final View f8522a;
    public final TransitionAnimStrategy b;
    public final ek4 c = new ek4();
    public final p8b<Color> d;

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8523a;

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
            f8523a = iArr;
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Color, Unit> {
        final /* synthetic */ pj1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(pj1 pj1) {
            super(1);
            this.this$0 = pj1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Color color) {
            invoke(color);
            return Unit.INSTANCE;
        }

        public final void invoke(Color color) {
            Intrinsics.checkNotNullParameter(color, "color");
            Drawable background = this.this$0.f8522a.getBackground();
            if (background instanceof PhotoBackgroundDrawable) {
                PhotoBackgroundDrawable photoBackgroundDrawable = (PhotoBackgroundDrawable) background;
                photoBackgroundDrawable.setForegroundColor(color.toArgb());
                photoBackgroundDrawable.setForegroundAlpha(color.alpha());
                background.invalidateSelf();
                return;
            }
            View view = this.this$0.f8522a;
            PhotoBackgroundDrawable photoBackgroundDrawable2 = new PhotoBackgroundDrawable();
            photoBackgroundDrawable2.setForegroundColor(color.toArgb());
            photoBackgroundDrawable2.setForegroundAlpha(color.alpha());
            view.setBackground(photoBackgroundDrawable2);
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<Color, Float, Unit> {
        final /* synthetic */ pj1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(pj1 pj1) {
            super(2);
            this.this$0 = pj1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Color color, Float f) {
            invoke(color, f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Color color, float f) {
            Intrinsics.checkNotNullParameter(color, "color");
            Drawable background = this.this$0.f8522a.getBackground();
            PhotoBackgroundDrawable photoBackgroundDrawable = background instanceof PhotoBackgroundDrawable ? (PhotoBackgroundDrawable) background : null;
            if (photoBackgroundDrawable != null) {
                photoBackgroundDrawable.setForegroundAlpha(color.alpha());
            }
        }
    }

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function0<Unit> $onStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0<Unit> function0) {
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

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ PhotoBackgroundDrawable $backgroundDrawable;
        final /* synthetic */ Color $endColor;
        final /* synthetic */ Function0<Unit> $onEnd;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoBackgroundDrawable photoBackgroundDrawable, Color color, Function0<Unit> function0) {
            super(1);
            this.$backgroundDrawable = photoBackgroundDrawable;
            this.$endColor = color;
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
            this.$backgroundDrawable.setForegroundAlpha(this.$endColor.alpha());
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

    public pj1(View view, TransitionAnimStrategy transitionAnimStrategy) {
        p8b<Color> p8b;
        Intrinsics.checkNotNullParameter(view, "pageContainer");
        Intrinsics.checkNotNullParameter(transitionAnimStrategy, "animStrategy");
        this.f8522a = view;
        this.b = transitionAnimStrategy;
        int i = a.f8523a[transitionAnimStrategy.ordinal()];
        if (i == 1) {
            p8b = new xj4(new b(this));
        } else if (i == 2) {
            Color valueOf = Color.valueOf(0);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            p8b = new dri<>(view, valueOf, "photo.colorAnim", new c(this));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.d = p8b;
    }

    @Override // com.oplus.gallery.basebiz.transition.c
    public final void a(xx0<Color> xx0, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        boolean z;
        Intrinsics.checkNotNullParameter(xx0, "transition");
        Intrinsics.checkNotNullParameter(function0, "onStart");
        Intrinsics.checkNotNullParameter(function02, "onEnd");
        Intrinsics.checkNotNullParameter(function03, "onCancel");
        Intrinsics.checkNotNullParameter(function04, "onUpdate");
        if (xx0.f12306a != 0) {
            boolean z2 = true;
            Color[] colorArr = xx0.c;
            if (colorArr != null) {
                if (colorArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    z2 = false;
                }
            }
            if (!z2) {
                this.d.b(xx0, this.c, new d(function0), new e(b((Color) ArraysKt.first(colorArr)), (Color) ArraysKt.last(colorArr), function02), new f(function03), new g(function04));
                return;
            }
        }
        function0.invoke();
        function02.invoke();
    }

    public final PhotoBackgroundDrawable b(Color color) {
        View view = this.f8522a;
        if (!(view.getBackground() instanceof PhotoBackgroundDrawable)) {
            view.setBackground(new PhotoBackgroundDrawable(ViewCompat.MEASURED_STATE_MASK, 0.0f, 2, null));
        }
        Drawable background = view.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.oplus.gallery.basebiz.transition.PhotoBackgroundDrawable");
        PhotoBackgroundDrawable photoBackgroundDrawable = (PhotoBackgroundDrawable) background;
        photoBackgroundDrawable.setAnimStrategy(this.b);
        float alpha = color.alpha();
        if (this.d instanceof dri) {
            photoBackgroundDrawable.setForegroundAlpha(alpha);
        }
        return photoBackgroundDrawable;
    }

    public final void c(long j, long j2, Interpolator interpolator, Object obj, Function0 function0, Function0 function02) {
        Color color = (Color) obj;
        Intrinsics.checkNotNullParameter(color, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(function0, "onStart");
        Intrinsics.checkNotNullParameter(function02, "onEnd");
        xx0 xx0 = new xx0(j, j2, CollectionsKt.listOf((Object[]) new Color[]{this.d.a(), color}).toArray(new Color[0]), null, interpolator, null, null, 0.0f, 0.0f, 0, 1000);
        T[] tArr = xx0.c;
        p8b.a.a(this.d, xx0, this.c, new qj1(function0), new rj1(this, b((Color) ArraysKt.first(tArr)), (Color) ArraysKt.last(tArr), function02), null, 48);
    }
}
