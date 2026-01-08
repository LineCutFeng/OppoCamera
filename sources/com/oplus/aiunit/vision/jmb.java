package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import androidx.core.math.MathUtils;
import kotlin.ranges.RangesKt;

/* compiled from: TileDrawable.kt */
@VisibleForTesting(otherwise = 2)
/* loaded from: classes10.dex */
public final class jmb {

    /* renamed from: a  reason: collision with root package name */
    public float f5956a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final int f;
    public final int g;
    public int h;

    public jmb() {
        this(0, 0, 0, 127);
    }

    public final void a(int i, int i2, int i3, boolean z, boolean z2) {
        int i4;
        boolean z3;
        float f = this.f5956a;
        int i5 = 0;
        while (i5 < 31 && ((float) (1 << i5)) <= f) {
            i5++;
        }
        int clamp = MathUtils.clamp(i5 - 1, 0, this.h);
        if (clamp > 1 && z2) {
            clamp--;
        }
        this.b = clamp;
        int i6 = this.f;
        if (i6 > 0 && (i4 = this.g) > 0 && z && i2 > 0 && i3 > 0) {
            while (true) {
                float coerceAtLeast = (float) RangesKt.coerceAtLeast(i4 << this.b, 0);
                if (coerceAtLeast > 0.0f && ((float) Math.ceil((double) (((float) i2) / coerceAtLeast))) * ((float) Math.ceil((double) (((float) i3) / coerceAtLeast))) > ((float) i6)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    break;
                }
                this.b++;
            }
        }
        this.c = Math.max(this.b - i, 0);
        this.d = Math.min(this.b + i, this.h);
        this.c = Math.min(this.b, this.c);
        this.d = Math.max(this.b, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jmb)) {
            return false;
        }
        jmb jmb = (jmb) obj;
        if (Float.compare(this.f5956a, jmb.f5956a) == 0 && this.b == jmb.b && this.c == jmb.c && this.d == jmb.d && this.e == jmb.e && this.f == jmb.f && this.g == jmb.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Float.hashCode(this.f5956a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LevelInfo(scale=");
        sb.append(this.f5956a);
        sb.append(", currentLevel=");
        sb.append(this.b);
        sb.append(", fromLevel=");
        sb.append(this.c);
        sb.append(", endLevel=");
        sb.append(this.d);
        sb.append(", levelCountLimit=");
        sb.append(this.e);
        sb.append(", tileMaxCount=");
        sb.append(this.f);
        sb.append(", tileSize=");
        return kj1.a(sb, this.g, ')');
    }

    public jmb(int i, int i2, int i3, int i4) {
        float f = (i4 & 1) != 0 ? 1.0f : 0.0f;
        int i5 = (i4 & 8) != 0 ? -1 : 0;
        i = (i4 & 16) != 0 ? Integer.MAX_VALUE : i;
        i2 = (i4 & 32) != 0 ? 0 : i2;
        i3 = (i4 & 64) != 0 ? 0 : i3;
        this.f5956a = f;
        this.b = 0;
        this.c = 0;
        this.d = i5;
        this.e = i;
        this.f = i2;
        this.g = i3;
    }
}
