package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.download.networkrequest.CacheType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkCache.kt */
/* loaded from: classes9.dex */
public final class du2 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3414a;
    public final String b;
    public final CacheType c;

    public du2() {
        this(0);
    }

    public final boolean equals(Object obj) {
        du2 du2;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof du2) && this.f3414a == (du2 = (du2) obj).f3414a && Intrinsics.areEqual(this.b, du2.b) && this.c == du2.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, Boolean.hashCode(this.f3414a) * 31, 31);
        CacheType cacheType = this.c;
        if (cacheType == null) {
            i = 0;
        } else {
            i = cacheType.hashCode();
        }
        return b + i;
    }

    public final String toString() {
        return "CacheConfig(cacheEnable=" + this.f3414a + ", cacheKey=" + this.b + ", cacheType=" + this.c + ')';
    }

    public /* synthetic */ du2(int i) {
        this(false, "", null);
    }

    public du2(boolean z, String str, CacheType cacheType) {
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        this.f3414a = z;
        this.b = str;
        this.c = cacheType;
    }
}
