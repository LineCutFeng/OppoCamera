package com.oplus.aiunit.vision;

/* compiled from: AILogoVM.kt */
/* loaded from: classes10.dex */
public final class ze {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12961a;
    public final int b;
    public final boolean c;
    public final float d;

    public ze() {
        this(false, 0, false, 15);
    }

    public static ze a(ze zeVar, boolean z, boolean z2, int i) {
        int i2;
        float f;
        if ((i & 1) != 0) {
            z = zeVar.f12961a;
        }
        if ((i & 2) != 0) {
            i2 = zeVar.b;
        } else {
            i2 = 0;
        }
        if ((i & 4) != 0) {
            z2 = zeVar.c;
        }
        if ((i & 8) != 0) {
            f = zeVar.d;
        } else {
            f = 0.0f;
        }
        zeVar.getClass();
        return new ze(i2, f, z, z2);
    }

    public final boolean equals(Object obj) {
        ze zeVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ze) && this.f12961a == (zeVar = (ze) obj).f12961a && this.b == zeVar.b && this.c == zeVar.c && Float.compare(this.d, zeVar.d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + rd5.a(this.c, l65.a(this.b, Boolean.hashCode(this.f12961a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AILogoState(isLogoVisible=");
        sb.append(this.f12961a);
        sb.append(", logoGravity=");
        sb.append(this.b);
        sb.append(", isGuildVisible=");
        sb.append(this.c);
        sb.append(", alpha=");
        return tue.b(sb, this.d, ')');
    }

    public ze(int i, float f, boolean z, boolean z2) {
        this.f12961a = z;
        this.b = i;
        this.c = z2;
        this.d = f;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ze(boolean r3, int r4, boolean r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r3 = r1
        L_0x0006:
            r0 = r6 & 2
            if (r0 == 0) goto L_0x000c
            r4 = 83
        L_0x000c:
            r0 = r6 & 4
            if (r0 == 0) goto L_0x0011
            r5 = r1
        L_0x0011:
            r6 = r6 & 8
            if (r6 == 0) goto L_0x0019
            r6 = 1057635697(0x3f0a3d71, float:0.54)
            goto L_0x001a
        L_0x0019:
            r6 = 0
        L_0x001a:
            r2.<init>(r4, r6, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ze.<init>(boolean, int, boolean, int):void");
    }
}
