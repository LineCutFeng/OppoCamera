package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCacheKey.kt */
/* loaded from: classes8.dex */
public final class ksb implements gic {

    /* renamed from: a  reason: collision with root package name */
    public final Size f6451a;
    public final fue b;
    public final long c;
    public final int d;
    public final CacheType e;

    public ksb(Size size, fue fue, long j, int i, CacheType cacheType) {
        Intrinsics.checkNotNullParameter(size, "baseSize");
        Intrinsics.checkNotNullParameter(fue, "filePath");
        Intrinsics.checkNotNullParameter(cacheType, "type");
        this.f6451a = size;
        this.b = fue;
        this.c = j;
        this.d = i;
        this.e = cacheType;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final CacheType a() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final String b() {
        return "";
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: android.util.Size : 0x000f: IGET  (r5v0 android.util.Size A[REMOVE]) = (r6v0 'this' com.oplus.aiunit.vision.ksb A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.ksb.a android.util.Size), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x0019: IGET  (r6v1 int A[REMOVE]) = (r6v0 'this' com.oplus.aiunit.vision.ksb A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.ksb.d int)] */
    @Override // com.oplus.aiunit.vision.gic
    public final byte[] c() {
        fue fue = this.b;
        long j = this.c;
        String obj = this.e.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6451a);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.d);
        return zk2.h(fue, j, obj, sb.toString(), 16);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksb)) {
            return false;
        }
        ksb ksb = (ksb) obj;
        if (Intrinsics.areEqual(this.f6451a, ksb.f6451a) && Intrinsics.areEqual(this.b, ksb.b) && this.c == ksb.c && this.d == ksb.d && this.e == ksb.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.e.hashCode() + l65.a(this.d, u8b.a(this.c, (hashCode + (this.f6451a.hashCode() * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "LnsMediaCacheKey(baseSize=" + this.f6451a + ", filePath=" + this.b + ", dateModifiedInSec=" + this.c + ", rotation=" + this.d + ", type=" + this.e + ')';
    }

    public /* synthetic */ ksb(Size size, fue fue, long j, int i) {
        this(size, fue, j, i, CacheType.LIFT_AND_SHIFT_BLOB_CACHE);
    }
}
