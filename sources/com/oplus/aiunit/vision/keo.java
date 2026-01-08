package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class keo {

    /* renamed from: a  reason: collision with root package name */
    public final String f6280a;
    public final String b;

    public keo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "iv");
        Intrinsics.checkNotNullParameter(str2, "encryptContent");
        this.f6280a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof keo)) {
            return false;
        }
        keo keo = (keo) obj;
        if (Intrinsics.areEqual(this.f6280a, keo.f6280a) && Intrinsics.areEqual(this.b, keo.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f6280a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EncryptDataModel(iv=");
        sb.append(this.f6280a);
        sb.append(", encryptContent=");
        return q15.a(sb, this.b, ')');
    }
}
