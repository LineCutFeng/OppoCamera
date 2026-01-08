package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransitionSection.kt */
/* loaded from: classes10.dex */
public final class nvm extends Lambda implements Function1<TransitionState, Unit> {
    final /* synthetic */ Function0<Unit> $func;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nvm(Function0<Unit> function0) {
        super(1);
        this.$func = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TransitionState transitionState) {
        invoke(transitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "it");
        if (transitionState == TransitionState.ENTER_END || transitionState == TransitionState.EXIT_END) {
            this.$func.invoke();
        }
    }
}
