package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoFocusHint.kt */
/* loaded from: classes7.dex */
public final class asf {

    /* renamed from: a  reason: collision with root package name */
    public final String f2058a;
    public final int b;
    public boolean c;

    public asf(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.f2058a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof asf)) {
            return false;
        }
        asf asf = (asf) obj;
        if (Intrinsics.areEqual(this.f2058a, asf.f2058a) && this.b == asf.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f2058a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoFocusHint(id=");
        sb.append(this.f2058a);
        sb.append(", index=");
        return kj1.a(sb, this.b, ')');
    }
}
