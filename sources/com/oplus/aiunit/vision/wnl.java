package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q7j;
import junit.framework.JUnit4TestAdapterCache;

/* compiled from: SynchronizedRunListener.java */
@q7j.a
/* loaded from: classes3.dex */
public final class wnl extends q7j {

    /* renamed from: a  reason: collision with root package name */
    public final q7j f11790a;
    public final Object b;

    public wnl(JUnit4TestAdapterCache.a aVar, r7j r7j) {
        this.f11790a = aVar;
        this.b = r7j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wnl)) {
            return false;
        }
        return this.f11790a.equals(((wnl) obj).f11790a);
    }

    public final int hashCode() {
        return this.f11790a.hashCode();
    }

    public final String toString() {
        return this.f11790a.toString() + " (with synchronization wrapper)";
    }
}
