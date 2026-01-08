package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelGraphRequest.kt */
/* loaded from: classes9.dex */
public final class eib {
    @SerializedName("graphKey")

    /* renamed from: a  reason: collision with root package name */
    private final String f3700a = "";

    public eib() {
        Intrinsics.checkNotNullParameter("", "graphKey");
    }

    public final String a() {
        return this.f3700a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof eib) && Intrinsics.areEqual(this.f3700a, ((eib) obj).f3700a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3700a.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("LabelGraphData(graphKey="), this.f3700a, ')');
    }
}
