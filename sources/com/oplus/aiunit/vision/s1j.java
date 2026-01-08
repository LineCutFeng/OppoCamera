package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkDataEntry.kt */
/* loaded from: classes9.dex */
public final class s1j {

    /* renamed from: a  reason: collision with root package name */
    public final String f9722a;
    public final String b;
    public final String c;
    public final String d;

    public s1j(String str, String str2, String str3, String str4) {
        cx7.a(str2, "greetingLangTextId", str3, "greetingButtonTextId", str4, "version");
        this.f9722a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1j)) {
            return false;
        }
        s1j s1j = (s1j) obj;
        if (Intrinsics.areEqual(this.f9722a, s1j.f9722a) && Intrinsics.areEqual(this.b, s1j.b) && Intrinsics.areEqual(this.c, s1j.c) && Intrinsics.areEqual(this.d, s1j.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f9722a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.d.hashCode() + nl.b(this.c, nl.b(this.b, i * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkGreetingEntry(greetingId=");
        sb.append(this.f9722a);
        sb.append(", greetingLangTextId=");
        sb.append(this.b);
        sb.append(", greetingButtonTextId=");
        sb.append(this.c);
        sb.append(", version=");
        return q15.a(sb, this.d, ')');
    }

    public s1j() {
        this(null, "", "", "");
    }
}
