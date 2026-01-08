package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* compiled from: LottieResult.java */
/* loaded from: classes.dex */
public final class n1c<V> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final V f7408a;
    @Nullable
    public final Throwable b;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.y0c */
    /* JADX WARN: Multi-variable type inference failed */
    public n1c(y0c y0c) {
        this.f7408a = y0c;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1c)) {
            return false;
        }
        n1c n1c = (n1c) obj;
        V v = this.f7408a;
        if (v != null && v.equals(n1c.f7408a)) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || n1c.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7408a, this.b});
    }

    public n1c(Throwable th) {
        this.b = th;
        this.f7408a = null;
    }
}
