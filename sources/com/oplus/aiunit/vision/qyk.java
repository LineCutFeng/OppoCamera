package com.oplus.aiunit.vision;

import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlowMotionResult.kt */
/* loaded from: classes10.dex */
public final class qyk {

    /* renamed from: a  reason: collision with root package name */
    public int f9217a;
    public String b;
    public int c;
    public float d;
    public float e;
    public File f;
    public File g;

    public qyk() {
        this(0);
    }

    public final Map<String, Object> a() {
        String str;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("response_code", Integer.valueOf(this.f9217a));
        pairArr[1] = TuplesKt.to("response_error_msg", this.b);
        pairArr[2] = TuplesKt.to("response_state", Integer.valueOf(this.c));
        pairArr[3] = TuplesKt.to("response_progress", Float.valueOf(this.d));
        pairArr[4] = TuplesKt.to("response_result_multiple", Float.valueOf(this.e));
        File file = this.f;
        String str2 = null;
        if (file != null) {
            str = file.getAbsolutePath();
        } else {
            str = null;
        }
        pairArr[5] = TuplesKt.to("response_result_video_low", str);
        File file2 = this.g;
        if (file2 != null) {
            str2 = file2.getAbsolutePath();
        }
        pairArr[6] = TuplesKt.to("response_result_video_high", str2);
        return MapsKt.mapOf(pairArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qyk)) {
            return false;
        }
        qyk qyk = (qyk) obj;
        if (this.f9217a == qyk.f9217a && Intrinsics.areEqual(this.b, qyk.b) && this.c == qyk.c && Float.compare(this.d, qyk.d) == 0 && Float.compare(this.e, qyk.e) == 0 && Intrinsics.areEqual(this.f, qyk.f) && Intrinsics.areEqual(this.g, qyk.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = Integer.hashCode(this.f9217a) * 31;
        String str = this.b;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = ym4.a(this.e, ym4.a(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31), 31);
        File file = this.f;
        if (file == null) {
            i2 = 0;
        } else {
            i2 = file.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        File file2 = this.g;
        if (file2 != null) {
            i3 = file2.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        return "SlowMotionResult(code=" + this.f9217a + ", msg=" + this.b + ", type=" + this.c + ", progress=" + this.d + ", multiple=" + this.e + ", videoLow=" + this.f + ", videoHigh=" + this.g + ')';
    }

    public qyk(int i) {
        this.f9217a = 0;
        this.b = null;
        this.c = 0;
        this.d = 0.0f;
        this.e = 4.0f;
        this.f = null;
        this.g = null;
    }
}
