package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.CacheType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IMediaCache.kt */
/* loaded from: classes9.dex */
public final class sv2 {

    /* renamed from: a  reason: collision with root package name */
    public final CacheType f10093a;
    public final long b;

    public sv2(CacheType cacheType, long j) {
        Intrinsics.checkNotNullParameter(cacheType, "type");
        this.f10093a = cacheType;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        sv2 sv2;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof sv2) && this.f10093a == (sv2 = (sv2) obj).f10093a && this.b == sv2.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f10093a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheUsage(type=");
        sb.append(this.f10093a);
        sb.append(", spaceUsed=");
        return mu7.a(sb, this.b, ')');
    }
}
