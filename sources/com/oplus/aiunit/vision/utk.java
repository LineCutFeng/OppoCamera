package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlidingShowInputParam.kt */
/* loaded from: classes10.dex */
public final class utk {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f10976a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    public utk(int i, Bundle bundle, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        Intrinsics.checkNotNullParameter(str, "fromPage");
        Intrinsics.checkNotNullParameter(str2, "mediaModelType");
        Intrinsics.checkNotNullParameter(str3, "mediaSetPath");
        this.f10976a = bundle;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof utk)) {
            return false;
        }
        utk utk = (utk) obj;
        if (Intrinsics.areEqual(this.f10976a, utk.f10976a) && Intrinsics.areEqual(this.b, utk.b) && Intrinsics.areEqual(this.c, utk.c) && Intrinsics.areEqual(this.d, utk.d) && this.e == utk.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + nl.b(this.d, nl.b(this.c, nl.b(this.b, this.f10976a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlidingShowInputParam(arguments=");
        sb.append(this.f10976a);
        sb.append(", fromPage=");
        sb.append(this.b);
        sb.append(", mediaModelType=");
        sb.append(this.c);
        sb.append(", mediaSetPath=");
        sb.append(this.d);
        sb.append(", index=");
        return kj1.a(sb, this.e, ')');
    }
}
