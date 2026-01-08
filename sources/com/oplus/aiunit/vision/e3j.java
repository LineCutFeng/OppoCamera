package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class e3j {
    @SerializedName("popupId")

    /* renamed from: a  reason: collision with root package name */
    private final String f3528a;
    @SerializedName("popupTitle")
    private final q1j b;
    @SerializedName("popupDesc")
    private final q1j c;
    @SerializedName("popupButtonText")
    private q1j d;
    @SerializedName("popupPictureUrl")
    private final String e;
    @SerializedName("popupPictureMd5")
    private final String f;
    @SerializedName("version")
    private final String g;

    public final q1j a() {
        return this.d;
    }

    public final q1j b() {
        return this.c;
    }

    public final String c() {
        return this.f3528a;
    }

    public final String d() {
        return this.f;
    }

    public final String e() {
        return this.e;
    }

    public final q1j f() {
        return this.b;
    }

    public final String g() {
        return this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkPopupMetadata(popupId=");
        sb.append(this.f3528a);
        sb.append(", popupTitle=");
        sb.append(this.b);
        sb.append(", popupDesc=");
        sb.append(this.c);
        sb.append(", popupButtonText=");
        sb.append(this.d);
        sb.append(", popupPictureUrl=");
        sb.append(this.e);
        sb.append(", popupPictureMd5=");
        sb.append(this.f);
        sb.append(", version=");
        return q15.a(sb, this.g, ')');
    }
}
