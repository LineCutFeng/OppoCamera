package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelGraphRequest.kt */
/* loaded from: classes9.dex */
public final class hib {
    @SerializedName("code")

    /* renamed from: a  reason: collision with root package name */
    private final int f5086a = -1;
    @SerializedName("message")
    private final String b = "";
    @SerializedName("data")
    private final eib c = null;

    public hib() {
        Intrinsics.checkNotNullParameter("", "message");
    }

    public final eib a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hib)) {
            return false;
        }
        hib hib = (hib) obj;
        if (this.f5086a == hib.f5086a && Intrinsics.areEqual(this.b, hib.b) && Intrinsics.areEqual(this.c, hib.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, Integer.hashCode(this.f5086a) * 31, 31);
        eib eib = this.c;
        if (eib == null) {
            i = 0;
        } else {
            i = eib.hashCode();
        }
        return b + i;
    }

    public final String toString() {
        return "LabelGraphKeyResponseData(code=" + this.f5086a + ", message=" + this.b + ", data=" + this.c + ')';
    }
}
