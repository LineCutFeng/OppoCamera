package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EisInfo.kt */
/* loaded from: classes10.dex */
public final class l07 {
    @SerializedName("desc")

    /* renamed from: a  reason: collision with root package name */
    private final String f6564a = null;
    @SerializedName("cropRect")
    private final List<Integer> b = null;
    @SerializedName("eisCropFactor")
    private final List<Float> c = null;
    @SerializedName("videoOrientation")
    private final Integer d = null;
    @SerializedName("subVideoScaleFactor")
    private final Float e = null;
    @SerializedName("videoSize")
    private final List<Integer> f = null;
    @SerializedName("matrices")
    private final Map<String, List<Float>> g = null;
    @SerializedName("version")
    private final Integer h = null;

    public final List<Integer> a() {
        return this.b;
    }

    public final List<Float> b() {
        return this.c;
    }

    public final Map<String, List<Float>> c() {
        return this.g;
    }

    public final Float d() {
        return this.e;
    }

    public final Integer e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l07)) {
            return false;
        }
        l07 l07 = (l07) obj;
        if (Intrinsics.areEqual(this.f6564a, l07.f6564a) && Intrinsics.areEqual(this.b, l07.b) && Intrinsics.areEqual(this.c, l07.c) && Intrinsics.areEqual(this.d, l07.d) && Intrinsics.areEqual((Object) this.e, (Object) l07.e) && Intrinsics.areEqual(this.f, l07.f) && Intrinsics.areEqual(this.g, l07.g) && Intrinsics.areEqual(this.h, l07.h)) {
            return true;
        }
        return false;
    }

    public final List<Integer> f() {
        return this.f;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str = this.f6564a;
        int i8 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i9 = i * 31;
        List<Integer> list = this.b;
        if (list == null) {
            i2 = 0;
        } else {
            i2 = list.hashCode();
        }
        int i10 = (i9 + i2) * 31;
        List<Float> list2 = this.c;
        if (list2 == null) {
            i3 = 0;
        } else {
            i3 = list2.hashCode();
        }
        int i11 = (i10 + i3) * 31;
        Integer num = this.d;
        if (num == null) {
            i4 = 0;
        } else {
            i4 = num.hashCode();
        }
        int i12 = (i11 + i4) * 31;
        Float f = this.e;
        if (f == null) {
            i5 = 0;
        } else {
            i5 = f.hashCode();
        }
        int i13 = (i12 + i5) * 31;
        List<Integer> list3 = this.f;
        if (list3 == null) {
            i6 = 0;
        } else {
            i6 = list3.hashCode();
        }
        int i14 = (i13 + i6) * 31;
        Map<String, List<Float>> map = this.g;
        if (map == null) {
            i7 = 0;
        } else {
            i7 = map.hashCode();
        }
        int i15 = (i14 + i7) * 31;
        Integer num2 = this.h;
        if (num2 != null) {
            i8 = num2.hashCode();
        }
        return i15 + i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EisInfo(desc=");
        sb.append(this.f6564a);
        sb.append(", cropRect=");
        sb.append(this.b);
        sb.append(", eisCropFactor=");
        sb.append(this.c);
        sb.append(", videoOrientation=");
        sb.append(this.d);
        sb.append(", subVideoScaleFactor=");
        sb.append(this.e);
        sb.append(", videoSize=");
        sb.append(this.f);
        sb.append(", matrices=");
        sb.append(this.g);
        sb.append(", version=");
        return wr3.b(sb, this.h, ')');
    }
}
