package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final class c5o extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isEventSuccess;
    final /* synthetic */ q4o $stateEvent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c5o(q4o q4o, boolean z) {
        super(0);
        this.$stateEvent = q4o;
        this.$isEventSuccess = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onHandleRepliedEvent] slot:turn board ");
        d dVar = this.$stateEvent.f10242a;
        sb.append(dVar != null ? Integer.valueOf(dVar.b) : null);
        sb.append(' ');
        sb.append(this.$isEventSuccess ? "success" : "failed");
        sb.append(", reply=");
        sb.append(this.$stateEvent);
        return sb.toString();
    }
}
