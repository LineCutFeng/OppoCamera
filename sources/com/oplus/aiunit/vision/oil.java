package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextImageInfo.kt */
/* loaded from: classes8.dex */
public final class oil {

    /* renamed from: a  reason: collision with root package name */
    public final String f8074a;
    public final boolean b;
    public final boolean c;
    public inb d;
    public String e;
    public boolean f;
    public final long g;
    public final long h;
    public final int i;
    public final int j;
    public final int k;
    public int l;

    public oil(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "image");
        String w = qlc.w();
        w = w == null ? "" : w;
        qlc.A();
        boolean X = qlc.X();
        long x = qlc.x();
        long p = qlc.p();
        int K = qlc.K();
        int R = qlc.R();
        int y = qlc.y();
        Intrinsics.checkNotNullParameter(w, "filePath");
        Intrinsics.checkNotNullParameter("", "allText");
        this.f8074a = w;
        this.b = false;
        this.c = X;
        this.d = null;
        this.e = "";
        this.f = false;
        this.g = x;
        this.h = p;
        this.i = K;
        this.j = R;
        this.k = y;
        this.l = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oil)) {
            return false;
        }
        oil oil = (oil) obj;
        if (Intrinsics.areEqual(this.f8074a, oil.f8074a) && this.b == oil.b && this.c == oil.c && Intrinsics.areEqual(this.d, oil.d) && Intrinsics.areEqual(this.e, oil.e) && this.f == oil.f && this.g == oil.g && this.h == oil.h && this.i == oil.i && this.j == oil.j && this.k == oil.k && this.l == oil.l) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.c, rd5.a(this.b, this.f8074a.hashCode() * 31, 31), 31);
        inb inb = this.d;
        if (inb == null) {
            i = 0;
        } else {
            i = inb.hashCode();
        }
        return Integer.hashCode(this.l) + l65.a(this.k, l65.a(this.j, l65.a(this.i, u8b.a(this.h, u8b.a(this.g, rd5.a(this.f, nl.b(this.e, (a2 + i) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuperTextImageInfo(filePath=");
        sb.append(this.f8074a);
        sb.append(", invalid=");
        sb.append(this.b);
        sb.append(", isRecycled=");
        sb.append(this.c);
        sb.append(", lightweightOcrResult=");
        sb.append(this.d);
        sb.append(", allText=");
        sb.append(this.e);
        sb.append(", isClassifyAsText=");
        sb.append(this.f);
        sb.append(", size=");
        sb.append(this.g);
        sb.append(", dateModifiedInSec=");
        sb.append(this.h);
        sb.append(", orientation=");
        sb.append(this.i);
        sb.append(", picWidth=");
        sb.append(this.j);
        sb.append(", picHeight=");
        sb.append(this.k);
        sb.append(", modelVersion=");
        return kj1.a(sb, this.l, ')');
    }
}
