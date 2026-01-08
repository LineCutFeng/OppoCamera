package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class kh2 {
    @SerializedName("buttonStatus")

    /* renamed from: a  reason: collision with root package name */
    private Integer f6310a;
    @SerializedName("buttonBackgroundColor")
    private final String b = "";
    @SerializedName("buttonTextColor")
    private String c = "";
    @SerializedName("buttonSidePictureUrl")
    private String d = "";
    @SerializedName("buttonSidePictureMd5")
    private String e = "";
    @SerializedName("buttonBackgroundImageUrl")
    private String f = "";
    @SerializedName("buttonBackgroundImageMd5")
    private String g = "";

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.g;
    }

    public final String c() {
        return this.f;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.d;
    }

    public final Integer f() {
        return this.f6310a;
    }

    public final String g() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ButtonInfoMetadata(buttonStatus=");
        sb.append(this.f6310a);
        sb.append(", buttonBackgroundColor='");
        sb.append(this.b);
        sb.append("', buttonTextColor='");
        sb.append(this.c);
        sb.append("', buttonSidePictureUrl='");
        sb.append(this.d);
        sb.append("', buttonSidePictureMd5='");
        sb.append(this.e);
        sb.append("', buttonBackgroundImageUrl='");
        sb.append(this.f);
        sb.append("', buttonBackgroundImageMd5='");
        return vdo.a(sb, this.g, "')");
    }
}
