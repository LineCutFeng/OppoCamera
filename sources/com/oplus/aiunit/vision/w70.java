package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Event;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingStateMachine.kt */
/* loaded from: classes10.dex */
public final class w70 extends p7l<State, Event> {
    public final LinkedHashMap c = new LinkedHashMap();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w70(State state) {
        super(state);
        Intrinsics.checkNotNullParameter(state, "initState");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.t9a] */
    @Override // com.oplus.aiunit.vision.p7l
    public final void c(Event event) {
        Event event2 = event;
        Intrinsics.checkNotNullParameter(event2, NotificationCompat.CATEGORY_EVENT);
        s7l s7l = (s7l) this.c.get(Integer.valueOf(Arrays.hashCode(new Enum[]{(State) this.b, event2})));
        if (s7l != null) {
            s7l.d.invoke();
            State state = s7l.b;
            Intrinsics.checkNotNullParameter(state, "value");
            if (!Intrinsics.areEqual(state, this.b)) {
                this.b = state;
            }
            b();
            return;
        }
        kg8.o("AiLightingStateMachine", "onEvent: the event: " + event2 + " cannot match stateProcess. current state: " + this.b, null);
    }

    public final void d(s7l<State, Event> s7l) {
        Intrinsics.checkNotNullParameter(s7l, "stateProcess");
        this.c.put(Integer.valueOf(Arrays.hashCode(new Enum[]{s7l.f9790a, s7l.c})), s7l);
    }
}
