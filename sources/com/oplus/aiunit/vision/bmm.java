package com.oplus.aiunit.vision;

import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackConfig.kt */
/* loaded from: classes9.dex */
public final class bmm {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, TypeToken<? extends znm<?>>> f2434a;
    public final dlm b;
    public final Function0<Map<String, String>> c;
    public final Function0<Boolean> d;

    public bmm() {
        this(null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bmm)) {
            return false;
        }
        bmm bmm = (bmm) obj;
        if (Intrinsics.areEqual(this.f2434a, bmm.f2434a) && Intrinsics.areEqual(this.b, bmm.b) && Intrinsics.areEqual(this.c, bmm.c) && Intrinsics.areEqual(this.d, bmm.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.b.hashCode();
        int hashCode2 = (this.c.hashCode() + ((hashCode + (this.f2434a.hashCode() * 31)) * 31)) * 31;
        Function0<Boolean> function0 = this.d;
        if (function0 == null) {
            i = 0;
        } else {
            i = function0.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        return "TrackConfig(classTypeMap=" + this.f2434a + ", trackAdapter=" + this.b + ", constantsFunc=" + this.c + ", netCheckFunc=" + this.d + ')';
    }

    public bmm(j75 j75, g41 g41, int i) {
        zlm zlm = null;
        Map<String, TypeToken<? extends znm<?>>> emptyMap = (i & 1) != 0 ? MapsKt.emptyMap() : null;
        dlm dlm = (i & 2) != 0 ? kkd.f6356a : j75;
        zlm = (i & 4) != 0 ? zlm.INSTANCE : zlm;
        Function0 function0 = (i & 8) != 0 ? amm.INSTANCE : g41;
        Intrinsics.checkNotNullParameter(emptyMap, "classTypeMap");
        Intrinsics.checkNotNullParameter(dlm, "trackAdapter");
        Intrinsics.checkNotNullParameter(zlm, "constantsFunc");
        this.f2434a = emptyMap;
        this.b = dlm;
        this.c = zlm;
        this.d = function0;
    }
}
