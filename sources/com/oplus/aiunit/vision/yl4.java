package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.dmp.sdk.BuildConfig;
import java.util.List;

/* compiled from: CommonAreaConfig.java */
/* loaded from: classes11.dex */
public final class yl4 {
    @SerializedName("version")

    /* renamed from: a  reason: collision with root package name */
    private String f12595a;
    @SerializedName(BuildConfig.FLAVOR)
    private List<a> b;
    @SerializedName("export")
    private List<a> c;
    @SerializedName("autonomousPrefecture")
    private List<String> d;
    @SerializedName("cityKey")
    private List<String> e;
    @SerializedName("usedMainAdminArea")
    private List<String> f;
    @SerializedName("usedSubAdminAreaCountry")
    private List<String> g;
    @SerializedName("checkCountryWithoutOtherFields")
    private List<String> h;

    /* compiled from: CommonAreaConfig.java */
    /* loaded from: classes11.dex */
    public static class a {
        @SerializedName("disputingArea")

        /* renamed from: a  reason: collision with root package name */
        private List<String> f12596a;
        @SerializedName("country")
        private List<String> b;
        @SerializedName("replaceName")
        private String c;
        @SerializedName("forceReplace")
        private boolean d;

        public final List<String> a() {
            return this.b;
        }

        public final List<String> b() {
            return this.f12596a;
        }

        public final String c() {
            return this.c;
        }

        public final boolean d() {
            return this.d;
        }
    }

    public final List<String> a() {
        return this.d;
    }

    public final List<String> b() {
        return this.h;
    }

    public final List<String> c() {
        return this.e;
    }

    public final List<a> d() {
        return this.b;
    }

    public final List<a> e() {
        return this.c;
    }

    public final List<String> f() {
        return this.f;
    }

    public final List<String> g() {
        return this.g;
    }
}
