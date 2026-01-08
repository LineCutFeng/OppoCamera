package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewExposureData.kt */
/* loaded from: classes9.dex */
public final class yln {
    @SerializedName("item_type")

    /* renamed from: a  reason: collision with root package name */
    private String f12607a;
    @SerializedName("item_id")
    private String b;
    @SerializedName("position")
    private int c;
    @SerializedName("expose_cnt")
    private int d;

    public yln() {
        this(null, null, -1);
    }

    public final int a() {
        return this.d;
    }

    public final void b(int i) {
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yln)) {
            return false;
        }
        yln yln = (yln) obj;
        if (Intrinsics.areEqual(this.f12607a, yln.f12607a) && Intrinsics.areEqual(this.b, yln.b) && this.c == yln.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f12607a;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return Integer.hashCode(this.c) + ((i3 + i2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewExposureData(itemType=");
        sb.append(this.f12607a);
        sb.append(", itemId=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append(this.c);
        sb.append(", exposeCount=");
        return kj1.a(sb, this.d, ')');
    }

    public yln(String str, String str2, int i) {
        this.f12607a = str;
        this.b = str2;
        this.c = i;
    }
}
