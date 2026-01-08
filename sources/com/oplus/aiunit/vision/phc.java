package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaAigcMetaInfo.kt */
/* loaded from: classes10.dex */
public final class phc {
    @SerializedName("Label")

    /* renamed from: a  reason: collision with root package name */
    private final String f8508a;
    @SerializedName("ContentProducer")
    private final String b;
    @SerializedName("ProduceID")
    private final String c;
    @SerializedName("ReservedCode1")
    private final String d;
    @SerializedName("ContentPropagator")
    private final String e;
    @SerializedName("PropagateID")
    private final String f;
    @SerializedName("ReservedCode2")
    private final String g;

    public phc() {
        this(null, null, null, null, null, 127);
    }

    public final String a() {
        return this.c;
    }

    public final boolean b() {
        boolean z;
        boolean z2;
        String str = this.b;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof phc)) {
            return false;
        }
        phc phc = (phc) obj;
        if (Intrinsics.areEqual(this.f8508a, phc.f8508a) && Intrinsics.areEqual(this.b, phc.b) && Intrinsics.areEqual(this.c, phc.c) && Intrinsics.areEqual(this.d, phc.d) && Intrinsics.areEqual(this.e, phc.e) && Intrinsics.areEqual(this.f, phc.f) && Intrinsics.areEqual(this.g, phc.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str = this.f8508a;
        int i7 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i8 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i9 = (i8 + i2) * 31;
        String str3 = this.c;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i10 = (i9 + i3) * 31;
        String str4 = this.d;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int i11 = (i10 + i4) * 31;
        String str5 = this.e;
        if (str5 == null) {
            i5 = 0;
        } else {
            i5 = str5.hashCode();
        }
        int i12 = (i11 + i5) * 31;
        String str6 = this.f;
        if (str6 == null) {
            i6 = 0;
        } else {
            i6 = str6.hashCode();
        }
        int i13 = (i12 + i6) * 31;
        String str7 = this.g;
        if (str7 != null) {
            i7 = str7.hashCode();
        }
        return i13 + i7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaAigcMetaInfo(label=");
        sb.append(this.f8508a);
        sb.append(", contentProducer=");
        sb.append(this.b);
        sb.append(", produceId=");
        sb.append(this.c);
        sb.append(", reservedCode1=");
        sb.append(this.d);
        sb.append(", contentPropagator=");
        sb.append(this.e);
        sb.append(", propagateId=");
        sb.append(this.f);
        sb.append(", reservedCode2=");
        return q15.a(sb, this.g, ')');
    }

    public phc(String str, String str2, String str3, String str4, String str5, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        str5 = (i & 32) != 0 ? null : str5;
        this.f8508a = str;
        this.b = str2;
        this.c = str3;
        this.d = null;
        this.e = str4;
        this.f = str5;
        this.g = null;
    }
}
