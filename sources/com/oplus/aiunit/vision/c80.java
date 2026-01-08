package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Reason;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class c80 implements wma {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d80 f2677a;

    public /* synthetic */ c80(d80 d80) {
        this.f2677a = d80;
    }

    @Override // com.oplus.aiunit.vision.wma
    public final void a(uma uma) {
        ie7 ie7;
        State state = (State) uma;
        d80 d80 = this.f2677a;
        Intrinsics.checkNotNullParameter(d80, "this$0");
        Intrinsics.checkNotNullParameter(state, "it");
        if (state == State.STATE_ERROR && d80.k == Reason.CANCELLED_BY_USER && (ie7 = d80.n) != null) {
            ie7.a(false, true);
        }
    }
}
