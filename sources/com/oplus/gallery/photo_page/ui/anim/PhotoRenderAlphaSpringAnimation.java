package com.oplus.gallery.photo_page.ui.anim;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.WorkerThread;
import androidx.core.view.ViewGroupKt;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUIRtAnimationImpl;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.k6f;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ptg;
import com.oplus.aiunit.vision.qtg;
import com.oplus.aiunit.vision.rtg;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import com.oplus.gallery.photo_page.ui.anim.PhotoRenderAlphaSpringAnimation;
import com.oplus.view.OplusRenderNodeAnimator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoRenderAlphaSpringAnimation.kt */
@SourceDebugExtension({"SMAP\nPhotoRenderAlphaSpringAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoRenderAlphaSpringAnimation.kt\ncom/oplus/gallery/photo_page/ui/anim/PhotoRenderAlphaSpringAnimation\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,357:1\n1313#2,2:358\n*S KotlinDebug\n*F\n+ 1 PhotoRenderAlphaSpringAnimation.kt\ncom/oplus/gallery/photo_page/ui/anim/PhotoRenderAlphaSpringAnimation\n*L\n286#1:358,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoRenderAlphaSpringAnimation extends k6f {
    public final View b;
    public final Lazy c = LazyKt.lazy(f.INSTANCE);
    public COUISpringAnimation d;
    public Animator e;
    public Boolean f;
    public COUIDynamicAnimation.OnAnimationEndListener g;
    public COUIDynamicAnimation.OnAnimationUpdateListener h;
    public volatile float i;
    public volatile boolean j;

    /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
    /* loaded from: classes9.dex */
    public interface ICustomAlphaSetterView {

        /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/anim/PhotoRenderAlphaSpringAnimation$ICustomAlphaSetterView$AlphaSetStrategy;", "", "(Ljava/lang/String;I)V", "DEFAULT", "PROPAGATE_TO_CHILDREN", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes9.dex */
        public static final class AlphaSetStrategy extends Enum<AlphaSetStrategy> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ AlphaSetStrategy[] $VALUES;
            public static final AlphaSetStrategy DEFAULT = new AlphaSetStrategy("DEFAULT", 0);
            public static final AlphaSetStrategy PROPAGATE_TO_CHILDREN = new AlphaSetStrategy("PROPAGATE_TO_CHILDREN", 1);

            private static final /* synthetic */ AlphaSetStrategy[] $values() {
                return new AlphaSetStrategy[]{DEFAULT, PROPAGATE_TO_CHILDREN};
            }

            static {
                AlphaSetStrategy[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private AlphaSetStrategy(String str, int i) {
            }

            public static EnumEntries<AlphaSetStrategy> getEntries() {
                return $ENTRIES;
            }

            public static AlphaSetStrategy valueOf(String str) {
                return (AlphaSetStrategy) Enum.valueOf(AlphaSetStrategy.class, str);
            }

            public static AlphaSetStrategy[] values() {
                return (AlphaSetStrategy[]) $VALUES.clone();
            }
        }

        AlphaSetStrategy getStrategy();
    }

    /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14312a;

        static {
            int[] iArr = new int[ICustomAlphaSetterView.AlphaSetStrategy.values().length];
            try {
                iArr[ICustomAlphaSetterView.AlphaSetStrategy.PROPAGATE_TO_CHILDREN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14312a = iArr;
        }
    }

    /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoRenderAlphaSpringAnimation this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoRenderAlphaSpringAnimation photoRenderAlphaSpringAnimation) {
            super(0);
            this.this$0 = photoRenderAlphaSpringAnimation;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[animateToTarget] skip same anim. anim will not run. currentTargetShow=" + this.this$0.f;
        }
    }

    /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $canceled;
        final /* synthetic */ Function1<Boolean, Unit> $onEnd;
        final /* synthetic */ PhotoRenderAlphaSpringAnimation this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoRenderAlphaSpringAnimation photoRenderAlphaSpringAnimation, Function1<? super Boolean, Unit> function1, boolean z) {
            super(0);
            this.this$0 = photoRenderAlphaSpringAnimation;
            this.$onEnd = function1;
            this.$canceled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoRenderAlphaSpringAnimation photoRenderAlphaSpringAnimation = this.this$0;
            photoRenderAlphaSpringAnimation.b.setAlpha(photoRenderAlphaSpringAnimation.i);
            PhotoRenderAlphaSpringAnimation photoRenderAlphaSpringAnimation2 = this.this$0;
            photoRenderAlphaSpringAnimation2.d = null;
            photoRenderAlphaSpringAnimation2.e = null;
            photoRenderAlphaSpringAnimation2.f = null;
            Function1<Boolean, Unit> function1 = this.$onEnd;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(this.$canceled));
            }
        }
    }

    /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ float $alpha;
        final /* synthetic */ COUIDynamicAnimation $animation;
        final /* synthetic */ Function2<COUISpringAnimation, Float, Unit> $onUpdate;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation, ? super java.lang.Float, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function2<? super COUISpringAnimation, ? super Float, Unit> function2, COUIDynamicAnimation cOUIDynamicAnimation, float f) {
            super(0);
            this.$onUpdate = function2;
            this.$animation = cOUIDynamicAnimation;
            this.$alpha = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function2<COUISpringAnimation, Float, Unit> function2 = this.$onUpdate;
            if (function2 != null) {
                COUIDynamicAnimation cOUIDynamicAnimation = this.$animation;
                function2.invoke(cOUIDynamicAnimation instanceof COUISpringAnimation ? (COUISpringAnimation) cOUIDynamicAnimation : null, Float.valueOf(this.$alpha));
            }
        }
    }

    /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancel] not callback onEndListener although anim already canceled? try to call it.";
        }
    }

    /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(h01.a());
        }
    }

    /* compiled from: PhotoRenderAlphaSpringAnimation.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hide] WRONG! render spring is not supported! your anim will not run. check your code.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoRenderAlphaSpringAnimation(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
    }

    @WorkerThread
    public static void k(float f2, View view) {
        ICustomAlphaSetterView.AlphaSetStrategy alphaSetStrategy;
        ViewGroup viewGroup;
        if (view instanceof ICustomAlphaSetterView) {
            alphaSetStrategy = ((ICustomAlphaSetterView) view).getStrategy();
        } else {
            alphaSetStrategy = ICustomAlphaSetterView.AlphaSetStrategy.DEFAULT;
        }
        if (a.f14312a[alphaSetStrategy.ordinal()] == 1) {
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                for (View view2 : ViewGroupKt.getChildren(viewGroup)) {
                    k(f2, view2);
                }
                return;
            }
            return;
        }
        OplusAsyncAnimatorUtils.setAlpha(view, f2);
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final void a() {
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener;
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
        }
        COUISpringAnimation cOUISpringAnimation = this.d;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        if (!this.j) {
            kg8.H("PhotoRenderAlphaSpringAnimation", 3, e.INSTANCE);
            COUISpringAnimation cOUISpringAnimation2 = this.d;
            if (cOUISpringAnimation2 != null && (onAnimationEndListener = this.g) != null) {
                onAnimationEndListener.onAnimationEnd(cOUISpringAnimation2, true, 0.0f, 0.0f);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final void b(float f2, float f3, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Function2<? super COUISpringAnimation, ? super Float, Unit> function2) {
        if (!((Boolean) this.c.getValue()).booleanValue()) {
            kg8.s("PhotoRenderAlphaSpringAnimation", 3, null, g.INSTANCE, 4);
            if (function0 != null) {
                function0.invoke();
            }
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        i(false, 0.0f, f2, f3, function0, function1, function2);
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final boolean d() {
        boolean z;
        boolean z2;
        Animator animator = this.e;
        if (animator == null || !animator.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            COUISpringAnimation cOUISpringAnimation = this.d;
            if (cOUISpringAnimation == null || !cOUISpringAnimation.isRunning()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final boolean e() {
        if (!d() || !Intrinsics.areEqual(this.f, Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final boolean f() {
        if (!d() || !Intrinsics.areEqual(this.f, Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final void g(float f2, float f3, float f4, Function0 function0, Function1 function1, Function2 function2) {
        if (!((Boolean) this.c.getValue()).booleanValue()) {
            kg8.s("PhotoRenderAlphaSpringAnimation", 3, null, rtg.INSTANCE, 4);
            if (function0 != null) {
                function0.invoke();
            }
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        i(true, f4, f2, f3, function0, function1, function2);
    }

    public final void i(boolean z, float f2, float f3, float f4, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Function2<? super COUISpringAnimation, ? super Float, Unit> function2) {
        if (Intrinsics.areEqual(Boolean.valueOf(z), this.f)) {
            kg8.c("PhotoRenderAlphaSpringAnimation", 3, new b(this));
            return;
        }
        ptg ptg = new COUIDynamicAnimation.OnAnimationEndListener(function1) { // from class: com.oplus.aiunit.vision.ptg
            public final /* synthetic */ Function1 b;

            {
                this.b = r2;
            }

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f5, float f6) {
                PhotoRenderAlphaSpringAnimation photoRenderAlphaSpringAnimation = PhotoRenderAlphaSpringAnimation.this;
                Function1 function12 = this.b;
                Intrinsics.checkNotNullParameter(photoRenderAlphaSpringAnimation, "this$0");
                photoRenderAlphaSpringAnimation.j = true;
                fw4.d(new PhotoRenderAlphaSpringAnimation.c(photoRenderAlphaSpringAnimation, function12, z2));
            }
        };
        qtg qtg = new COUIDynamicAnimation.OnAnimationUpdateListener(function2) { // from class: com.oplus.aiunit.vision.qtg
            public final /* synthetic */ Function2 b;

            {
                this.b = r2;
            }

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f5, float f6) {
                PhotoRenderAlphaSpringAnimation photoRenderAlphaSpringAnimation = PhotoRenderAlphaSpringAnimation.this;
                Function2 function22 = this.b;
                Intrinsics.checkNotNullParameter(photoRenderAlphaSpringAnimation, "this$0");
                photoRenderAlphaSpringAnimation.i = f5;
                PhotoRenderAlphaSpringAnimation.k(f5, photoRenderAlphaSpringAnimation.b);
                fw4.d(new PhotoRenderAlphaSpringAnimation.d(function22, cOUIDynamicAnimation, f5));
            }
        };
        if (this.e == null || !d()) {
            COUISpringAnimation cOUISpringAnimation = this.d;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.removeEndListener(this.g);
                cOUISpringAnimation.cancel();
                cOUISpringAnimation.removeUpdateListener(this.h);
            }
            this.d = null;
            this.e = null;
            j(f2, f3, f4, ptg, qtg);
            Animator animator = this.e;
            if (animator != null) {
                animator.start();
            }
        } else {
            COUISpringAnimation cOUISpringAnimation2 = this.d;
            if (cOUISpringAnimation2 != null) {
                cOUISpringAnimation2.removeEndListener(this.g);
                cOUISpringAnimation2.cancel();
                cOUISpringAnimation2.removeUpdateListener(this.h);
                cOUISpringAnimation2.addEndListener(ptg);
                cOUISpringAnimation2.addUpdateListener(qtg);
                this.j = false;
                this.g = ptg;
                this.h = qtg;
            }
            OplusRenderNodeAnimator.animateToFinalPosition(this.e, f2);
        }
        this.f = Boolean.valueOf(z);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void j(float f2, float f3, float f4, ptg ptg, qtg qtg) {
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(f3);
        cOUISpringForce.setResponse(f4);
        cOUISpringForce.setFinalPosition(f2);
        COUISpringAnimation spring = new COUISpringAnimation(new FloatValueHolder()).setSpring(cOUISpringForce);
        spring.setMinimumVisibleChange(0.00390625f);
        spring.setStartValue(this.b.getAlpha());
        spring.addEndListener(ptg);
        spring.addUpdateListener(qtg);
        this.j = false;
        this.g = ptg;
        this.h = qtg;
        Animator createRtAnimator = OplusRenderNodeAnimator.createRtAnimator(new COUIRtAnimationImpl(spring), this.b);
        this.d = spring;
        this.e = createRtAnimator;
    }
}
