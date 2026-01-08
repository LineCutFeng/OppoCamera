package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkTypeItemViewData.kt */
/* loaded from: classes10.dex */
public final class jh2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f5895a;
    public final String b;
    public final String c;

    public jh2() {
        this(null, null, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jh2)) {
            return false;
        }
        jh2 jh2 = (jh2) obj;
        if (Intrinsics.areEqual(this.f5895a, jh2.f5895a) && Intrinsics.areEqual(this.b, jh2.b) && Intrinsics.areEqual(this.c, jh2.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f5895a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return this.c.hashCode() + ((i3 + i2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ButtonInfo(buttonId=");
        sb.append(this.f5895a);
        sb.append(", buttonTextId=");
        sb.append(this.b);
        sb.append(", seriesId=");
        return q15.a(sb, this.c, ')');
    }

    public jh2(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str3, "seriesId");
        this.f5895a = str;
        this.b = str2;
        this.c = str3;
    }
}
