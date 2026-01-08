package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: HistoryContactsEntity.kt */
/* loaded from: classes10.dex */
public final class hz9 {

    /* renamed from: a  reason: collision with root package name */
    public final String f5287a;
    public final String b;

    public hz9(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "number");
        this.f5287a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz9)) {
            return false;
        }
        hz9 hz9 = (hz9) obj;
        if (Intrinsics.areEqual(this.f5287a, hz9.f5287a) && Intrinsics.areEqual(this.b, hz9.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f5287a.hashCode() * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HistoryContactsEntity(number=");
        sb.append(this.f5287a);
        sb.append(", displayName=");
        return q15.a(sb, this.b, ')');
    }
}
