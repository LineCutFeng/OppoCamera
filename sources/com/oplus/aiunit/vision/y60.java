package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Reason;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingProcessingResult.kt */
/* loaded from: classes10.dex */
public final class y60 {

    /* renamed from: a  reason: collision with root package name */
    public final State f12421a;
    public final Reason b;
    public final Map<String, Object> c;

    public y60(State state, Reason reason, HashMap hashMap) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f12421a = state;
        this.b = reason;
        this.c = hashMap;
    }

    public final boolean equals(Object obj) {
        y60 y60;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y60) && this.f12421a == (y60 = (y60) obj).f12421a && this.b == y60.b && Intrinsics.areEqual(this.c, y60.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f12421a.hashCode() * 31;
        int i2 = 0;
        Reason reason = this.b;
        if (reason == null) {
            i = 0;
        } else {
            i = reason.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        Map<String, Object> map = this.c;
        if (map != null) {
            i2 = map.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiLightingProcessingResult(state=");
        sb.append(this.f12421a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", extras=");
        return q15.b(sb, this.c, ')');
    }
}
