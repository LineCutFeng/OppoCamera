package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class r1j {
    @SerializedName("fontId")

    /* renamed from: a  reason: collision with root package name */
    private String f9240a;
    @SerializedName("fontZipUrl")
    private String b;
    @SerializedName("fileZipMd5")
    private String c;

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.f9240a;
    }

    public final String c() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkFontMetadata(fontId=");
        sb.append(this.f9240a);
        sb.append(", fontZipUrl=");
        sb.append(this.b);
        sb.append(", fileMd5=");
        return q15.a(sb, this.c, ')');
    }
}
