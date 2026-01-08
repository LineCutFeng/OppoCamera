package com.oplus.aiunit.vision;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DnsIndex.kt */
/* loaded from: classes6.dex */
public final class kp5 {

    /* renamed from: a  reason: collision with root package name */
    public final String f6415a;
    public final Integer b;
    public final HashMap<String, String> c;
    public final String d;
    public final String e;

    public kp5() {
        throw null;
    }

    public kp5(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "host");
        this.f6415a = str;
        this.b = num;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp5)) {
            return false;
        }
        kp5 kp5 = (kp5) obj;
        if (!Intrinsics.areEqual(this.f6415a, kp5.f6415a) || !Intrinsics.areEqual(this.b, kp5.b) || !Intrinsics.areEqual(this.c, kp5.c) || !Intrinsics.areEqual(this.d, kp5.d) || !Intrinsics.areEqual(this.e, kp5.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        String str = this.f6415a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i6 = i * 31;
        Integer num = this.b;
        if (num != null) {
            i2 = num.hashCode();
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        HashMap<String, String> hashMap = this.c;
        if (hashMap != null) {
            i3 = hashMap.hashCode();
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i4 = str2.hashCode();
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        String str3 = this.e;
        if (str3 != null) {
            i5 = str3.hashCode();
        }
        return i9 + i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DnsIndex(host=");
        sb.append(this.f6415a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", tags=");
        sb.append(this.c);
        sb.append(", dnUnit=");
        sb.append(this.d);
        sb.append(", carrier=");
        return vdo.a(sb, this.e, ")");
    }
}
