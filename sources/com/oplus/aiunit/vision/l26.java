package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditItemData.kt */
/* loaded from: classes10.dex */
public final class l26 {

    /* renamed from: a  reason: collision with root package name */
    public final ResolveInfo f6593a;
    public final ys b;

    public l26(ResolveInfo resolveInfo, ys ysVar) {
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        Intrinsics.checkNotNullParameter(ysVar, "actionSendItemInfo");
        this.f6593a = resolveInfo;
        this.b = ysVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l26)) {
            return false;
        }
        l26 l26 = (l26) obj;
        if (Intrinsics.areEqual(this.f6593a, l26.f6593a) && Intrinsics.areEqual(this.b, l26.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f6593a.hashCode() * 31);
    }

    public final String toString() {
        return "EditItemData(resolveInfo=" + this.f6593a + ", actionSendItemInfo=" + this.b + ')';
    }
}
