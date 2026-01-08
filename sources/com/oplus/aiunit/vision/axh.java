package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyInfoDetailData.kt */
/* loaded from: classes10.dex */
public final class axh {

    /* renamed from: a  reason: collision with root package name */
    public final String f2136a;
    public final String b;
    public final String c;
    public final String d;

    public axh(String str, String str2, String str3, String str4, int i) {
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        Intrinsics.checkNotNullParameter(str, "personalUsePurpose");
        Intrinsics.checkNotNullParameter(str2, "personalUseScene");
        this.f2136a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof axh)) {
            return false;
        }
        axh axh = (axh) obj;
        if (Intrinsics.areEqual(this.f2136a, axh.f2136a) && Intrinsics.areEqual(this.b, axh.b) && Intrinsics.areEqual(this.c, axh.c) && Intrinsics.areEqual(this.d, axh.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, this.f2136a.hashCode() * 31, 31);
        int i2 = 0;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (b + i) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacyInfoDetailData(personalUsePurpose=");
        sb.append(this.f2136a);
        sb.append(", personalUseScene=");
        sb.append(this.b);
        sb.append(", personalQuestionContact=");
        sb.append(this.c);
        sb.append(", personalInformationContent=");
        return q15.a(sb, this.d, ')');
    }
}
