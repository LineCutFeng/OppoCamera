package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.cache.diskcache.Item;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class w62 {

    /* renamed from: a  reason: collision with root package name */
    public final int f11574a;
    public final int b;
    public final HashMap<Long, Item> c;

    public w62() {
        throw null;
    }

    public w62(int i, int i2) {
        HashMap<Long, Item> hashMap = new HashMap<>();
        Intrinsics.checkNotNullParameter(hashMap, "itemMap");
        this.f11574a = i;
        this.b = i2;
        this.c = hashMap;
    }

    public final boolean equals(Object obj) {
        w62 w62;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof w62) && this.f11574a == (w62 = (w62) obj).f11574a && this.b == w62.b && Intrinsics.areEqual(this.c, w62.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + l65.a(this.b, Integer.hashCode(this.f11574a) * 31, 31);
    }

    public final String toString() {
        return "BlockData(dateKey=" + this.f11574a + ", blockIndexInNode=" + this.b + ", itemMap=" + this.c + ')';
    }
}
