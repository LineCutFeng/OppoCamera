package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCacheKey.kt */
@Deprecated(message = "过时了，后续不对业务开放，仅业务内部使用，待改造", replaceWith = @ReplaceWith(expression = "使用缓存能力 ICachingAbility 替代", imports = {}))
/* loaded from: classes8.dex */
public final class v8m implements gic {

    /* renamed from: a  reason: collision with root package name */
    public final fue f11142a;
    public final CacheType b;
    public final w8m c;
    public final long d;

    public v8m(fue fue, CacheType cacheType, w8m w8m, long j) {
        Intrinsics.checkNotNullParameter(fue, "filePath");
        Intrinsics.checkNotNullParameter(cacheType, "type");
        Intrinsics.checkNotNullParameter(w8m, "tile");
        this.f11142a = fue;
        this.b = cacheType;
        this.c = w8m;
        this.d = j;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final CacheType a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final String b() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.gic
    public final byte[] c() {
        fue fue = this.f11142a;
        long j = this.d;
        w8m w8m = this.c;
        Intrinsics.checkNotNullParameter(w8m, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("+" + w8m.f11604a);
        sb.append("+" + w8m.b);
        sb.append("+" + w8m.c);
        sb.append("+" + w8m.d);
        sb.append("+" + w8m.e);
        sb.append("+" + w8m.f);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(sb2, "customFiled");
        return zk2.h(fue, j, null, sb2, 16);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v8m)) {
            return false;
        }
        v8m v8m = (v8m) obj;
        if (Intrinsics.areEqual(this.f11142a, v8m.f11142a) && this.b == v8m.b && Intrinsics.areEqual(this.c, v8m.c) && this.d == v8m.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return Long.hashCode(this.d) + ((hashCode2 + ((hashCode + (this.f11142a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TileMediaCacheKey(filePath=");
        sb.append(this.f11142a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", tile=");
        sb.append(this.c);
        sb.append(", dateModifiedInSec=");
        return mu7.a(sb, this.d, ')');
    }
}
