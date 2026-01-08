package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.taskscheduling.monitor.MonitorEventName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MonitorEvent.kt */
/* loaded from: classes9.dex */
public final class v3d {

    /* renamed from: a  reason: collision with root package name */
    public final MonitorEventName f11086a;
    public final Object b;

    public v3d(MonitorEventName monitorEventName, Long l) {
        Intrinsics.checkNotNullParameter(monitorEventName, "eventName");
        Intrinsics.checkNotNullParameter(l, "value");
        this.f11086a = monitorEventName;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        v3d v3d;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v3d) && this.f11086a == (v3d = (v3d) obj).f11086a && Intrinsics.areEqual(this.b, v3d.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f11086a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MonitorEvent(eventName=");
        sb.append(this.f11086a);
        sb.append(", value=");
        return hsd.a(sb, this.b, ')');
    }
}
