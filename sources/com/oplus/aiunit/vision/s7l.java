package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.t9a;
import com.oplus.aiunit.vision.uma;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StateMachine.kt */
/* loaded from: classes10.dex */
public final class s7l<State extends uma, Event extends t9a> {

    /* renamed from: a  reason: collision with root package name */
    public final State f9790a;
    public final State b;
    public final Event c;
    public final Function0<Unit> d;

    public s7l(State state, State state2, Event event, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(state, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(state2, TypedValues.TransitionType.S_TO);
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(function0, "func");
        this.f9790a = state;
        this.b = state2;
        this.c = event;
        this.d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s7l)) {
            return false;
        }
        s7l s7l = (s7l) obj;
        if (Intrinsics.areEqual(this.f9790a, s7l.f9790a) && Intrinsics.areEqual(this.b, s7l.b) && Intrinsics.areEqual(this.c, s7l.c) && Intrinsics.areEqual(this.d, s7l.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f9790a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StateProcess(from=" + this.f9790a + ", to=" + this.b + ", event=" + this.c + ", func=" + this.d + ')';
    }
}
