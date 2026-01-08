package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: MusicResponseBean.java */
/* loaded from: classes11.dex */
public final class hed {
    @SerializedName("songList")

    /* renamed from: a  reason: collision with root package name */
    private List<a> f5034a;

    /* compiled from: MusicResponseBean.java */
    /* loaded from: classes11.dex */
    public static class a extends yu1 {
        @SerializedName("zhName")

        /* renamed from: a  reason: collision with root package name */
        private String f5035a;
        @SerializedName("chName")
        private String b;
        @SerializedName("enName")
        private String c;
        @SerializedName("iconPath")
        private String d;
        @SerializedName("songFilePath")
        private String e;
        @SerializedName("songId")
        private int f;
        @SerializedName("updateTime")
        private String g;

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.c;
        }

        public final String c() {
            return this.d;
        }

        public final String d() {
            return this.e;
        }

        public final int e() {
            return this.f;
        }

        public final String f() {
            return this.g;
        }

        public final String g() {
            return this.f5035a;
        }
    }

    public final List<a> a() {
        return this.f5034a;
    }
}
