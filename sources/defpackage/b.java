package defpackage;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUISpringForce.kt */
/* renamed from: b  reason: default package */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public float f358a;
    public boolean d;
    public Float f;
    public Float g;
    public Float h;
    public float b = (float) Math.sqrt((double) 1500.0f);
    public float c = 0.5f;
    public final float e = 12.5f;
    public final d i = new d();

    public b(float f) {
        this.f358a = f;
    }

    public final d a(float f, float f2, float f3) {
        Pair pair;
        boolean z = true;
        if (!this.d) {
            if (!(this.f358a == Float.MAX_VALUE)) {
                float f4 = this.c;
                if (f4 > 1.0f) {
                    float f5 = this.b;
                    float f6 = (float) 1;
                    this.f = Float.valueOf((f5 * ((float) Math.sqrt((double) ((f4 * f4) - f6)))) + ((-f4) * f5));
                    float f7 = this.c;
                    float f8 = this.b;
                    this.g = Float.valueOf(((-f7) * f8) - (f8 * ((float) Math.sqrt((double) ((f7 * f7) - f6)))));
                } else if (f4 >= 0.0f && f4 < 1.0f) {
                    this.h = Float.valueOf(this.b * ((float) Math.sqrt((double) (((float) 1) - (f4 * f4)))));
                }
                this.d = true;
            } else {
                throw new Error("Error: Final position of the spring must be set before the animation starts");
            }
        }
        double d = ((double) f3) / 1000.0d;
        float f9 = f - this.f358a;
        float f10 = this.c;
        if (f10 > 1.0f) {
            Float f11 = this.g;
            Intrinsics.checkNotNull(f11);
            Float f12 = this.g;
            Intrinsics.checkNotNull(f12);
            float floatValue = f12.floatValue();
            Float f13 = this.f;
            Intrinsics.checkNotNull(f13);
            float floatValue2 = f9 - (((f11.floatValue() * f9) - f2) / (floatValue - f13.floatValue()));
            Float f14 = this.g;
            Intrinsics.checkNotNull(f14);
            Float f15 = this.g;
            Intrinsics.checkNotNull(f15);
            float floatValue3 = f15.floatValue();
            Float f16 = this.f;
            Intrinsics.checkNotNull(f16);
            float floatValue4 = ((f14.floatValue() * f9) - f2) / (floatValue3 - f16.floatValue());
            Float f17 = this.g;
            Intrinsics.checkNotNull(f17);
            Float f18 = this.f;
            Intrinsics.checkNotNull(f18);
            Double valueOf = Double.valueOf((Math.exp(((double) f18.floatValue()) * d) * ((double) floatValue4)) + (Math.exp(((double) f17.floatValue()) * d) * ((double) floatValue2)));
            Float f19 = this.g;
            Intrinsics.checkNotNull(f19);
            Float f20 = this.g;
            Intrinsics.checkNotNull(f20);
            double exp = Math.exp(((double) f20.floatValue()) * d);
            Float f21 = this.f;
            Intrinsics.checkNotNull(f21);
            double floatValue5 = (double) (f21.floatValue() * floatValue4);
            Float f22 = this.f;
            Intrinsics.checkNotNull(f22);
            pair = TuplesKt.to(valueOf, Double.valueOf((Math.exp(((double) f22.floatValue()) * d) * floatValue5) + (exp * ((double) (f19.floatValue() * floatValue2)))));
        } else {
            if (f10 == 1.0f) {
                float f23 = this.b;
                double d2 = (double) f9;
                double d3 = (double) ((f23 * f9) + f2);
                double d4 = (d3 * d) + d2;
                Double valueOf2 = Double.valueOf(Math.exp(((double) (-f23)) * d) * d4);
                double exp2 = Math.exp(((double) (-this.b)) * d) * d4;
                double d5 = (double) (-this.b);
                pair = TuplesKt.to(valueOf2, Double.valueOf((Math.exp(d5 * d) * d3) + (exp2 * d5)));
            } else {
                Float f24 = this.h;
                Intrinsics.checkNotNull(f24);
                float floatValue6 = ((float) 1) / f24.floatValue();
                float f25 = this.c;
                float f26 = this.b;
                float f27 = ((f25 * f26 * f9) + f2) * floatValue6;
                double exp3 = Math.exp(((double) ((-f25) * f26)) * d);
                Float f28 = this.h;
                Intrinsics.checkNotNull(f28);
                Float f29 = this.h;
                Intrinsics.checkNotNull(f29);
                Double valueOf3 = Double.valueOf(((Math.sin(((double) f29.floatValue()) * d) * ((double) f27)) + (Math.cos(((double) f28.floatValue()) * d) * ((double) f9))) * exp3);
                double exp4 = Math.exp(((double) ((-this.c) * this.b)) * d);
                Float f30 = this.h;
                Intrinsics.checkNotNull(f30);
                double cos = Math.cos(((double) f30.floatValue()) * d);
                Float f31 = this.h;
                Intrinsics.checkNotNull(f31);
                double sin = (cos * ((double) (((-this.c) * this.b) * f9))) - (Math.sin(((double) f31.floatValue()) * d) * ((double) ((this.c * this.b) * f27)));
                Float f32 = this.h;
                Intrinsics.checkNotNull(f32);
                Float f33 = this.h;
                Intrinsics.checkNotNull(f33);
                double cos2 = Math.cos(((double) f33.floatValue()) * d);
                Float f34 = this.h;
                Intrinsics.checkNotNull(f34);
                Float f35 = this.h;
                Intrinsics.checkNotNull(f35);
                pair = TuplesKt.to(valueOf3, Double.valueOf((((cos2 * ((double) (f32.floatValue() * f27))) + sin) - (Math.sin(((double) f35.floatValue()) * d) * ((double) (f34.floatValue() * f9)))) * exp4));
            }
        }
        double doubleValue = ((Number) pair.component1()).doubleValue();
        double doubleValue2 = ((Number) pair.component2()).doubleValue();
        float f36 = this.f358a;
        d dVar = this.i;
        dVar.f16339a = (float) (((double) f36) + doubleValue);
        float f37 = (float) doubleValue2;
        dVar.b = f37;
        float f38 = ((float) doubleValue) + f36;
        if (Math.abs(f37) >= this.e || Math.abs(f38 - this.f358a) >= 0.2f) {
            z = false;
        }
        dVar.getClass();
        if (z) {
            dVar.f16339a = this.f358a;
            dVar.b = 0.0f;
        }
        return dVar;
    }
}
