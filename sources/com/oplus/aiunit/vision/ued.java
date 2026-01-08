package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* compiled from: MutablePair.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class ued<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public T f10775a;
    @Nullable
    public T b;

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        F f = pair.first;
        Object obj2 = this.f10775a;
        if (f == obj2 || (f != 0 && f.equals(obj2))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        S s = pair.second;
        Object obj3 = this.b;
        if (s == obj3 || (s != 0 && s.equals(obj3))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        T t = this.f10775a;
        int i2 = 0;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        T t2 = this.b;
        if (t2 != null) {
            i2 = t2.hashCode();
        }
        return i ^ i2;
    }

    public final String toString() {
        return "Pair{" + String.valueOf(this.f10775a) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + String.valueOf(this.b) + "}";
    }
}
