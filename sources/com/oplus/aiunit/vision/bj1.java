package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: BRConfigEntity.kt */
/* loaded from: classes9.dex */
public final class bj1 {
    @SerializedName("component_version")

    /* renamed from: a  reason: collision with root package name */
    private final int f2384a = 1;

    public final int a() {
        return this.f2384a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof bj1) && this.f2384a == ((bj1) obj).f2384a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2384a);
    }

    public final String toString() {
        return kj1.a(new StringBuilder("BRConfigEntity(componentVersion="), this.f2384a, ')');
    }
}
