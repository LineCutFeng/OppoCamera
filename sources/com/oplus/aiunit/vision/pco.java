package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.olivesdk.view.Event;
import com.oplus.gallery.olivesdk.view.OliveState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class pco {

    /* renamed from: a  reason: collision with root package name */
    public final OliveState f8438a;
    public final OliveState b;
    public final Event c;
    public final Function0<Unit> d;

    public pco(OliveState oliveState, OliveState oliveState2, Event event, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(oliveState, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(oliveState2, TypedValues.TransitionType.S_TO);
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(function0, "func");
        this.f8438a = oliveState;
        this.b = oliveState2;
        this.c = event;
        this.d = function0;
    }

    public final boolean equals(Object obj) {
        pco pco;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pco) && this.f8438a == (pco = (pco) obj).f8438a && this.b == pco.b && this.c == pco.c && Intrinsics.areEqual(this.d, pco.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f8438a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StateProcess(from=" + this.f8438a + ", to=" + this.b + ", event=" + this.c + ", func=" + this.d + ')';
    }
}
