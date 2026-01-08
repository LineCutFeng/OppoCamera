package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class p27 extends Lambda implements Function0<String> {
    final /* synthetic */ EliminateType $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p27(EliminateType eliminateType) {
        super(0);
        this.$type = eliminateType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyEliminateTypeChanged] type = " + this.$type;
    }
}
