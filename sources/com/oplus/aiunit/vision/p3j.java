package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkDataEntry.kt */
/* loaded from: classes9.dex */
public final class p3j {

    /* renamed from: a  reason: collision with root package name */
    public final String f8329a;
    public final String b;
    public final String c;

    public p3j() {
        this(null, "", "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3j)) {
            return false;
        }
        p3j p3j = (p3j) obj;
        if (Intrinsics.areEqual(this.f8329a, p3j.f8329a) && Intrinsics.areEqual(this.b, p3j.b) && Intrinsics.areEqual(this.c, p3j.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f8329a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.c.hashCode() + nl.b(this.b, i * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkWordEntry(wordId=");
        sb.append(this.f8329a);
        sb.append(", langCode=");
        sb.append(this.b);
        sb.append(", langText=");
        return q15.a(sb, this.c, ')');
    }

    public p3j(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "langCode");
        Intrinsics.checkNotNullParameter(str3, "langText");
        this.f8329a = str;
        this.b = str2;
        this.c = str3;
    }
}
