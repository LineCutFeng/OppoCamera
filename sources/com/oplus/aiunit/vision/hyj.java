package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: SensorAreaConfig.java */
/* loaded from: classes11.dex */
public final class hyj {
    @SerializedName("version")

    /* renamed from: a  reason: collision with root package name */
    private int f5279a;
    @SerializedName("areas")
    private List<a> b;

    /* compiled from: SensorAreaConfig.java */
    /* loaded from: classes11.dex */
    public static class a {
        @SerializedName("areaCN")

        /* renamed from: a  reason: collision with root package name */
        private String f5280a;
        @SerializedName("disputingParty")
        private List<String> b;
        @SerializedName("country")
        private List<String> c;

        public final List<String> a() {
            return this.c;
        }

        public final List<String> b() {
            return this.b;
        }
    }

    public final List<a> a() {
        return this.b;
    }
}
