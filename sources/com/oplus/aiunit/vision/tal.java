package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerRecyclerViewConfig.kt */
/* loaded from: classes10.dex */
public final class tal {

    /* renamed from: a  reason: collision with root package name */
    public final sal f10265a;
    public final boolean b;

    public tal(sal sal, boolean z) {
        Intrinsics.checkNotNullParameter(sal, "stickerRecyclerViewConfig");
        this.f10265a = sal;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tal)) {
            return false;
        }
        tal tal = (tal) obj;
        if (Intrinsics.areEqual(this.f10265a, tal.f10265a) && this.b == tal.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f10265a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerRecyclerViewConfigData(stickerRecyclerViewConfig=");
        sb.append(this.f10265a);
        sb.append(", isUiConfigChanged=");
        return lg2.c(sb, this.b, ')');
    }
}
