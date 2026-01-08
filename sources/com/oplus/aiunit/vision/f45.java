package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataKey.kt */
/* loaded from: classes9.dex */
public final class f45 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3957a;
    public final Bundle b;
    public final String c = "scope_global";

    public f45(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "dataType");
        Intrinsics.checkNotNullParameter(bundle, "extras");
        Intrinsics.checkNotNullParameter("scope_global", "scope");
        this.f3957a = str;
        this.b = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f45)) {
            return false;
        }
        f45 f45 = (f45) obj;
        if (Intrinsics.areEqual(this.f3957a, f45.f3957a) && Intrinsics.areEqual(this.b, f45.b) && Intrinsics.areEqual(this.c, f45.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f3957a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataKey(dataType=");
        sb.append(this.f3957a);
        sb.append(", extras=");
        sb.append(this.b);
        sb.append(", scope=");
        return q15.a(sb, this.c, ')');
    }
}
