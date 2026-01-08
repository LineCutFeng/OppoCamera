package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocConvertResponseBean.kt */
/* loaded from: classes8.dex */
public final class gq5 {
    @SerializedName("code")

    /* renamed from: a  reason: collision with root package name */
    private final int f4699a;
    @SerializedName("req_id")
    private final String b;
    @SerializedName("message")
    private final String c;
    @SerializedName("data")
    private final a d;

    /* compiled from: DocConvertResponseBean.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @SerializedName("file_content")

        /* renamed from: a  reason: collision with root package name */
        private final String f4700a;

        public final String a() {
            return this.f4700a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f4700a, ((a) obj).f4700a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f4700a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ImageBase64Data(fileContent="), this.f4700a, ')');
        }
    }

    public final a a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gq5)) {
            return false;
        }
        gq5 gq5 = (gq5) obj;
        if (this.f4699a == gq5.f4699a && Intrinsics.areEqual(this.b, gq5.b) && Intrinsics.areEqual(this.c, gq5.c) && Intrinsics.areEqual(this.d, gq5.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, Integer.hashCode(this.f4699a) * 31, 31);
        String str = this.c;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (b + i) * 31;
        a aVar = this.d;
        if (aVar != null) {
            i2 = aVar.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "DocConvertResponseBean(code=" + this.f4699a + ", reqId=" + this.b + ", message=" + this.c + ", data=" + this.d + ')';
    }
}
