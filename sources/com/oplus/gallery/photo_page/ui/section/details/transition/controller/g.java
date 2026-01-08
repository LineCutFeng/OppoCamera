package com.oplus.gallery.photo_page.ui.section.details.transition.controller;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.a;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PositionController.kt */
/* loaded from: classes9.dex */
public final class g extends Lambda implements Function0<COUISpringAnimation> {
    final /* synthetic */ a.b this$0;

    /* compiled from: PositionController.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[springExpandAnim] internal canceled end. ignore";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(a.b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$0(a.b bVar, COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        Function1<Float, Unit> function1 = bVar.f14363a;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1(a.b bVar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        if (z) {
            kg8.c("PositionValueAnimation", 3, a.INSTANCE);
            return;
        }
        Function0<Unit> function0 = bVar.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final COUISpringAnimation invoke() {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        a.b bVar = this.this$0;
        cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.4f));
        cOUISpringAnimation.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.mkh
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                g.invoke$lambda$2$lambda$0(a.b.this, cOUIDynamicAnimation, f, f2);
            }
        });
        cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.nkh
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                g.invoke$lambda$2$lambda$1(a.b.this, cOUIDynamicAnimation, z, f, f2);
            }
        });
        return cOUISpringAnimation;
    }
}
