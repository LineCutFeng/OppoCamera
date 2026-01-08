package com.oplus.aiunit.vision;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShootLocation.kt */
/* loaded from: classes9.dex */
public final class njk {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public String f7622a;
    @JvmField
    public List<Pair<Integer, String>> b = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof njk)) {
            return false;
        }
        return Intrinsics.areEqual(this.f7622a, ((njk) obj).f7622a);
    }

    public final int hashCode() {
        String str = this.f7622a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        String str = this.f7622a;
        Intrinsics.checkNotNull(str);
        return str;
    }
}
