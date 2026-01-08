package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.oplus.aiunit.vision.sie;
import java.security.MessageDigest;

/* compiled from: Options.java */
/* loaded from: classes5.dex */
public final class uie implements heb {
    public final CachedHashCodeArrayMap b = new CachedHashCodeArrayMap();

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        for (int i = 0; i < this.b.size(); i++) {
            sie sie = (sie) this.b.keyAt(i);
            V valueAt = this.b.valueAt(i);
            sie.b<T> bVar = sie.b;
            if (sie.d == null) {
                sie.d = sie.c.getBytes(heb.f5032a);
            }
            bVar.a(sie.d, valueAt, messageDigest);
        }
    }

    @Nullable
    public final <T> T c(@NonNull sie<T> sie) {
        CachedHashCodeArrayMap cachedHashCodeArrayMap = this.b;
        if (cachedHashCodeArrayMap.containsKey(sie)) {
            return (T) cachedHashCodeArrayMap.get(sie);
        }
        return sie.f9937a;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        if (obj instanceof uie) {
            return this.b.equals(((uie) obj).b);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.b + '}';
    }
}
