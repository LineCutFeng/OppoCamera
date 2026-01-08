package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SongByTagRequestParam.kt */
/* loaded from: classes11.dex */
public final class m0l {
    @SerializedName("category")

    /* renamed from: a  reason: collision with root package name */
    private String f6996a;
    @SerializedName("pageNum")
    private Integer b;
    @SerializedName("pageSize")
    private Integer c;

    public m0l() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0l)) {
            return false;
        }
        m0l m0l = (m0l) obj;
        if (Intrinsics.areEqual(this.f6996a, m0l.f6996a) && Intrinsics.areEqual(this.b, m0l.b) && Intrinsics.areEqual(this.c, m0l.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        String str = this.f6996a;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        Integer num = this.b;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Integer num2 = this.c;
        if (num2 != null) {
            i3 = num2.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SongByTagRequestParam(category=");
        sb.append(this.f6996a);
        sb.append(", pageNum=");
        sb.append(this.b);
        sb.append(", pageSize=");
        return wr3.b(sb, this.c, ')');
    }

    public m0l(String str, int i) {
        int i2 = null;
        str = (i & 1) != 0 ? null : str;
        int i3 = (i & 2) != 0 ? -1 : null;
        i2 = (i & 4) != 0 ? -1 : i2;
        this.f6996a = str;
        this.b = i3;
        this.c = i2;
    }
}
