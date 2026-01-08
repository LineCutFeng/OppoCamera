package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: SensorAreaReplaceConfig.java */
/* loaded from: classes11.dex */
public final class iyj {
    @SerializedName("version")

    /* renamed from: a  reason: collision with root package name */
    private String f5684a;
    @SerializedName("areas")
    private List<a> b;

    /* compiled from: SensorAreaReplaceConfig.java */
    /* loaded from: classes11.dex */
    public static class a {
        @SerializedName("areaReplace")

        /* renamed from: a  reason: collision with root package name */
        private String f5685a;
        @SerializedName("areaReplaceExport")
        private String b;
        @SerializedName("keyWords")
        private String c;

        public final String a() {
            return this.f5685a;
        }

        public final String b() {
            return this.c;
        }
    }

    public final List<a> a() {
        return this.b;
    }
}
