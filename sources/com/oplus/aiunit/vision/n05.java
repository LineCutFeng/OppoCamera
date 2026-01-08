package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: CustomAlbumFields.kt */
/* loaded from: classes9.dex */
public final class n05 {
    @SerializedName("dirId")
    private Integer c;
    @SerializedName("dirName")
    private String d;
    @SerializedName("dirPaths")
    private String e;
    @SerializedName("metaData")
    private String g;
    @SerializedName("displayName")
    private String j;
    @SerializedName("dirContentType")

    /* renamed from: a  reason: collision with root package name */
    private Integer f7397a = 0;
    @SerializedName("dirFileCount")
    private Integer b = 0;
    @SerializedName("dirType")
    private Integer f = 0;
    @SerializedName("modifyTime")
    private Long h = 0L;
    @SerializedName("switchStatus")
    private Integer i = 1;

    public final Integer a() {
        return this.f7397a;
    }

    public final String b() {
        return this.j;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.e;
    }

    public final Integer e() {
        return this.f;
    }

    public final Long f() {
        return this.h;
    }

    public final Integer g() {
        return this.i;
    }

    public final void h(Integer num) {
        this.f7397a = num;
    }

    public final void i(String str) {
        this.j = str;
    }

    public final void j(Integer num) {
        this.b = num;
    }

    public final void k(Integer num) {
        this.c = num;
    }

    public final void l(String str) {
        this.d = str;
    }

    public final void m(String str) {
        this.e = str;
    }

    public final void n(Integer num) {
        this.f = num;
    }

    public final void o(String str) {
        this.g = str;
    }

    public final void p(Long l) {
        this.h = l;
    }

    public final void q(Integer num) {
        this.i = num;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DirInfoFields [dirContentType=");
        sb.append(this.f7397a);
        sb.append(", dirFileCount=");
        sb.append(this.b);
        sb.append(", dirId=");
        sb.append(this.c);
        sb.append(", dirName=");
        sb.append(this.d);
        sb.append(" dirPaths=");
        xr4.c(que.b, this.e, sb, ", dirType=");
        sb.append(this.f);
        sb.append(", metaData=");
        sb.append(this.g);
        sb.append(", modifyTime=");
        sb.append(this.h);
        sb.append(" , switchStatus=");
        sb.append(this.i);
        sb.append(" , dirDisplayName=");
        sb.append(gm5.f4648a.a(this.j));
        sb.append(']');
        return sb.toString();
    }
}
