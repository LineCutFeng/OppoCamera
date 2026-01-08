package com.oplus.aiunit.vision;

import android.animation.TimeInterpolator;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsParameter.kt */
/* loaded from: classes4.dex */
public final class vre<T> {

    /* renamed from: a  reason: collision with root package name */
    public final String f11385a;
    public final T b;
    public TimeInterpolator c;
    public final long d;
    public final long e;
    public final String f;

    public vre() {
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.io.Serializable */
    /* JADX WARN: Multi-variable type inference failed */
    public vre(String str, Serializable serializable, TimeInterpolator timeInterpolator, long j) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(timeInterpolator, "interpolator");
        Intrinsics.checkNotNullParameter("bezier", "ipol");
        this.f11385a = str;
        this.b = serializable;
        this.c = timeInterpolator;
        this.d = j;
        this.e = 0;
        this.f = "bezier";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vre)) {
            return false;
        }
        vre vre = (vre) obj;
        if (Intrinsics.areEqual(this.f11385a, vre.f11385a) && Intrinsics.areEqual(this.b, vre.b) && Intrinsics.areEqual(this.c, vre.c) && this.d == vre.d && this.e == vre.e && Intrinsics.areEqual(this.f, vre.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f11385a.hashCode() * 31;
        T t = this.b;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        int hashCode2 = this.c.hashCode();
        return this.f.hashCode() + u8b.a(this.e, u8b.a(this.d, (hashCode2 + ((hashCode + i) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        TimeInterpolator timeInterpolator = this.c;
        StringBuilder sb = new StringBuilder("Param(name=");
        sb.append(this.f11385a);
        sb.append(", defaultValue=");
        sb.append(this.b);
        sb.append(", interpolator=");
        sb.append(timeInterpolator);
        sb.append(", duration=");
        sb.append(this.d);
        sb.append(", delay=");
        sb.append(this.e);
        sb.append(", ipol=");
        return vdo.a(sb, this.f, ")");
    }
}
