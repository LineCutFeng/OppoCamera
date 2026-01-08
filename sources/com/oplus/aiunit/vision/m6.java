package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIBestTakeTrackHelper.kt */
/* loaded from: classes10.dex */
public final class m6 {

    /* renamed from: a  reason: collision with root package name */
    public int f7054a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;

    public m6() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6)) {
            return false;
        }
        m6 m6Var = (m6) obj;
        if (this.f7054a == m6Var.f7054a && Intrinsics.areEqual(this.b, m6Var.b) && this.c == m6Var.c && this.d == m6Var.d && this.e == m6Var.e && this.f == m6Var.f && this.g == m6Var.g && this.h == m6Var.h && this.i == m6Var.i && this.j == m6Var.j && this.k == m6Var.k && this.l == m6Var.l) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.l) + l65.a(this.k, l65.a(this.j, u8b.a(this.i, u8b.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, nl.b(this.b, Integer.hashCode(this.f7054a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIBestTakeTrackData(fromPage=");
        sb.append(this.f7054a);
        sb.append(", errorCode=");
        sb.append(this.b);
        sb.append(", referFrom=");
        sb.append(this.c);
        sb.append(", faceNum=");
        sb.append(this.d);
        sb.append(", focusFaceNum=");
        sb.append(this.e);
        sb.append(", repairFaceNum=");
        sb.append(this.f);
        sb.append(", bestType=");
        sb.append(this.g);
        sb.append(", autoProcessTime=");
        sb.append(this.h);
        sb.append(", manualProcessTime=");
        sb.append(this.i);
        sb.append(", photoType=");
        sb.append(this.j);
        sb.append(", inputFaceCount=");
        sb.append(this.k);
        sb.append(", outputFaceCount=");
        return kj1.a(sb, this.l, ')');
    }

    public m6(int i) {
        Intrinsics.checkNotNullParameter("", "errorCode");
        this.f7054a = 0;
        this.b = "";
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
    }
}
