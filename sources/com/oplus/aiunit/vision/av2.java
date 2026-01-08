package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: CachePrepareOptions.kt */
/* loaded from: classes9.dex */
public final class av2 {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<a<qlc>> f2100a;
    public final IntRange b;
    public final HashSet<String> c;
    public final StorageType d;
    public final boolean e;

    public av2() {
        throw null;
    }

    public av2(WeakReference weakReference, IntRange intRange, HashSet hashSet, StorageType storageType, boolean z, int i) {
        intRange = (i & 2) != 0 ? IntRange.Companion.getEMPTY() : intRange;
        hashSet = (i & 4) != 0 ? new HashSet() : hashSet;
        storageType = (i & 8) != 0 ? StorageType.MEMORY_ONLY : storageType;
        z = (i & 16) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(weakReference, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(intRange, "range");
        Intrinsics.checkNotNullParameter(hashSet, "timeNodeSet");
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        this.f2100a = weakReference;
        this.b = intRange;
        this.c = hashSet;
        this.d = storageType;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof av2)) {
            return false;
        }
        av2 av2 = (av2) obj;
        if (Intrinsics.areEqual(this.f2100a, av2.f2100a) && Intrinsics.areEqual(this.b, av2.b) && Intrinsics.areEqual(this.c, av2.c) && this.d == av2.d && this.e == av2.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        return Boolean.hashCode(this.e) + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f2100a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CachePrepareOptions modelType=");
        a<qlc> aVar = this.f2100a.get();
        if (aVar != null) {
            str = aVar.getModelType();
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", timeNodeSet=");
        sb.append(this.c);
        sb.append(", storageType=");
        sb.append(this.d);
        return sb.toString();
    }
}
