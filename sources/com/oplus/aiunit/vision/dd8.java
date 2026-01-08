package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: FunctionResponseBean.java */
/* loaded from: classes8.dex */
public final class dd8 {
    @SerializedName("functionSwitchs")

    /* renamed from: a  reason: collision with root package name */
    private List<a> f3204a;

    /* compiled from: FunctionResponseBean.java */
    /* loaded from: classes8.dex */
    public static class a {
        @SerializedName("id")

        /* renamed from: a  reason: collision with root package name */
        private int f3205a;
        @SerializedName("functionId")
        private String b;
        @SerializedName("functionName")
        private String c;
        @SerializedName("updateTime")
        private String d;
        @SerializedName("groupName")
        private String e;
        @SerializedName("status")
        private boolean f;

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.c;
        }

        public final String c() {
            return this.e;
        }

        public final boolean d() {
            return this.f;
        }

        public final void e(String str) {
            this.b = str;
        }
    }

    public final List<a> a() {
        return this.f3204a;
    }
}
