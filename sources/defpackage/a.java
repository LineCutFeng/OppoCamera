package defpackage;

import android.animation.TimeInterpolator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: COUISpringAnimation.kt */
@SourceDebugExtension({"SMAP\nCOUISpringAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUISpringAnimation.kt\nCOUISpringAnimation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
/* renamed from: a  reason: default package */
/* loaded from: classes4.dex */
public final class a implements TimeInterpolator {

    /* renamed from: a  reason: collision with root package name */
    public b f7a;
    public float b;
    public float c;
    public float d;
    public final float e;
    public final float f;
    public float g;
    public float h;

    public a() {
        this(0);
    }

    public final void a() {
        boolean z;
        boolean z2;
        b bVar = this.f7a;
        if (bVar != null) {
            Intrinsics.checkNotNull(bVar);
            float f = bVar.f358a;
            boolean z3 = true;
            if (f <= this.f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (f >= this.e) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    b bVar2 = this.f7a;
                    Intrinsics.checkNotNull(bVar2);
                    if (bVar2.c < 0.0f) {
                        z3 = false;
                    }
                    if (z3) {
                        this.g = 0.0f;
                        this.c = 0.0f;
                        return;
                    }
                    throw new IllegalArgumentException("Damping ratio must be non-negative".toString());
                }
                throw new IllegalArgumentException("Final position of the spring cannot be less than the min value.".toString());
            }
            throw new IllegalArgumentException("Final position of the spring cannot be greater than the max value.".toString());
        }
        throw new IllegalArgumentException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.".toString());
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        boolean z;
        d dVar;
        float f2 = f - this.g;
        boolean z2 = true;
        if (this.b == Float.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            b bVar = this.f7a;
            Intrinsics.checkNotNull(bVar);
            float f3 = f2 / ((float) 2);
            d a2 = bVar.a(this.c, this.d, f3);
            b bVar2 = this.f7a;
            Intrinsics.checkNotNull(bVar2);
            bVar2.f358a = this.b;
            this.b = Float.MAX_VALUE;
            b bVar3 = this.f7a;
            Intrinsics.checkNotNull(bVar3);
            dVar = bVar3.a(a2.f16339a, a2.b, f3);
        } else {
            b bVar4 = this.f7a;
            Intrinsics.checkNotNull(bVar4);
            dVar = bVar4.a(this.c, this.d, f2);
        }
        float coerceIn = RangesKt.coerceIn(dVar.f16339a, this.e, this.f);
        this.c = coerceIn;
        float f4 = dVar.b;
        this.d = f4;
        b bVar5 = this.f7a;
        Intrinsics.checkNotNull(bVar5);
        bVar5.getClass();
        if (Math.abs(f4) >= bVar5.e || Math.abs(coerceIn - bVar5.f358a) >= 0.2f) {
            z2 = false;
        }
        if (z2) {
            b bVar6 = this.f7a;
            Intrinsics.checkNotNull(bVar6);
            this.c = bVar6.f358a;
            this.d = 0.0f;
        }
        this.g = f;
        return this.c / 100.0f;
    }

    public a(int i) {
        this.f7a = null;
        this.b = Float.MAX_VALUE;
        this.e = -3.4028235E38f;
        this.f = Float.MAX_VALUE;
    }
}
