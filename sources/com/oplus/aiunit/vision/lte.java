package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParseResult.kt */
/* loaded from: classes9.dex */
public final class lte {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6914a;
    public final Map<String, Object> b;
    public final String c;

    public lte(String str, LinkedHashMap linkedHashMap, boolean z) {
        this.f6914a = z;
        this.b = linkedHashMap;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        lte lte;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof lte) && this.f6914a == (lte = (lte) obj).f6914a && Intrinsics.areEqual(this.b, lte.b) && Intrinsics.areEqual(this.c, lte.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Boolean.hashCode(this.f6914a) * 31;
        int i2 = 0;
        Map<String, Object> map = this.b;
        if (map == null) {
            i = 0;
        } else {
            i = map.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        String str = this.c;
        if (str != null) {
            i2 = str.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParseResult(isSuccess=");
        sb.append(this.f6914a);
        sb.append(", result=");
        sb.append(this.b);
        sb.append(", failReason=");
        return q15.a(sb, this.c, ')');
    }
}
