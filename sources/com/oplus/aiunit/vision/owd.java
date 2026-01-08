package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCacheKey.kt */
/* loaded from: classes8.dex */
public final class owd implements gic {

    /* renamed from: a  reason: collision with root package name */
    public final fue f8257a;
    public final long b;

    public owd(fue fue, long j) {
        Intrinsics.checkNotNullParameter(fue, "filePath");
        this.f8257a = fue;
        this.b = j;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final CacheType a() {
        return CacheType.OLIVE_CONTENT_INFO_CACHE;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final String b() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.gic
    public final byte[] c() {
        return zk2.h(this.f8257a, this.b, CacheType.OLIVE_CONTENT_INFO_CACHE.toString(), null, 24);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof owd)) {
            return false;
        }
        owd owd = (owd) obj;
        if (Intrinsics.areEqual(this.f8257a, owd.f8257a) && this.b == owd.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f8257a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OliveContentInfoCacheKey(filePath=");
        sb.append(this.f8257a);
        sb.append(", dateModifiedInSec=");
        return mu7.a(sb, this.b, ')');
    }
}
