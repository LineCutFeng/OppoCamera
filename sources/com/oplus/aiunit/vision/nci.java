package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.pdb;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class nci extends pdb.a {
    @SerializedName("dstId")

    /* renamed from: a  reason: collision with root package name */
    private final long f7541a;
    @SerializedName("srcId")
    private long b;

    public nci(long j, long j2) {
        this.f7541a = j;
        this.b = j2;
    }

    public final long a() {
        return this.f7541a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nci)) {
            return false;
        }
        nci nci = (nci) obj;
        if (this.f7541a == nci.f7541a && this.b == nci.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.f7541a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuickImageKV(dstId=");
        sb.append(this.f7541a);
        sb.append(", srcId=");
        return mu7.a(sb, this.b, ')');
    }
}
