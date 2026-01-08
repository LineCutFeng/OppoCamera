package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageDataSource.kt */
/* loaded from: classes8.dex */
public final class u74 {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f10686a;
    public final int b;
    public final boolean c;

    public u74(Uri uri, int i, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "originalUri");
        this.f10686a = uri;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u74)) {
            return false;
        }
        u74 u74 = (u74) obj;
        if (Intrinsics.areEqual(this.f10686a, u74.f10686a) && this.b == u74.b && this.c == u74.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + l65.a(this.b, this.f10686a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollageDataSource(originalUri=");
        sb.append(this.f10686a);
        sb.append(", slot=");
        sb.append(this.b);
        sb.append(", isLivePhoto=");
        return lg2.c(sb, this.c, ')');
    }
}
