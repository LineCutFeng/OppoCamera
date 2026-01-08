package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.dmp.sdk.index.IndexProtocol;

/* compiled from: MediaFileFields.kt */
/* loaded from: classes9.dex */
public final class xkc {
    @SerializedName(IndexProtocol.INFO_CREATE_TIME)

    /* renamed from: a  reason: collision with root package name */
    private Long f12158a;
    @SerializedName("fileId")
    private String b;
    @SerializedName("fileMD5")
    private String c;
    @SerializedName("fileMediaType")
    private Integer d;
    @SerializedName("filePath")
    private String e;
    @SerializedName("metaData")
    private String f;
    @SerializedName("routeSN")
    private String g;
    @SerializedName("operationTime")
    private Long h;

    public final Long a() {
        return this.f12158a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.f;
    }

    public final Long f() {
        return this.h;
    }

    public final void g(Long l) {
        this.f12158a = l;
    }

    public final void h(String str) {
        this.b = str;
    }

    public final void i(String str) {
        this.c = str;
    }

    public final void j(Integer num) {
        this.d = num;
    }

    public final void k(String str) {
        this.e = str;
    }

    public final void l(String str) {
        this.f = str;
    }

    public final void m(Long l) {
        this.h = l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaFileFields [ createTime=");
        sb.append(this.f12158a);
        sb.append(", fileId=");
        sb.append(this.b);
        sb.append(", fileMD5=");
        sb.append(this.c);
        sb.append(", fileMediaType=");
        sb.append(this.d);
        sb.append(", filePath=");
        xr4.c(que.b, this.e, sb, ", metaData=");
        sb.append(this.f);
        sb.append(", routeSN=");
        sb.append(this.g);
        sb.append(", operationTime=");
        sb.append(this.h);
        sb.append(" ]");
        return sb.toString();
    }
}
