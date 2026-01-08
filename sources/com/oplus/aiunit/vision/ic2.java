package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.ic2;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BottomTabMainPickedReplaceAnimator.kt */
@SourceDebugExtension({"SMAP\nBottomTabMainPickedReplaceAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomTabMainPickedReplaceAnimator.kt\ncom/coloros/gallery3d/app/anim/BottomTabMainPickedReplaceAnimator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,332:1\n1#2:333\n1855#3,2:334\n1855#3,2:336\n*S KotlinDebug\n*F\n+ 1 BottomTabMainPickedReplaceAnimator.kt\ncom/coloros/gallery3d/app/anim/BottomTabMainPickedReplaceAnimator\n*L\n157#1:334,2\n164#1:336,2\n*E\n"})
/* loaded from: classes5.dex */
public final class ic2 {

    /* renamed from: a  reason: collision with root package name */
    public final Handler f5440a = new Handler(Looper.getMainLooper());
    public final FloatValueHolder b;
    public final FloatValueHolder c;
    public final FloatValueHolder d;
    public final FloatValueHolder e;
    public final COUISpringAnimation f;
    public final COUISpringAnimation g;
    public final COUISpringAnimation h;
    public final COUISpringAnimation i;
    public hm7 j;
    public zb2 k;
    public boolean l;
    public List<BlurButtonWrapperView> m;
    public List<BlurButtonWrapperView> n;
    public Function0<Boolean> o;
    public a p;
    public t4a q;

    /* compiled from: BottomTabMainPickedReplaceAnimator.kt */
    /* loaded from: classes5.dex */
    public interface a {
        void a();

        void b();

        void c();

        void d();

        void onCancel();
    }

    public ic2() {
        FloatValueHolder floatValueHolder = new FloatValueHolder();
        this.b = floatValueHolder;
        FloatValueHolder floatValueHolder2 = new FloatValueHolder();
        this.c = floatValueHolder2;
        FloatValueHolder floatValueHolder3 = new FloatValueHolder();
        this.d = floatValueHolder3;
        FloatValueHolder floatValueHolder4 = new FloatValueHolder();
        this.e = floatValueHolder4;
        COUISpringAnimation b = b(floatValueHolder);
        b.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.ac2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                ic2 ic2 = ic2.this;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                ic2.c(ic2.m, f);
            }
        });
        b.addEndListener(new bc2(this, 0));
        this.f = b;
        COUISpringAnimation a2 = a(floatValueHolder2);
        a2.addUpdateListener(new cc2(this, 0));
        a2.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.dc2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                ic2 ic2 = ic2.this;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                ic2.d(ic2.m, true);
                ic2.a aVar = ic2.p;
                if (aVar != null) {
                    aVar.d();
                }
            }
        });
        this.g = a2;
        COUISpringAnimation b2 = b(floatValueHolder3);
        b2.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.ec2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                ic2 ic2 = ic2.this;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                ic2.c(ic2.n, f);
            }
        });
        b2.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.fc2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                ic2 ic2 = ic2.this;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                ic2.d(ic2.n, false);
                ic2.a aVar = ic2.p;
                if (aVar != null) {
                    aVar.b();
                }
            }
        });
        this.h = b2;
        COUISpringAnimation a3 = a(floatValueHolder4);
        a3.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.gc2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                ic2 ic2 = ic2.this;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                ic2.c(ic2.n, f);
            }
        });
        a3.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.hc2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                ic2 ic2 = ic2.this;
                Intrinsics.checkNotNullParameter(ic2, "this$0");
                ic2.d(ic2.n, true);
                ic2.a aVar = ic2.p;
                if (aVar != null) {
                    aVar.d();
                }
            }
        });
        this.i = a3;
    }

    public static COUISpringAnimation a(FloatValueHolder floatValueHolder) {
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f).setResponse(0.45f);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(floatValueHolder);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        return cOUISpringAnimation;
    }

    public static COUISpringAnimation b(FloatValueHolder floatValueHolder) {
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f).setResponse(0.3f);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(floatValueHolder);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        return cOUISpringAnimation;
    }

    public final void c(List<BlurButtonWrapperView> list, float f) {
        if (list != null) {
            for (BlurButtonWrapperView blurButtonWrapperView : list) {
                blurButtonWrapperView.a(f, this.l);
            }
        }
    }

    public final void d(List<BlurButtonWrapperView> list, boolean z) {
        if (list != null) {
            for (BlurButtonWrapperView blurButtonWrapperView : list) {
                t4a t4a = this.q;
                if (t4a != null) {
                    t4a.a(blurButtonWrapperView, z);
                }
                blurButtonWrapperView.b(z);
            }
        }
    }
}
