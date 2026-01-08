package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class lj6 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasFaceResolution;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lj6(boolean z) {
        super(0);
        this.$hasFaceResolution = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<onExpressionOptFinished> hasFaceResolution=" + this.$hasFaceResolution;
    }
}
