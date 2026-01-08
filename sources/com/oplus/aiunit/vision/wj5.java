package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.aiunit.vision.dk5;
import com.oplus.channel.client.utils.Constants;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DirectionAnimationDriver.kt */
@SourceDebugExtension({"SMAP\nDirectionAnimationDriver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DirectionAnimationDriver.kt\ncom/oplus/gallery/foundation/ui/systembar/toolbar/DirectionAnimationDriver\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n95#2,14:138\n1855#3,2:152\n*S KotlinDebug\n*F\n+ 1 DirectionAnimationDriver.kt\ncom/oplus/gallery/foundation/ui/systembar/toolbar/DirectionAnimationDriver\n*L\n79#1:138,14\n99#1:152,2\n*E\n"})
/* loaded from: classes9.dex */
public class wj5 implements gja {
    public static final float[] f = {-1.398f, 41.388f, -237.747f, 840.233f, -2010.859f, 3245.998f, -3446.339f, 2294.411f, -865.54f, 140.822f};

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f11715a = LazyKt.lazy(a.INSTANCE);
    public final LinkedHashSet b = new LinkedHashSet();
    public ll2 c;
    public xj5 d;
    public boolean e;

    /* compiled from: DirectionAnimationDriver.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ValueAnimator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ValueAnimator invoke() {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setInterpolator(new ghh(wj5.f));
            ofFloat.setDuration(300L);
            return ofFloat;
        }
    }

    @Override // com.oplus.aiunit.vision.gja
    public final void a(Function1<? super a7i<Boolean>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.b.remove(function1);
    }

    @Override // com.oplus.aiunit.vision.gja
    public final void b(dk5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        this.b.add(aVar);
    }

    public final void c() {
        e().cancel();
    }

    public final void d() {
        this.b.clear();
    }

    public final ValueAnimator e() {
        Object value = this.f11715a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final void f(float f2, boolean z) {
        a7i a7i = new a7i(Boolean.valueOf(z), f2);
        for (Function1 function1 : this.b) {
            function1.invoke(a7i);
        }
    }

    public void g(boolean z, boolean z2) {
        this.e = z;
        if (e().isRunning()) {
            e().cancel();
        }
        if (!z2) {
            f(1.0f, z);
        } else if (!e().isRunning()) {
            if (this.c == null) {
                this.c = new ll2(this, 3);
                e().addUpdateListener(this.c);
            }
            if (this.d == null) {
                ValueAnimator e = e();
                xj5 xj5 = new xj5(this);
                e.addListener(xj5);
                this.d = xj5;
            }
            e().start();
        }
    }
}
