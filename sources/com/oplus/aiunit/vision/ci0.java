package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumSetInfo.kt */
/* loaded from: classes9.dex */
public final class ci0 {

    /* renamed from: a  reason: collision with root package name */
    public final List<a> f2804a;
    public final List<a> b;
    public final long c;

    public ci0(List<a> list, List<a> list2, long j) {
        Intrinsics.checkNotNullParameter(list, "normalAlbumList");
        Intrinsics.checkNotNullParameter(list2, "hideAlbumList");
        this.f2804a = list;
        this.b = list2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci0)) {
            return false;
        }
        ci0 ci0 = (ci0) obj;
        if (Intrinsics.areEqual(this.f2804a, ci0.f2804a) && Intrinsics.areEqual(this.b, ci0.b) && this.c == ci0.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ra3.a(this.b, this.f2804a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlbumSetInfo(normalAlbumList=");
        sb.append(this.f2804a);
        sb.append(", hideAlbumList=");
        sb.append(this.b);
        sb.append(", maxModifiedTime=");
        return mu7.a(sb, this.c, ')');
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ci0() {
        /*
            r5 = this;
            java.util.List r0 = java.util.Collections.emptyList()
            java.lang.String r1 = "emptyList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.util.List r2 = java.util.Collections.emptyList()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            r3 = 0
            r5.<init>(r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ci0.<init>():void");
    }
}
