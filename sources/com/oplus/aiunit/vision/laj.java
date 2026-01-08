package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveData.kt */
/* loaded from: classes10.dex */
public final class laj {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayMap<String, Object> f6685a;

    public laj() {
        this(new ArrayMap());
    }

    public final <T> T a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "logTag");
        return (T) e7c.a(this.f6685a, str, "SaveData_".concat(str2));
    }

    public final ArrayMap<String, Object> b() {
        return this.f6685a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof laj) && Intrinsics.areEqual(this.f6685a, ((laj) obj).f6685a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6685a.hashCode();
    }

    public final String toString() {
        return "SaveData(data=" + this.f6685a + ')';
    }

    public laj(ArrayMap<String, Object> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "data");
        this.f6685a = arrayMap;
    }
}
