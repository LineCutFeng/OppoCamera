package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicViewData.kt */
/* loaded from: classes10.dex */
public final class dim extends n06 {
    public final String b = "";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dim() {
        super("");
        Intrinsics.checkNotNullParameter("", "data");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof dim) && Intrinsics.areEqual(this.b, ((dim) obj).b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("TitleViewData(data="), this.b, ')');
    }
}
