package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: ModelResponseData.java */
/* loaded from: classes9.dex */
public final class g3d {
    @SerializedName("modelList")

    /* renamed from: a  reason: collision with root package name */
    private List<a> f4404a;

    /* compiled from: ModelResponseData.java */
    /* loaded from: classes9.dex */
    public static class a {
        @SerializedName("modelId")

        /* renamed from: a  reason: collision with root package name */
        private int f4405a;
        @SerializedName("modelName")
        private String b;
        @SerializedName("modelVersion")
        private String c;
        @SerializedName("sendAppVersion")
        private String d;
        @SerializedName("zipPath")
        private String e;
        @SerializedName("updateTime")
        private String f;
        @SerializedName("zipMd5")
        private String g;

        public final int a() {
            return this.f4405a;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.d;
        }

        public final String e() {
            return this.g;
        }

        public final String f() {
            return this.e;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ModelListBean{mModelName='");
            sb.append(this.b);
            sb.append("', mModelId=");
            sb.append(this.f4405a);
            sb.append(", mModelVersion='");
            sb.append(this.c);
            sb.append("', mSendAppVersion='");
            sb.append(this.d);
            sb.append("', mUpdateTime='");
            sb.append(this.f);
            sb.append("', mZipMd5='");
            return vdo.a(sb, this.g, "'}");
        }
    }

    public final List<a> a() {
        return this.f4404a;
    }

    public final String toString() {
        return irl.a(new StringBuilder("ModelResponseData{mModelList="), this.f4404a, '}');
    }
}
