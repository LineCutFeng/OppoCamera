package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairState;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairStatus.kt */
/* loaded from: classes10.dex */
public final class pf {

    /* renamed from: a  reason: collision with root package name */
    public final AIRepairState f8477a;
    public final AIRepairType b;
    public final Map<String, Object> c;

    public pf(AIRepairState aIRepairState, AIRepairType aIRepairType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(aIRepairState, "state");
        Intrinsics.checkNotNullParameter(aIRepairType, "repairType");
        Intrinsics.checkNotNullParameter(map, "data");
        this.f8477a = aIRepairState;
        this.b = aIRepairType;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        pf pfVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pf) && this.f8477a == (pfVar = (pf) obj).f8477a && this.b == pfVar.b && Intrinsics.areEqual(this.c, pfVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f8477a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIRepairStatus(state=");
        sb.append(this.f8477a);
        sb.append(", repairType=");
        sb.append(this.b);
        sb.append(", data=");
        return q15.b(sb, this.c, ')');
    }
}
