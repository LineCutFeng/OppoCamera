package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IParameterizeAbility.kt */
/* loaded from: classes9.dex */
public final class ose {

    /* renamed from: a  reason: collision with root package name */
    public final pse f8206a;
    public final String b;

    public ose(pse pse, String str) {
        Intrinsics.checkNotNullParameter(pse, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(str, "record");
        this.f8206a = pse;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ose)) {
            return false;
        }
        ose ose = (ose) obj;
        if (Intrinsics.areEqual(this.f8206a, ose.f8206a) && Intrinsics.areEqual(this.b, ose.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f8206a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParametricExtendDataInfo(entity=");
        sb.append(this.f8206a);
        sb.append(", record=");
        return q15.a(sb, this.b, ')');
    }
}
