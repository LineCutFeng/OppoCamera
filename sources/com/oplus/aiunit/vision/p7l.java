package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.t9a;
import com.oplus.aiunit.vision.uma;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StateMachine.kt */
@SourceDebugExtension({"SMAP\nStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateMachine.kt\ncom/oplus/gallery/photoeditor/statemachine/StateMachine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1855#2,2:93\n*S KotlinDebug\n*F\n+ 1 StateMachine.kt\ncom/oplus/gallery/photoeditor/statemachine/StateMachine\n*L\n53#1:93,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class p7l<State extends uma, Event extends t9a> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f8375a = new LinkedHashSet();
    public State b;

    public p7l(State state) {
        Intrinsics.checkNotNullParameter(state, "initState");
        this.b = state;
    }

    public final void a(Event event) {
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        c(event);
    }

    public final void b() {
        for (wma wma : this.f8375a) {
            wma.a(this.b);
        }
    }

    public abstract void c(Event event);
}
