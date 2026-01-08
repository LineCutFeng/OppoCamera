package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.Event;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.State;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RangeBarStateMachine.kt */
/* loaded from: classes10.dex */
public final class zei extends p7l<State, Event> {
    public final LinkedHashMap c = new LinkedHashMap();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zei(State state) {
        super(state);
        Intrinsics.checkNotNullParameter(state, "initState");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.t9a] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: State extends com.oplus.aiunit.vision.uma */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.p7l
    public final void c(Event event) {
        Event event2 = event;
        Intrinsics.checkNotNullParameter(event2, NotificationCompat.CATEGORY_EVENT);
        s7l s7l = (s7l) this.c.get(Integer.valueOf(Arrays.hashCode(new Enum[]{(State) this.b, event2})));
        if (s7l != null) {
            State state = s7l.b;
            Intrinsics.checkNotNullParameter(state, "value");
            if (!Intrinsics.areEqual(state, this.b)) {
                this.b = state;
            }
            kg8.b("RangeBarStateMachine", 3, "onEvent: " + event2 + " change state form: " + s7l.f9790a + ", to " + state);
            s7l.d.invoke();
            b();
            return;
        }
        Log.e("RangeBarStateMachine", "onEvent: the event: " + event2 + " cannot match stateProcess. current state: " + this.b);
    }

    public final void d(s7l<State, Event> s7l) {
        Intrinsics.checkNotNullParameter(s7l, "stateProcess");
        this.c.put(Integer.valueOf(Arrays.hashCode(new Enum[]{s7l.f9790a, s7l.c})), s7l);
    }
}
