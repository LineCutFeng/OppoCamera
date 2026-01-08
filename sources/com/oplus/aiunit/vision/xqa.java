package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiIdPhotoReqeust.kt */
/* loaded from: classes10.dex */
public final class xqa {
    @SerializedName("code")

    /* renamed from: a  reason: collision with root package name */
    private int f12227a = -1;
    @SerializedName("message")
    private String b = "";
    @SerializedName("data")
    private String c = "";

    public xqa() {
        Intrinsics.checkNotNullParameter("", "message");
        Intrinsics.checkNotNullParameter("", "data");
    }

    public final int a() {
        return this.f12227a;
    }

    public final String b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xqa)) {
            return false;
        }
        xqa xqa = (xqa) obj;
        if (this.f12227a == xqa.f12227a && Intrinsics.areEqual(this.b, xqa.b) && Intrinsics.areEqual(this.c, xqa.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, Integer.hashCode(this.f12227a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IdPhotoResponseResult(code=");
        sb.append(this.f12227a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", data=");
        return q15.a(sb, this.c, ')');
    }
}
