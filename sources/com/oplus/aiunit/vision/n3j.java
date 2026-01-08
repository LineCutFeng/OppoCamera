package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;

/* compiled from: RestrictWatermarkSeriesMetadata.kt */
/* loaded from: classes9.dex */
public final class n3j {
    @SerializedName("styleId")

    /* renamed from: a  reason: collision with root package name */
    private String f7424a;
    @SerializedName("styleTitle")
    private q1j b;
    @SerializedName("styleDesc")
    private q1j c;
    @SerializedName("styleDescOne")
    private q1j d;
    @SerializedName("styleDescTwo")
    private q1j e;
    @SerializedName("styleJsonUrl")
    private String f = "";
    @SerializedName("styleJsonMd5")
    private String g = "";
    @SerializedName("version")
    private String h = "";

    public final q1j a() {
        return this.c;
    }

    public final q1j b() {
        return this.d;
    }

    public final q1j c() {
        return this.e;
    }

    public final String d() {
        return this.f7424a;
    }

    public final String e() {
        return this.g;
    }

    public final String f() {
        return this.f;
    }

    public final q1j g() {
        return this.b;
    }

    public final String h() {
        return this.h;
    }

    public final String toString() {
        return "RestrictWatermarkCornerMarkMetadata(styleId=" + this.f7424a + ", styleTitle=" + this.b + ", styleDesc=" + this.c + ", styleJsonUrl=" + this.f + ", styleDescOne=" + this.d + ", styleDescTwo=" + this.e + FileHighlighter.PARAMS_DIVIDER;
    }
}
