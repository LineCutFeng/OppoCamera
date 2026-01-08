package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.List;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class o3j {
    @SerializedName("buttonId")

    /* renamed from: a  reason: collision with root package name */
    private final String f7880a;
    @SerializedName("buttonName")
    private final q1j b;
    @SerializedName("buttonBackgroundColor")
    private final String c;
    @SerializedName("buttonTextColor")
    private String d;
    @SerializedName(MasterWatermarkJsonReader.ElementPaintChild.FONT)
    private r1j e;
    @SerializedName("buttonSidePictureUrl")
    private String f;
    @SerializedName("buttonSidePictureMd5")
    private String g;
    @SerializedName("buttonBackgroundImageUrl")
    private String h;
    @SerializedName("buttonBackgroundImageMd5")
    private String i;
    @SerializedName("buttonInfos")
    private List<kh2> j;
    @SerializedName("version")
    private String k;

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.h;
    }

    public final String d() {
        return this.f7880a;
    }

    public final List<kh2> e() {
        return this.j;
    }

    public final q1j f() {
        return this.b;
    }

    public final String g() {
        return this.g;
    }

    public final String h() {
        return this.f;
    }

    public final String i() {
        return this.d;
    }

    public final r1j j() {
        return this.e;
    }

    public final String k() {
        return this.k;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkTypeButtonMetadata(buttonId=");
        sb.append(this.f7880a);
        sb.append(", buttonBackgroundColor=");
        sb.append(this.c);
        sb.append(", buttonTextColor=");
        sb.append(this.d);
        sb.append(", font=");
        sb.append(this.e);
        sb.append(", buttonSidePictureUrl=");
        sb.append(this.f);
        sb.append(", buttonSidePictureMd5=");
        sb.append(this.g);
        sb.append(", buttonBackgroundImageUrl=");
        sb.append(this.h);
        sb.append(", buttonBackgroundImageMd5=");
        sb.append(this.i);
        sb.append(", version=");
        return q15.a(sb, this.k, ')');
    }
}
