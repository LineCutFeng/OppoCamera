package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCacheKey.kt */
/* loaded from: classes8.dex */
public final class pb9 implements gic {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f8416a;
    public final long b;
    public final CacheType c;

    public pb9(Uri uri, long j) {
        CacheType cacheType = CacheType.GROUP_PHOTO_FACE_BLOB_CACHE;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cacheType, "type");
        this.f8416a = uri;
        this.b = j;
        this.c = cacheType;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final CacheType a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final String b() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.gic
    public final byte[] c() {
        byte[] e = xw4.e(this.f8416a.getPath() + '+' + this.c + '+' + this.b);
        Intrinsics.checkNotNullExpressionValue(e, "getBytes(...)");
        return e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb9)) {
            return false;
        }
        pb9 pb9 = (pb9) obj;
        if (Intrinsics.areEqual(this.f8416a, pb9.f8416a) && this.b == pb9.b && this.c == pb9.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + u8b.a(this.b, this.f8416a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "GroupPhotoFaceCacheKey(uri=" + this.f8416a + ", version=" + this.b + ", type=" + this.c + ')';
    }
}
