package com.oplus.aiunit.vision;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackEvent.kt */
/* loaded from: classes11.dex */
public final class jmm {

    /* renamed from: a  reason: collision with root package name */
    public final String f5958a;
    public final String b;

    public jmm(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "eventGroup");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        this.f5958a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(jmm.class, cls)) {
            return false;
        }
        if (obj != null) {
            jmm jmm = (jmm) obj;
            if (!(!Intrinsics.areEqual(this.f5958a, jmm.f5958a)) && !(!Intrinsics.areEqual(this.b, jmm.b))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.model.TrackEvent");
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f5958a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackEvent(eventGroup=");
        sb.append(this.f5958a);
        sb.append(", eventId=");
        return vdo.a(sb, this.b, ")");
    }
}
