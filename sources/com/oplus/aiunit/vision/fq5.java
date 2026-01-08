package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocConvertRequestBean.kt */
/* loaded from: classes8.dex */
public final class fq5 {
    @SerializedName("type")

    /* renamed from: a  reason: collision with root package name */
    private final String f4239a;
    @SerializedName("image_base64")
    private final String b;
    @SerializedName("options")
    private final a c;

    /* compiled from: DocConvertRequestBean.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @SerializedName("image_labels")

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f4240a;

        public a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "imageLabels");
            this.f4240a = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f4240a, ((a) obj).f4240a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f4240a.hashCode();
        }

        public final String toString() {
            return irl.a(new StringBuilder("Options(imageLabels="), this.f4240a, ')');
        }
    }

    public fq5(String str, String str2, a aVar) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "imageBase64");
        Intrinsics.checkNotNullParameter(aVar, "options");
        this.f4239a = str;
        this.b = str2;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq5)) {
            return false;
        }
        fq5 fq5 = (fq5) obj;
        if (Intrinsics.areEqual(this.f4239a, fq5.f4239a) && Intrinsics.areEqual(this.b, fq5.b) && Intrinsics.areEqual(this.c, fq5.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, this.f4239a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "DocConvertRequestBean(type=" + this.f4239a + ", imageBase64=" + this.b + ", options=" + this.c + ')';
    }
}
