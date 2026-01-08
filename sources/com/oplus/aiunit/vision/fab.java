package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterVM.kt */
/* loaded from: classes10.dex */
public final class fab {
    @SerializedName("mFilterName")

    /* renamed from: a  reason: collision with root package name */
    private String f4051a = "";
    @SerializedName("mMasterType")
    private int b = 0;

    public fab() {
        Intrinsics.checkNotNullParameter("", "mFilterName");
    }

    public final String a() {
        return this.f4051a;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fab)) {
            return false;
        }
        fab fab = (fab) obj;
        if (Intrinsics.areEqual(this.f4051a, fab.f4051a) && this.b == fab.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f4051a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IpuExtraInfo(mFilterName=");
        sb.append(this.f4051a);
        sb.append(", mMasterType=");
        return kj1.a(sb, this.b, ')');
    }
}
