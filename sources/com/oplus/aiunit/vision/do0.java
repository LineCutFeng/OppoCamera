package com.oplus.aiunit.vision;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlgoData.kt */
/* loaded from: classes10.dex */
public final class do0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3353a;
    public final File b;
    public final String d;
    public final File e;
    public final File f;
    public final float c = 4.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public boolean i = false;
    public boolean j = false;

    public do0(int i, File file, String str, File file2, File file3) {
        Intrinsics.checkNotNullParameter(file, "req");
        Intrinsics.checkNotNullParameter(str, "resolution");
        Intrinsics.checkNotNullParameter(file2, "rspLow");
        Intrinsics.checkNotNullParameter(file3, "rspHigh");
        this.f3353a = i;
        this.b = file;
        this.d = str;
        this.e = file2;
        this.f = file3;
    }

    public final boolean equals(Object obj) {
        do0 do0;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof do0) && this.f3353a == (do0 = (do0) obj).f3353a && Intrinsics.areEqual(this.b, do0.b) && Float.compare(this.c, do0.c) == 0 && Intrinsics.areEqual(this.d, do0.d) && Intrinsics.areEqual(this.e, do0.e) && Intrinsics.areEqual(this.f, do0.f) && Float.compare(this.g, do0.g) == 0 && Float.compare(this.h, do0.h) == 0 && this.i == do0.i && this.j == do0.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = nl.b(this.d, ym4.a(this.c, (this.b.hashCode() + (Integer.hashCode(this.f3353a) * 31)) * 31, 31), 31);
        int a2 = ym4.a(this.h, ym4.a(this.g, (this.f.hashCode() + ((this.e.hashCode() + b) * 31)) * 31, 31), 31);
        boolean z = this.i;
        int i = 1;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (a2 + i2) * 31;
        boolean z2 = this.j;
        if (!z2) {
            i = z2 ? 1 : 0;
        }
        return i5 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlgoData(sliceIndex=");
        sb.append(this.f3353a);
        sb.append(", req=");
        sb.append(this.b);
        sb.append(", multiple=");
        sb.append(this.c);
        sb.append(", resolution=");
        sb.append(this.d);
        sb.append(", rspLow=");
        sb.append(this.e);
        sb.append(", rspHigh=");
        sb.append(this.f);
        sb.append(", uploadProgress=");
        sb.append(this.g);
        sb.append(", downloadProgress=");
        sb.append(this.h);
        sb.append(", lowDone=");
        sb.append(this.i);
        sb.append(", highDone=");
        return lg2.c(sb, this.j, ')');
    }
}
