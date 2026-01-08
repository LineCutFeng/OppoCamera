package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: ResourceConfig.kt */
/* loaded from: classes9.dex */
public final class fxi {
    @SerializedName("mVersion")

    /* renamed from: a  reason: collision with root package name */
    private int f4332a = -1;
    @SerializedName("mItems")
    private Map<String, a> b;
    @SerializedName("mGalleryVersionCode")
    private String c;
    @SerializedName("mGalleryVersionName")
    private String d;

    /* compiled from: ResourceConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @SerializedName("mName")

        /* renamed from: a  reason: collision with root package name */
        private String f4333a;
        @SerializedName("mMd5")
        private String b;

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.f4333a;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ResourceItem[name=");
            sb.append(this.f4333a);
            sb.append(",md5=");
            return q15.a(sb, this.b, ']');
        }
    }

    public final Map<String, a> a() {
        return this.b;
    }
}
