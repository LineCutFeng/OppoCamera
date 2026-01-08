package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheOptions.kt */
/* loaded from: classes9.dex */
public final class zu2 {

    /* renamed from: a  reason: collision with root package name */
    public int f13138a;
    public final StorageType b;
    public final StorageQuality c;
    public final long d;
    public float e;

    public zu2(int i, StorageType storageType, StorageQuality storageQuality, long j, float f) {
        Intrinsics.checkNotNullParameter(storageType, "inStorageType");
        Intrinsics.checkNotNullParameter(storageQuality, "inStorageQuality");
        this.f13138a = i;
        this.b = storageType;
        this.c = storageQuality;
        this.d = j;
        this.e = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu2)) {
            return false;
        }
        zu2 zu2 = (zu2) obj;
        if (this.f13138a == zu2.f13138a && this.b == zu2.b && this.c == zu2.c && this.d == zu2.d && Float.compare(this.e, zu2.e) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return Float.hashCode(this.e) + u8b.a(this.d, (hashCode2 + ((hashCode + (Integer.hashCode(this.f13138a) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheOptions(inThumbnailType=");
        sb.append(this.f13138a);
        sb.append(", inStorageType=");
        sb.append(this.b);
        sb.append(", inStorageQuality=");
        sb.append(this.c);
        sb.append(", inFrameAtTime=");
        sb.append(this.d);
        sb.append(", inBlurRadius=");
        return tue.b(sb, this.e, ')');
    }

    public /* synthetic */ zu2(int i, StorageType storageType, StorageQuality storageQuality, long j, float f, int i2) {
        this(i, (i2 & 2) != 0 ? StorageType.MEMORY_AND_DISK : storageType, (i2 & 4) != 0 ? StorageQuality.NOT_CARE : storageQuality, (i2 & 8) != 0 ? 0 : j, (i2 & 16) != 0 ? 0.0f : f);
    }
}
