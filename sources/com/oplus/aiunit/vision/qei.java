package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.ICacheable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RamRecord.kt */
/* loaded from: classes9.dex */
public final class qei {

    /* renamed from: a  reason: collision with root package name */
    public final ICacheable f8957a;
    public long b;
    public final int c;

    public qei(ICacheable iCacheable, long j) {
        int contentSize = iCacheable.getContentSize();
        Intrinsics.checkNotNullParameter(iCacheable, "content");
        this.f8957a = iCacheable;
        this.b = j;
        this.c = contentSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qei)) {
            return false;
        }
        qei qei = (qei) obj;
        if (Intrinsics.areEqual(this.f8957a, qei.f8957a) && this.b == qei.b && this.c == qei.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + u8b.a(this.b, this.f8957a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RamRecord(content=");
        sb.append(this.f8957a);
        sb.append(", lastAccessTimeInMs=");
        sb.append(this.b);
        sb.append(", size=");
        return kj1.a(sb, this.c, ')');
    }
}
