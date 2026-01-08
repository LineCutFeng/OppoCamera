package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class q1j {
    @SerializedName("entryId")

    /* renamed from: a  reason: collision with root package name */
    private String f8778a;
    @SerializedName("entryUrl")
    private String b;
    @SerializedName("entryMd5")
    private String c;

    public final String a() {
        return this.f8778a;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkEntryMetadata(entryId=");
        sb.append(this.f8778a);
        sb.append(", entryUrl=");
        sb.append(this.b);
        sb.append(", entryMd5=");
        return q15.a(sb, this.c, ')');
    }
}
