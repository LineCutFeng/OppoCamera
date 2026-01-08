package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class xy8 extends Lambda implements Function1<tx0, Unit> {
    final /* synthetic */ Interpolator $interpolator;
    final /* synthetic */ float $velocityX;
    final /* synthetic */ float $velocityY;
    final /* synthetic */ ky8 this$0;

    /* compiled from: GestureScrollerAnimControl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function4<Float, Float, Float, Float, Unit> {
        final /* synthetic */ Interpolator $interpolator;
        final /* synthetic */ ygc $it;
        final /* synthetic */ tx0 $this_changeTransform;
        final /* synthetic */ float $velocityX;
        final /* synthetic */ float $velocityY;
        final /* synthetic */ ky8 this$0;

        /* compiled from: GestureScrollerAnimControl.kt */
        /* renamed from: com.oplus.aiunit.vision.xy8$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0568a extends Lambda implements Function0<String> {
            final /* synthetic */ float $acceptedVelocityX;
            final /* synthetic */ float $acceptedVelocityY;
            final /* synthetic */ float $distanceX;
            final /* synthetic */ float $distanceY;
            final /* synthetic */ float $maxX;
            final /* synthetic */ float $maxY;
            final /* synthetic */ float $minX;
            final /* synthetic */ float $minY;
            final /* synthetic */ tx0 $this_changeTransform;
            final /* synthetic */ ky8 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0568a(ky8 ky8, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, tx0 tx0) {
                super(0);
                this.this$0 = ky8;
                this.$acceptedVelocityX = f;
                this.$acceptedVelocityY = f2;
                this.$distanceX = f3;
                this.$distanceY = f4;
                this.$minX = f5;
                this.$minY = f6;
                this.$maxX = f7;
                this.$maxY = f8;
                this.$this_changeTransform = tx0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[fling] current position: (" + this.this$0.t.f8127a.c + ", " + this.this$0.t.b.c + "), velocity: (" + this.$acceptedVelocityX + ", " + this.$acceptedVelocityY + "), distance: (" + this.$distanceX + ", " + this.$distanceY + "), final position: (" + this.this$0.t.f8127a.d + ", " + this.this$0.t.b.d + "), spring back area: [" + this.$minX + ", " + this.$minY + ", " + this.$maxX + ", " + this.$maxY + "]. \ncurrent pose: " + this.$this_changeTransform.h() + ", finalTransform: " + this.this$0.m;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, float f2, ky8 ky8, tx0 tx0, Interpolator interpolator, ygc ygc) {
            super(4);
            this.$velocityX = f;
            this.$velocityY = f2;
            this.this$0 = ky8;
            this.$this_changeTransform = tx0;
            this.$interpolator = interpolator;
            this.$it = ygc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
            invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x00c7  */
        /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(float r18, float r19, float r20, float r21) {
            /*
            // Method dump skipped, instructions count: 226
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xy8.a.invoke(float, float, float, float):void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xy8(ky8 ky8, float f, float f2, Interpolator interpolator) {
        super(1);
        this.this$0 = ky8;
        this.$velocityX = f;
        this.$velocityY = f2;
        this.$interpolator = interpolator;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
        invoke(tx0);
        return Unit.INSTANCE;
    }

    public final void invoke(tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "$this$changeTransform");
        ygc k = ygc.k();
        ky8 ky8 = this.this$0;
        float f = this.$velocityX;
        float f2 = this.$velocityY;
        Interpolator interpolator = this.$interpolator;
        com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar = ky8.p;
        qza qza = ky8.g;
        a aVar2 = new a(f, f2, ky8, tx0, interpolator, k);
        int i = ky8.V;
        float i2 = aVar.i() - aVar.h();
        float f3 = (float) (qza.c - qza.f9220a);
        int i3 = (i2 > f3 ? 1 : (i2 == f3 ? 0 : -1));
        float f4 = f3 - i2;
        if (i3 <= 0) {
            f4 /= 2.0f;
        }
        float coerceAtMost = RangesKt.coerceAtMost(f4, qza.a());
        float coerceAtMost2 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(coerceAtMost, 0.0f), qza.a());
        float g = aVar.g() - aVar.j();
        float f5 = (float) (qza.d - qza.b);
        int i4 = (g > f5 ? 1 : (g == f5 ? 0 : -1));
        float f6 = f5 - g;
        if (i4 <= 0) {
            f6 /= 2.0f;
        }
        float coerceAtMost3 = RangesKt.coerceAtMost(f6, qza.b());
        aVar2.invoke((a) Float.valueOf(coerceAtMost), Float.valueOf(coerceAtMost2), Float.valueOf(coerceAtMost3), Float.valueOf(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(coerceAtMost3, 0.0f), qza.b())));
    }
}
