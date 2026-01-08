package com.oplus.gallery.business_lib.timeline.presentation;

import android.content.Context;
import android.view.animation.Interpolator;
import com.oplus.aiunit.vision.by0;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lr7;
import com.oplus.aiunit.vision.ym4;
import com.oplus.gallery.business_lib.R$dimen;
import com.oplus.gallery.business_lib.R$integer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineAnimationConfig.kt */
/* loaded from: classes8.dex */
public final class a {
    public static final C0677a h = C0677a.INSTANCE;

    /* renamed from: a  reason: collision with root package name */
    public final int f13652a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final Interpolator f;
    public final Interpolator g;

    /* compiled from: TimelineAnimationConfig.kt */
    /* renamed from: com.oplus.gallery.business_lib.timeline.presentation.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0677a extends Lambda implements Function1<Float, Float> {
        public static final C0677a INSTANCE = new C0677a();

        public C0677a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }

        public final Float invoke(float f) {
            return Float.valueOf(1.0f - ((float) Math.pow((double) (1.0f - f), (double) 2.5f)));
        }
    }

    /* compiled from: TimelineAnimationConfig.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        public static a a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new a(context.getResources().getInteger(R$integer.fling_velocity_min), context.getResources().getInteger(R$integer.fling_velocity_max), context.getResources().getFloat(R$dimen.fling_friction), context.getResources().getFloat(R$dimen.fling_duration_min), context.getResources().getFloat(R$dimen.fling_duration_max), new lr7(), new by0());
        }
    }

    public a(int i, int i2, float f, float f2, float f3, lr7 lr7, Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(lr7, "defaultInterpolator");
        Intrinsics.checkNotNullParameter(interpolator, "overInterpolator");
        this.f13652a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = lr7;
        this.g = interpolator;
    }

    public final boolean equals(Object obj) {
        a aVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && this.f13652a == (aVar = (a) obj).f13652a && this.b == aVar.b && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.e, aVar.e) == 0 && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, l65.a(this.b, Integer.hashCode(this.f13652a) * 31, 31), 31), 31), 31);
        return this.g.hashCode() + ((this.f.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "AnimationProgressConfig(flingVelocityMin=" + this.f13652a + ", flingVelocityMax=" + this.b + ", flingFriction=" + this.c + ", flingDurationMin=" + this.d + ", flingDurationMax=" + this.e + ", defaultInterpolator=" + this.f + ", overInterpolator=" + this.g + ')';
    }
}
