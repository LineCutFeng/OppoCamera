package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerTrackHelper.kt */
/* loaded from: classes10.dex */
public final class x9l {

    /* renamed from: a  reason: collision with root package name */
    public boolean f12022a;
    public final List<kal> b;

    public x9l(boolean z, List<kal> list) {
        Intrinsics.checkNotNullParameter(list, "stickerInfoList");
        this.f12022a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9l)) {
            return false;
        }
        x9l x9l = (x9l) obj;
        if (this.f12022a == x9l.f12022a && Intrinsics.areEqual(this.b, x9l.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f12022a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerInfoTrack(isValid=");
        sb.append(this.f12022a);
        sb.append(", stickerInfoList=");
        return irl.a(sb, this.b, ')');
    }
}
