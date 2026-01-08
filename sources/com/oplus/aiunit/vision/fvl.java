package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: TemplateResponseBean.java */
/* loaded from: classes11.dex */
public final class fvl {
    @SerializedName("albumTemplateList")

    /* renamed from: a  reason: collision with root package name */
    private List<a> f4300a;

    /* compiled from: TemplateResponseBean.java */
    /* loaded from: classes11.dex */
    public static class a extends yu1 {
        @SerializedName("templateName")

        /* renamed from: a  reason: collision with root package name */
        private String f4301a;
        @SerializedName("chName")
        private String b;
        @SerializedName("enName")
        private String c;
        @SerializedName("category")
        private String d;
        @SerializedName("songId")
        private int e;
        @SerializedName("iconPath")
        private String f;
        @SerializedName("zipPath")
        private String g;
        @SerializedName("templateId")
        private int h;
        @SerializedName("updateTime")
        private String i;

        public final String a() {
            return this.d;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.f;
        }

        public final int e() {
            return this.e;
        }

        public final int f() {
            return this.h;
        }

        public final String g() {
            return this.f4301a;
        }

        public final String h() {
            return this.i;
        }

        public final String i() {
            return this.g;
        }
    }

    public final List<a> a() {
        return this.f4300a;
    }
}
