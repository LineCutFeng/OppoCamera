package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IDownloadAbility.kt */
/* loaded from: classes9.dex */
public final class qpi {

    /* renamed from: a  reason: collision with root package name */
    public final String f9102a;
    public final int b;
    public final String c;
    public final String d;

    public qpi(String str, int i, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f9102a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qpi)) {
            return false;
        }
        qpi qpi = (qpi) obj;
        if (Intrinsics.areEqual(this.f9102a, qpi.f9102a) && this.b == qpi.b && Intrinsics.areEqual(this.c, qpi.c) && Intrinsics.areEqual(this.d, qpi.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, this.f9102a.hashCode() * 31, 31);
        int i2 = 0;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (a2 + i) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteModelInfo(name=");
        sb.append(this.f9102a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", zipMd5=");
        sb.append(this.c);
        sb.append(", downloadUrl=");
        return q15.a(sb, this.d, ')');
    }
}
