package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.aiunit.vision.peb;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CustomAlphaDecorationAnimator.kt */
/* loaded from: classes10.dex */
public final class p05 extends d95 {
    public static final Lazy<COUISpringInterpolator> n = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<COUISpringInterpolator> o = LazyKt.lazy(a.INSTANCE);
    public static final peb p = peb.a.a(new PointF(0.18f, 0.0f));
    public static final peb q = peb.a.a(new PointF(0.68f, 1.0f));
    public boolean l = true;
    public boolean m;

    /* compiled from: CustomAlphaDecorationAnimator.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<COUISpringInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISpringInterpolator invoke() {
            return new COUISpringInterpolator(0.25d, 0.0d);
        }
    }

    /* compiled from: CustomAlphaDecorationAnimator.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<COUISpringInterpolator> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISpringInterpolator invoke() {
            return new COUISpringInterpolator(0.6d, 0.0d);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p05(is1 is1) {
        super(is1);
        Intrinsics.checkNotNullParameter(is1, "nodeDecoration");
    }

    @Override // com.oplus.aiunit.vision.wii
    public final void b(float f) {
        float f2;
        super.b(f);
        if (!this.m) {
            if (this.l) {
                f2 = ((float) 1) - o.getValue().getInterpolation(q.getInterpolation(f));
            } else {
                f2 = n.getValue().getInterpolation(p.getInterpolation(((float) 1) - f));
            }
            c(f2);
        }
    }
}
