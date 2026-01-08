package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class t1j {
    @SerializedName("blessingsId")

    /* renamed from: a  reason: collision with root package name */
    private final String f10178a;
    @SerializedName("blessingsEntry")
    private final q1j b;
    @SerializedName("blessingsButton")
    private final q1j c;
    @SerializedName("version")
    private final String d;

    public final q1j a() {
        return this.c;
    }

    public final q1j b() {
        return this.b;
    }

    public final String c() {
        return this.f10178a;
    }

    public final String d() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkGreetingMetadata(blessingsId=");
        sb.append(this.f10178a);
        sb.append(", blessingsEntry=");
        sb.append(this.b);
        sb.append(", blessingsButton=");
        sb.append(this.c);
        sb.append(", version=");
        return q15.a(sb, this.d, ')');
    }
}
