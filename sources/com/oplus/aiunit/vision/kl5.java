package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.ICacheable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiskRecord.kt */
/* loaded from: classes9.dex */
public final class kl5 {

    /* renamed from: a  reason: collision with root package name */
    public final ICacheable f6368a;
    public long b;
    public final String c;
    public final int d;

    public kl5(ICacheable iCacheable, long j, String str) {
        Intrinsics.checkNotNullParameter(iCacheable, "content");
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f6368a = iCacheable;
        this.b = j;
        this.c = str;
        this.d = (int) new File(str).length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl5)) {
            return false;
        }
        kl5 kl5 = (kl5) obj;
        if (Intrinsics.areEqual(this.f6368a, kl5.f6368a) && this.b == kl5.b && Intrinsics.areEqual(this.c, kl5.c) && this.d == kl5.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + nl.b(this.c, u8b.a(this.b, this.f6368a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiskRecord(content=");
        sb.append(this.f6368a);
        sb.append(", lastAccessTimeInMs=");
        sb.append(this.b);
        sb.append(", filePath=");
        sb.append(this.c);
        sb.append(", size=");
        return kj1.a(sb, this.d, ')');
    }
}
