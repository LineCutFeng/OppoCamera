package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecycleConfigResponseData.kt */
/* loaded from: classes7.dex */
public final class mki {
    @SerializedName("content")

    /* renamed from: a  reason: collision with root package name */
    private final String f7215a;
    @SerializedName("startTime")
    private final long b;
    @SerializedName("endTime")
    private final long c;

    public final String a() {
        return this.f7215a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mki)) {
            return false;
        }
        mki mki = (mki) obj;
        if (Intrinsics.areEqual(this.f7215a, mki.f7215a) && this.b == mki.b && this.c == mki.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u8b.a(this.b, this.f7215a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecycleConfigResponseData(content=");
        sb.append(this.f7215a);
        sb.append(", startTime=");
        sb.append(this.b);
        sb.append(", endTime=");
        return mu7.a(sb, this.c, ')');
    }
}
