package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.ActivityItem;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicViewData.kt */
/* loaded from: classes10.dex */
public final class du extends n06 {
    public final ActivityItem b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public du(ActivityItem activityItem) {
        super(activityItem);
        Intrinsics.checkNotNullParameter(activityItem, "data");
        this.b = activityItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof du) && Intrinsics.areEqual(this.b, ((du) obj).b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ActivityViewData(data=" + this.b + ')';
    }
}
