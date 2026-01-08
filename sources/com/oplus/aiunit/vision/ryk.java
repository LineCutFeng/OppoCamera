package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlowMotionResult.kt */
/* loaded from: classes10.dex */
public final class ryk {
    public static final Map<String, Integer> h = MapsKt.mapOf(TuplesKt.to("response_code", 1), TuplesKt.to("response_error_msg", null));
    public static final Map<String, ?> i = MapsKt.mapOf(TuplesKt.to("response_code", 103), TuplesKt.to("response_error_msg", null));
    public static final Map<String, ?> j = MapsKt.mapOf(TuplesKt.to("response_code", 104), TuplesKt.to("response_error_msg", null));

    /* renamed from: a  reason: collision with root package name */
    public int f9697a;
    public String b;
    public int c;
    public float d;
    public float e;
    public String f;
    public String g;

    public ryk() {
        this(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.util.Map<java.lang.String, ?> r4) {
        /*
        // Method dump skipped, instructions count: 233
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ryk.a(java.util.Map):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ryk)) {
            return false;
        }
        ryk ryk = (ryk) obj;
        if (this.f9697a == ryk.f9697a && Intrinsics.areEqual(this.b, ryk.b) && this.c == ryk.c && Float.compare(this.d, ryk.d) == 0 && Float.compare(this.e, ryk.e) == 0 && Intrinsics.areEqual(this.f, ryk.f) && Intrinsics.areEqual(this.g, ryk.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3;
        int hashCode = Integer.hashCode(this.f9697a) * 31;
        String str = this.b;
        int i4 = 0;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int a2 = ym4.a(this.e, ym4.a(this.d, l65.a(this.c, (hashCode + i2) * 31, 31), 31), 31);
        String str2 = this.f;
        if (str2 == null) {
            i3 = 0;
        } else {
            i3 = str2.hashCode();
        }
        int i5 = (a2 + i3) * 31;
        String str3 = this.g;
        if (str3 != null) {
            i4 = str3.hashCode();
        }
        return i5 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlowMotionResult(code=");
        sb.append(this.f9697a);
        sb.append(", msg=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", progress=");
        sb.append(this.d);
        sb.append(", multiple=");
        sb.append(this.e);
        sb.append(", videoLow=");
        sb.append(this.f);
        sb.append(", videoHigh=");
        return q15.a(sb, this.g, ')');
    }

    public /* synthetic */ ryk(int i2) {
        this(0, null, 0, 0.0f, 4.0f, null, null);
    }

    public ryk(int i2, String str, int i3, float f, float f2, String str2, String str3) {
        this.f9697a = i2;
        this.b = str;
        this.c = i3;
        this.d = f;
        this.e = f2;
        this.f = str2;
        this.g = str3;
    }
}
