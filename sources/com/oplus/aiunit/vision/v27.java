package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class v27 extends Lambda implements Function0<String> {
    final /* synthetic */ EliminateState $eliminateState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v27(EliminateState eliminateState) {
        super(0);
        this.$eliminateState = eliminateState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePasserbyEliminateEffect eliminateState:" + this.$eliminateState;
    }
}
