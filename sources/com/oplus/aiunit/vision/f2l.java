package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ICastCustomContent.kt */
/* loaded from: classes9.dex */
public final class f2l {

    /* renamed from: a  reason: collision with root package name */
    public final String f3942a;
    public final String b;
    public final String c;
    public final int d;
    public final Bundle e;

    public f2l(int i, Bundle bundle, String str, String str2, String str3) {
        cx7.a(str, "modelType", str2, "setPath", str3, "itemPath");
        this.f3942a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2l)) {
            return false;
        }
        f2l f2l = (f2l) obj;
        if (Intrinsics.areEqual(this.f3942a, f2l.f3942a) && Intrinsics.areEqual(this.b, f2l.b) && Intrinsics.areEqual(this.c, f2l.c) && this.d == f2l.d && Intrinsics.areEqual(this.e, f2l.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.d, nl.b(this.c, nl.b(this.b, this.f3942a.hashCode() * 31, 31), 31), 31);
        Bundle bundle = this.e;
        if (bundle == null) {
            i = 0;
        } else {
            i = bundle.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SourceData(modelType=");
        sb.append(this.f3942a);
        sb.append(", setPath=");
        sb.append(this.b);
        sb.append(", itemPath=");
        sb.append(this.c);
        sb.append(", focus=");
        sb.append(this.d);
        sb.append(", bundle=");
        return kjd.a(sb, this.e, ')');
    }
}
