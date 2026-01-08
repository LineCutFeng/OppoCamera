package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterEffectConverter.kt */
/* loaded from: classes10.dex */
public final class hz7 {
    @SerializedName("mFxKey")

    /* renamed from: a  reason: collision with root package name */
    private final String f5286a = "";
    @SerializedName("mFxIndex")
    private final String b = "";
    @SerializedName("mFxPath")
    private final String c = "";
    @SerializedName("mFxSuffix")
    private final String d = "";
    @SerializedName("mIsBuiltIn")
    private final String e = "";

    public hz7() {
        Intrinsics.checkNotNullParameter("", "fxKey");
        Intrinsics.checkNotNullParameter("", "fxIndex");
        Intrinsics.checkNotNullParameter("", "fxPath");
        Intrinsics.checkNotNullParameter("", "fxSuffix");
        Intrinsics.checkNotNullParameter("", "isBuiltIn");
    }

    public final String a() {
        return this.f5286a;
    }

    public final String b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz7)) {
            return false;
        }
        hz7 hz7 = (hz7) obj;
        if (Intrinsics.areEqual(this.f5286a, hz7.f5286a) && Intrinsics.areEqual(this.b, hz7.b) && Intrinsics.areEqual(this.c, hz7.c) && Intrinsics.areEqual(this.d, hz7.d) && Intrinsics.areEqual(this.e, hz7.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + nl.b(this.d, nl.b(this.c, nl.b(this.b, this.f5286a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "fxKey= " + this.f5286a + ", fxIndex = " + this.b + ", fxPath = " + this.c + ", fxSuffix = " + this.d + ", isBuiltIn = " + this.e;
    }
}
