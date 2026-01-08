package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: DefaultAlbumFields.kt */
/* loaded from: classes9.dex */
public final class l95 {
    @SerializedName("version")

    /* renamed from: a  reason: collision with root package name */
    private String f6666a;
    @SerializedName("type")
    private String b;
    @SerializedName("info")
    private String c;
    @SerializedName("configStatus")
    private Integer d;

    public final Integer a() {
        return this.d;
    }

    public final String b() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DefaultAlbumFields [version=");
        sb.append(this.f6666a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", info=");
        sb.append(this.c);
        sb.append(", configStatus=");
        return wr3.b(sb, this.d, ']');
    }
}
