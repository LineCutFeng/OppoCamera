package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SyncLinkTrackInfo.kt */
/* loaded from: classes9.dex */
public final class zml {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, String> f13061a;
    public final Map<String, String> b;
    public final String c;
    public final int d;

    public zml() {
        this(null, null, null, 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zml)) {
            return false;
        }
        zml zml = (zml) obj;
        if (Intrinsics.areEqual(this.f13061a, zml.f13061a) && Intrinsics.areEqual(this.b, zml.b) && Intrinsics.areEqual(this.c, zml.c) && this.d == zml.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        Map<String, String> map = this.f13061a;
        if (map == null) {
            i = 0;
        } else {
            i = map.hashCode();
        }
        int i4 = i * 31;
        Map<String, String> map2 = this.b;
        if (map2 == null) {
            i2 = 0;
        } else {
            i2 = map2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        String str = this.c;
        if (str != null) {
            i3 = str.hashCode();
        }
        return Integer.hashCode(this.d) + ((i5 + i3) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SyncLinkTrackInfo(recordMap=");
        sb.append(this.f13061a);
        sb.append(", assetMap=");
        sb.append(this.b);
        sb.append(", sdkReportInfo=");
        sb.append(this.c);
        sb.append(", resultCode=");
        return kj1.a(sb, this.d, ')');
    }

    public zml(HashMap hashMap, HashMap hashMap2, String str, int i, int i2) {
        hashMap = (i2 & 1) != 0 ? null : hashMap;
        hashMap2 = (i2 & 2) != 0 ? null : hashMap2;
        str = (i2 & 4) != 0 ? null : str;
        i = (i2 & 8) != 0 ? 0 : i;
        this.f13061a = hashMap;
        this.b = hashMap2;
        this.c = str;
        this.d = i;
    }
}
