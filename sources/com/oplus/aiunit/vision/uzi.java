package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class uzi {
    @SerializedName("cornerMarkId")

    /* renamed from: a  reason: collision with root package name */
    private String f11041a;
    @SerializedName("cornerMarkImageUrl")
    private String b;
    @SerializedName("cornerMarkImageMd5")
    private String c;
    @SerializedName("version")
    private String d;

    public final String a() {
        return this.f11041a;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkCornerMarkMetadata(cornerMarkId=");
        sb.append(this.f11041a);
        sb.append(", cornerMarkImageUrl=");
        sb.append(this.b);
        sb.append(", cornerMarkImageMd5=");
        sb.append(this.c);
        sb.append(", version=");
        return q15.a(sb, this.d, ')');
    }
}
