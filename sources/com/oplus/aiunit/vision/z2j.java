package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkMetadataRequest.kt */
/* loaded from: classes9.dex */
public final class z2j {
    @SerializedName("code")

    /* renamed from: a  reason: collision with root package name */
    private final int f12821a = -1;
    @SerializedName("message")
    private final String b = "";
    @SerializedName("data")
    private final List<m3j> c = null;

    public z2j() {
        Intrinsics.checkNotNullParameter("", "message");
    }

    public final List<m3j> a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2j)) {
            return false;
        }
        z2j z2j = (z2j) obj;
        if (this.f12821a == z2j.f12821a && Intrinsics.areEqual(this.b, z2j.b) && Intrinsics.areEqual(this.c, z2j.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, Integer.hashCode(this.f12821a) * 31, 31);
        List<m3j> list = this.c;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return b + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkMetadataResponseData(code=");
        sb.append(this.f12821a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", data=");
        return irl.a(sb, this.c, ')');
    }
}
