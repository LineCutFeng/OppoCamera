package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class rgn implements uih {

    /* renamed from: a  reason: collision with root package name */
    public final lgn f9477a;
    public final kgn b;

    public rgn(lgn lgn, kgn kgn) {
        Intrinsics.checkNotNullParameter(lgn, "mattingProduct");
        Intrinsics.checkNotNullParameter(kgn, TtmlNode.TAG_METADATA);
        this.f9477a = lgn;
        this.b = kgn;
    }

    @Override // com.oplus.aiunit.vision.uih
    public final lgn a() {
        return this.f9477a;
    }

    @Override // com.oplus.aiunit.vision.uih
    public final nua b() {
        return xhh.f12123a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rgn)) {
            return false;
        }
        rgn rgn = (rgn) obj;
        if (Intrinsics.areEqual(this.f9477a, rgn.f9477a) && Intrinsics.areEqual(this.b, rgn.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f9477a.hashCode() * 31);
    }

    public final String toString() {
        return "VideoOutput(mattingProduct=" + this.f9477a + ", metadata=" + this.b + ')';
    }

    public rgn() {
        this(new lgn(0), new kgn(0));
    }
}
