package com.oplus.aiunit.vision;

import android.util.Size;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class kgn {

    /* renamed from: a  reason: collision with root package name */
    public final List<ehm> f6305a;
    public final int b;
    public final int c;
    public final Size d;

    public kgn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kgn)) {
            return false;
        }
        kgn kgn = (kgn) obj;
        if (Intrinsics.areEqual(this.f6305a, kgn.f6305a) && this.b == kgn.b && this.c == kgn.c && Intrinsics.areEqual(this.d, kgn.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + l65.a(this.c, l65.a(this.b, this.f6305a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "VideoMattingMetadata(timestamps=" + this.f6305a + ", frameRate=" + this.b + ", bitrate=" + this.c + ", resolution=" + this.d + ')';
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.ehm> */
    /* JADX WARN: Multi-variable type inference failed */
    public kgn(List<? extends ehm> list, int i, int i2, Size size) {
        Intrinsics.checkNotNullParameter(list, "timestamps");
        Intrinsics.checkNotNullParameter(size, "resolution");
        this.f6305a = list;
        this.b = i;
        this.c = i2;
        this.d = size;
    }

    public /* synthetic */ kgn(int i) {
        this(CollectionsKt.emptyList(), -1, -1, new Size(-1, -1));
    }
}
