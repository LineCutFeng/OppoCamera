package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingStatus.kt */
/* loaded from: classes10.dex */
public final class zde {

    /* renamed from: a  reason: collision with root package name */
    public final yde f12955a;
    public final OperatingType b;
    public final boolean c;

    public zde(yde yde, OperatingType operatingType, boolean z) {
        Intrinsics.checkNotNullParameter(yde, "record");
        Intrinsics.checkNotNullParameter(operatingType, "type");
        this.f12955a = yde;
        this.b = operatingType;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zde)) {
            return false;
        }
        zde zde = (zde) obj;
        if (Intrinsics.areEqual(this.f12955a, zde.f12955a) && this.b == zde.b && this.c == zde.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Boolean.hashCode(this.c) + ((hashCode + (this.f12955a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperatingRecordAction(record=");
        sb.append(this.f12955a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", render=");
        return lg2.c(sb, this.c, ')');
    }
}
