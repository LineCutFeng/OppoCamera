package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class tpn {

    /* renamed from: a  reason: collision with root package name */
    public final String f10466a;
    public final String b;

    public tpn() {
        this("", "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tpn)) {
            return false;
        }
        tpn tpn = (tpn) obj;
        if (Intrinsics.areEqual(this.f10466a, tpn.f10466a) && Intrinsics.areEqual(this.b, tpn.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f10466a;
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
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkDirectorFilterInfo(directorFilter=");
        sb.append(this.f10466a);
        sb.append(", directorDesc=");
        return q15.a(sb, this.b, ')');
    }

    public tpn(String str, String str2) {
        this.f10466a = str;
        this.b = str2;
    }
}
