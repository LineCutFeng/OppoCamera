package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCacheKey.kt */
@Deprecated(message = "过时了，后续不对业务开放，仅业务内部使用，待改造", replaceWith = @ReplaceWith(expression = "使用缓存能力 ICachingAbility 替代", imports = {}))
/* loaded from: classes8.dex */
public final class ffn implements gic {

    /* renamed from: a  reason: collision with root package name */
    public final fue f4116a;
    public final CacheType b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final Rect g;

    public ffn(fue fue, CacheType cacheType, int i, long j, long j2, String str, Rect rect) {
        Intrinsics.checkNotNullParameter(fue, "filePath");
        Intrinsics.checkNotNullParameter(cacheType, "type");
        this.f4116a = fue;
        this.b = cacheType;
        this.c = i;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.g = rect;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final CacheType a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.gic
    public final String b() {
        return "";
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x0023: IGET  (r8v0 int A[REMOVE]) = (r10v1 android.graphics.Rect) android.graphics.Rect.left int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x002d: IGET  (r9v0 int A[REMOVE]) = (r10v1 android.graphics.Rect) android.graphics.Rect.top int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x0035: IGET  (r9v1 int A[REMOVE]) = (r10v1 android.graphics.Rect) android.graphics.Rect.right int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x003d: IGET  (r10v5 int A[REMOVE]) = (r10v1 android.graphics.Rect) android.graphics.Rect.bottom int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r6v0 long)] */
    @Override // com.oplus.aiunit.vision.gic
    public final byte[] c() {
        String str;
        fue fue = this.f4116a;
        String valueOf = String.valueOf(this.c);
        long j = this.d;
        String str2 = this.f;
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(valueOf, "type");
        long j2 = this.e;
        Rect rect = this.g;
        if (rect != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(rect.left);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rect.top);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rect.right);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rect.bottom);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(j2);
            str = sb.toString();
        } else {
            str = String.valueOf(j2);
        }
        return zk2.g(fue, j, valueOf, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffn)) {
            return false;
        }
        ffn ffn = (ffn) obj;
        if (Intrinsics.areEqual(this.f4116a, ffn.f4116a) && this.b == ffn.b && this.c == ffn.c && this.d == ffn.d && this.e == ffn.e && Intrinsics.areEqual(this.f, ffn.f) && Intrinsics.areEqual(this.g, ffn.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = u8b.a(this.e, u8b.a(this.d, l65.a(this.c, (this.b.hashCode() + (this.f4116a.hashCode() * 31)) * 31, 31), 31), 31);
        int i2 = 0;
        String str = this.f;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Rect rect = this.g;
        if (rect != null) {
            i2 = rect.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "VideoFrameCacheKey(filePath=" + this.f4116a + ", type=" + this.b + ", imageType=" + this.c + ", dateModifiedInSec=" + this.d + ", videoTimeMills=" + this.e + ", codecType=" + this.f + ", cropRect=" + this.g + ')';
    }
}
