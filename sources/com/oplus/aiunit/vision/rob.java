package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class rob implements uih {

    /* renamed from: a  reason: collision with root package name */
    public final nua f9559a;
    public final lgn b;
    public final kgn c;

    public rob(nua nua, lgn lgn, kgn kgn) {
        Intrinsics.checkNotNullParameter(nua, "coverMattingProduct");
        Intrinsics.checkNotNullParameter(lgn, "videoMattingProduct");
        Intrinsics.checkNotNullParameter(kgn, TtmlNode.TAG_METADATA);
        this.f9559a = nua;
        this.b = lgn;
        this.c = kgn;
    }

    @Override // com.oplus.aiunit.vision.uih
    public final lgn a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.uih
    public final nua b() {
        return this.f9559a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rob)) {
            return false;
        }
        rob rob = (rob) obj;
        if (Intrinsics.areEqual(this.f9559a, rob.f9559a) && Intrinsics.areEqual(this.b, rob.b) && Intrinsics.areEqual(this.c, rob.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f9559a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LivePhotoOutput(coverMattingProduct=" + this.f9559a + ", videoMattingProduct=" + this.b + ", metadata=" + this.c + ')';
    }

    public rob() {
        this(new nua(0), new lgn(0), new kgn(0));
    }
}
