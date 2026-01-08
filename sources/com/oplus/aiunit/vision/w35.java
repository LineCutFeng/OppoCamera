package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: ITableOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class w35 {

    /* renamed from: a  reason: collision with root package name */
    public final LongRange f11538a;
    public final List<Pair<OperationType, Pair<ContentValues, ContentValues>>> b;

    public w35(ArrayList arrayList, LongRange longRange) {
        Intrinsics.checkNotNullParameter(longRange, "diffChangeTime");
        Intrinsics.checkNotNullParameter(arrayList, "diffValuesList");
        this.f11538a = longRange;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w35)) {
            return false;
        }
        w35 w35 = (w35) obj;
        if (Intrinsics.areEqual(this.f11538a, w35.f11538a) && Intrinsics.areEqual(this.b, w35.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f11538a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataDiffValuesSnapshot(diffChangeTime=");
        sb.append(this.f11538a);
        sb.append(", diffValuesList=");
        return irl.a(sb, this.b, ')');
    }
}
