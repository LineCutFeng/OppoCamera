package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.solutions.SolutionType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParsingRecords.kt */
/* loaded from: classes8.dex */
public final class b0l {

    /* renamed from: a  reason: collision with root package name */
    public String f2170a;
    public int b;
    public SolutionType c;

    public b0l() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0l)) {
            return false;
        }
        b0l b0l = (b0l) obj;
        if (Intrinsics.areEqual(this.f2170a, b0l.f2170a) && this.b == b0l.b && this.c == b0l.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + l65.a(this.b, this.f2170a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str = this.f2170a;
        int i = this.b;
        SolutionType solutionType = this.c;
        StringBuilder b = xr4.b("SolutionRecord(name=", str, ", capacity=", i, ", type=");
        b.append(solutionType);
        b.append(")");
        return b.toString();
    }

    public b0l(int i) {
        SolutionType solutionType = SolutionType.Template;
        Intrinsics.checkNotNullParameter("", "name");
        Intrinsics.checkNotNullParameter(solutionType, "type");
        this.f2170a = "";
        this.b = 0;
        this.c = solutionType;
    }
}
