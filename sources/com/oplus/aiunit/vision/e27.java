package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PanoramicSegmentationStack.kt */
/* loaded from: classes10.dex */
public final class e27 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3517a;
    public final zqj b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final boolean j;

    public e27(String str, zqj zqj, int i, int i2, boolean z, boolean z2, boolean z3, int i3, int i4, boolean z4) {
        this.f3517a = str;
        this.b = zqj;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = i3;
        this.i = i4;
        this.j = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e27)) {
            return false;
        }
        e27 e27 = (e27) obj;
        if (Intrinsics.areEqual(this.f3517a, e27.f3517a) && Intrinsics.areEqual(this.b, e27.b) && this.c == e27.c && this.d == e27.d && this.e == e27.e && this.f == e27.f && this.g == e27.g && this.h == e27.h && this.i == e27.i && this.j == e27.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f3517a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        zqj zqj = this.b;
        if (zqj != null) {
            i2 = zqj.hashCode();
        }
        return Boolean.hashCode(this.j) + l65.a(this.i, l65.a(this.h, rd5.a(this.g, rd5.a(this.f, rd5.a(this.e, l65.a(this.d, l65.a(this.c, (i3 + i2) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EliminateSaveEntry(maskBitmapPath=");
        sb.append(this.f3517a);
        sb.append(", maskMetadata=");
        sb.append(this.b);
        sb.append(", maskWidth=");
        sb.append(this.c);
        sb.append(", maskHeight=");
        sb.append(this.d);
        sb.append(", isContentSensitive=");
        sb.append(this.e);
        sb.append(", isContentDoubtful=");
        sb.append(this.f);
        sb.append(", isSizeSupport=");
        sb.append(this.g);
        sb.append(", code=");
        sb.append(this.h);
        sb.append(", specifyCode=");
        sb.append(this.i);
        sb.append(", isValid=");
        return lg2.c(sb, this.j, ')');
    }
}
