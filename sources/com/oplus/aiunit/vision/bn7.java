package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCacheKey.kt */
@Deprecated(message = "过时了，后续不对业务开放，仅业务内部使用，待改造", replaceWith = @ReplaceWith(expression = "使用缓存能力 ICachingAbility 替代", imports = {}))
/* loaded from: classes8.dex */
public final class bn7 implements gic {

    /* renamed from: a  reason: collision with root package name */
    public final fue f2440a;
    public final CacheType b;
    public final long c;
    public final long d;

    public bn7(fue fue, CacheType cacheType, long j, long j2) {
        Intrinsics.checkNotNullParameter(fue, "filePath");
        Intrinsics.checkNotNullParameter(cacheType, "type");
        this.f2440a = fue;
        this.b = cacheType;
        this.c = j;
        this.d = j2;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final CacheType a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final String b() {
        return "";
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: com.oplus.aiunit.vision.fue : 0x0005: IGET  (r1v0 com.oplus.aiunit.vision.fue A[REMOVE]) = (r4v0 'this' com.oplus.aiunit.vision.bn7 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.bn7.a com.oplus.aiunit.vision.fue), ('+' char), (wrap: long : 0x000f: IGET  (r2v0 long A[REMOVE]) = (r4v0 'this' com.oplus.aiunit.vision.bn7 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.bn7.c long), ('+' char), (wrap: long : 0x0017: IGET  (r1v2 long A[REMOVE]) = (r4v0 'this' com.oplus.aiunit.vision.bn7 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.bn7.d long)] */
    @Override // com.oplus.aiunit.vision.gic
    public final byte[] c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2440a);
        sb.append('+');
        sb.append(this.c);
        sb.append('+');
        sb.append(this.d);
        byte[] e = xw4.e(sb.toString());
        Intrinsics.checkNotNullExpressionValue(e, "getBytes(...)");
        return e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bn7)) {
            return false;
        }
        bn7 bn7 = (bn7) obj;
        if (Intrinsics.areEqual(this.f2440a, bn7.f2440a) && this.b == bn7.b && this.c == bn7.c && this.d == bn7.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Long.hashCode(this.d) + u8b.a(this.c, (hashCode + (this.f2440a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceCacheKey(filePath=");
        sb.append(this.f2440a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", personId=");
        sb.append(this.c);
        sb.append(", dateModifiedInSec=");
        return mu7.a(sb, this.d, ')');
    }
}
