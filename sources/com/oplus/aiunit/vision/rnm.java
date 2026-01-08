package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackRequest.kt */
/* loaded from: classes11.dex */
public final class rnm {

    /* renamed from: a  reason: collision with root package name */
    public final String f9555a;
    public final Map<String, String> b;
    public final Map<String, String> c;
    public final Map<String, Object> d;
    public final byte[] e;
    public final String f;
    public final String g;

    /* compiled from: TrackRequest.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        public byte[] d;
        public String f;

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashMap f9556a = new LinkedHashMap();
        public final LinkedHashMap b = new LinkedHashMap();
        public final LinkedHashMap c = new LinkedHashMap();
        public String e = "POST";

        public static void c(a aVar) {
            LinkedHashMap linkedHashMap = aVar.c;
            linkedHashMap.put("CONNECT_TIME_OUT", 5000);
            linkedHashMap.put("READ_TIME_OUT", 5000);
            linkedHashMap.put("WRITE_TIME_OUT", 5000);
        }

        public final void a(String str, String str2) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            Intrinsics.checkParameterIsNotNull(str2, "value");
            this.f9556a.put(str, str2);
        }

        public final rnm b(String str) {
            Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_URL);
            return new rnm(str, this.f9556a, this.b, this.c, this.d, this.e, this.f);
        }
    }

    public rnm(String str, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, byte[] bArr, String str2, String str3) {
        Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkParameterIsNotNull(linkedHashMap, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
        Intrinsics.checkParameterIsNotNull(linkedHashMap2, "params");
        Intrinsics.checkParameterIsNotNull(linkedHashMap3, "configs");
        Intrinsics.checkParameterIsNotNull(str2, "requestMethod");
        this.f9555a = str;
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = linkedHashMap3;
        this.e = bArr;
        this.f = str2;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rnm)) {
            return false;
        }
        rnm rnm = (rnm) obj;
        if (!Intrinsics.areEqual(this.f9555a, rnm.f9555a) || !Intrinsics.areEqual(this.b, rnm.b) || !Intrinsics.areEqual(this.c, rnm.c) || !Intrinsics.areEqual(this.d, rnm.d) || !Intrinsics.areEqual(this.e, rnm.e) || !Intrinsics.areEqual(this.f, rnm.f) || !Intrinsics.areEqual(this.g, rnm.g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        String str = this.f9555a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i8 = i * 31;
        Map<String, String> map = this.b;
        if (map != null) {
            i2 = map.hashCode();
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        Map<String, String> map2 = this.c;
        if (map2 != null) {
            i3 = map2.hashCode();
        } else {
            i3 = 0;
        }
        int i10 = (i9 + i3) * 31;
        Map<String, Object> map3 = this.d;
        if (map3 != null) {
            i4 = map3.hashCode();
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        byte[] bArr = this.e;
        if (bArr != null) {
            i5 = Arrays.hashCode(bArr);
        } else {
            i5 = 0;
        }
        int i12 = (i11 + i5) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i6 = str2.hashCode();
        } else {
            i6 = 0;
        }
        int i13 = (i12 + i6) * 31;
        String str3 = this.g;
        if (str3 != null) {
            i7 = str3.hashCode();
        }
        return i13 + i7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackRequest(url=");
        sb.append(this.f9555a);
        sb.append(", header=");
        sb.append(this.b);
        sb.append(", params=");
        sb.append(this.c);
        sb.append(", configs=");
        sb.append(this.d);
        sb.append(", body=");
        tb.b(this.e, sb, ", requestMethod=");
        sb.append(this.f);
        sb.append(", sign=");
        return vdo.a(sb, this.g, ")");
    }
}
