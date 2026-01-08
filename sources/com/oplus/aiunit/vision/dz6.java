package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* compiled from: EffectiveAnimationResult.java */
/* loaded from: classes7.dex */
public final class dz6<V> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final V f3483a;
    @Nullable
    public final Throwable b;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.ky6 */
    /* JADX WARN: Multi-variable type inference failed */
    public dz6(ky6 ky6) {
        this.f3483a = ky6;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz6)) {
            return false;
        }
        dz6 dz6 = (dz6) obj;
        V v = this.f3483a;
        if (v != null && v.equals(dz6.f3483a)) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || dz6.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3483a, this.b});
    }

    public dz6(Throwable th) {
        this.b = th;
        this.f3483a = null;
    }
}
