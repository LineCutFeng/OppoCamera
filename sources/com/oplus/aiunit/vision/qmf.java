package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDefaultAlphaSpringAnimation.kt */
@SourceDebugExtension({"SMAP\nPhotoDefaultAlphaSpringAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDefaultAlphaSpringAnimation.kt\ncom/oplus/gallery/photo_page/ui/anim/PhotoDefaultAlphaSpringAnimation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
/* loaded from: classes9.dex */
public final class qmf extends k6f {
    public final View b;
    public COUISpringAnimation c;
    public omf d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qmf(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final void a() {
        COUISpringAnimation cOUISpringAnimation = this.c;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final void b(float f, float f2, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Function2<? super COUISpringAnimation, ? super Float, Unit> function2) {
        i(0.0f, f, f2, function0, function1, function2);
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final boolean d() {
        COUISpringAnimation cOUISpringAnimation = this.c;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.isRunning()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final boolean e() {
        boolean z;
        COUISpringAnimation cOUISpringAnimation = this.c;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.isRunning()) {
            return false;
        }
        if (cOUISpringAnimation.getSpring().getFinalPosition() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final boolean f() {
        boolean z;
        COUISpringAnimation cOUISpringAnimation = this.c;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.isRunning()) {
            return false;
        }
        if (cOUISpringAnimation.getSpring().getFinalPosition() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.k6f
    public final void g(float f, float f2, float f3, Function0 function0, Function1 function1, Function2 function2) {
        i(f3, f, f2, function0, function1, function2);
    }

    public final void i(float f, float f2, float f3, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Function2<? super COUISpringAnimation, ? super Float, Unit> function2) {
        Float f4;
        COUISpringForce spring;
        COUISpringAnimation cOUISpringAnimation = this.c;
        if (cOUISpringAnimation == null || (spring = cOUISpringAnimation.getSpring()) == null) {
            f4 = null;
        } else {
            f4 = Float.valueOf(spring.getFinalPosition());
        }
        if (!Intrinsics.areEqual(f4, f)) {
            omf omf = new COUIDynamicAnimation.OnAnimationEndListener(function1) { // from class: com.oplus.aiunit.vision.omf
                public final /* synthetic */ Function1 b;

                {
                    this.b = r2;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f5, float f6) {
                    qmf qmf = qmf.this;
                    Intrinsics.checkNotNullParameter(qmf, "this$0");
                    qmf.c = null;
                    qmf.d = null;
                    Function1 function12 = this.b;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(z));
                    }
                }
            };
            pmf pmf = new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.pmf
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f5, float f6) {
                    COUISpringAnimation cOUISpringAnimation2;
                    Function2 function22 = Function2.this;
                    if (function22 != null) {
                        if (cOUIDynamicAnimation instanceof COUISpringAnimation) {
                            cOUISpringAnimation2 = (COUISpringAnimation) cOUIDynamicAnimation;
                        } else {
                            cOUISpringAnimation2 = null;
                        }
                        function22.invoke(cOUISpringAnimation2, Float.valueOf(f5));
                    }
                }
            };
            COUISpringAnimation cOUISpringAnimation2 = this.c;
            if (cOUISpringAnimation2 == null) {
                View view = this.b;
                Intrinsics.checkNotNullParameter(view, "<this>");
                COUISpringAnimation spring2 = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA).setSpring(new COUISpringForce(f).setBounce(f2).setResponse(f3));
                Intrinsics.checkNotNullExpressionValue(spring2, "setSpring(...)");
                this.c = spring2;
                if (spring2 != null) {
                    spring2.addUpdateListener(pmf);
                }
                COUISpringAnimation cOUISpringAnimation3 = this.c;
                if (cOUISpringAnimation3 != null) {
                    cOUISpringAnimation3.addEndListener(omf);
                }
                this.d = omf;
                COUISpringAnimation cOUISpringAnimation4 = this.c;
                if (cOUISpringAnimation4 != null) {
                    cOUISpringAnimation4.start();
                }
            } else {
                omf omf2 = this.d;
                if (omf2 != null) {
                    cOUISpringAnimation2.removeEndListener(omf2);
                }
                COUISpringAnimation cOUISpringAnimation5 = this.c;
                if (cOUISpringAnimation5 != null) {
                    cOUISpringAnimation5.cancel();
                }
                COUISpringAnimation cOUISpringAnimation6 = this.c;
                if (cOUISpringAnimation6 != null) {
                    cOUISpringAnimation6.addUpdateListener(pmf);
                }
                COUISpringAnimation cOUISpringAnimation7 = this.c;
                if (cOUISpringAnimation7 != null) {
                    cOUISpringAnimation7.addEndListener(omf);
                }
                this.d = omf;
                COUISpringAnimation cOUISpringAnimation8 = this.c;
                if (cOUISpringAnimation8 != null) {
                    cOUISpringAnimation8.animateToFinalPosition(f);
                }
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
