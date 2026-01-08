package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: SeniorVersionInfo.kt */
/* loaded from: classes9.dex */
public final class dyj {
    @SerializedName("iqaVersion")

    /* renamed from: a  reason: collision with root package name */
    private final int f3476a;
    @SerializedName("ssaVersion")
    private final int b;
    @SerializedName("similarFeatureVersion")
    private final int c;
    @SerializedName("labelVersion")
    private final int d;
    @SerializedName("imageFilterVersion")
    private final int e;

    public dyj(int i, int i2, int i3, int i4, int i5) {
        this.f3476a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dyj)) {
            return false;
        }
        dyj dyj = (dyj) obj;
        if (this.f3476a == dyj.f3476a && this.b == dyj.b && this.c == dyj.c && this.d == dyj.d && this.e == dyj.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f3476a) * 31, 31), 31), 31);
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("iqaVersion", this.f3476a);
        jSONObject.put("ssaVersion", this.b);
        jSONObject.put("similarFeatureVersion", this.c);
        jSONObject.put("labelVersion", this.d);
        jSONObject.put("imageFilterVersion", this.e);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return jSONObject2;
    }
}
