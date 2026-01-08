package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DnsRequest.kt */
/* loaded from: classes6.dex */
public final class np5 {
    public final kp5 c;
    public final String d;
    public final String b = "";
    public boolean e = false;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f7694a = new LinkedHashMap();

    public np5(kp5 kp5, String str) {
        Intrinsics.checkNotNullParameter("", "id");
        Intrinsics.checkNotNullParameter(kp5, "dnsIndex");
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        this.c = kp5;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof np5)) {
            return false;
        }
        np5 np5 = (np5) obj;
        if (!Intrinsics.areEqual(this.b, np5.b) || !Intrinsics.areEqual(this.c, np5.c) || !Intrinsics.areEqual(this.d, np5.d) || this.e != np5.e) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        kp5 kp5 = this.c;
        if (kp5 != null) {
            i2 = kp5.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        int i6 = (i5 + i3) * 31;
        boolean z = this.e;
        if (z) {
            z = true;
        }
        int i7 = z ? 1 : 0;
        int i8 = z ? 1 : 0;
        int i9 = z ? 1 : 0;
        return i6 + i7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DnsRequest(id=");
        sb.append(this.b);
        sb.append(", dnsIndex=");
        sb.append(this.c);
        sb.append(", url=");
        sb.append(this.d);
        sb.append(", isHttpRetry=");
        return c21.b(sb, this.e, ")");
    }
}
