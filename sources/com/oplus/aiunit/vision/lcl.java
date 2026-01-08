package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class lcl {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6710a;
    public final OplusEnvironment.StorageType b;

    public lcl(boolean z, OplusEnvironment.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        this.f6710a = z;
        this.b = storageType;
    }

    public final boolean equals(Object obj) {
        lcl lcl;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof lcl) && this.f6710a == (lcl = (lcl) obj).f6710a && this.b == lcl.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f6710a) * 31);
    }

    public final String toString() {
        return "StorageCheckingResult(isAvailable=" + this.f6710a + ", storageType=" + this.b + ')';
    }
}
