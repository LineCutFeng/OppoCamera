package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class nj6 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasExpressionOpt;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nj6(boolean z) {
        super(0);
        this.$hasExpressionOpt = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<onFaceResolutionFinished> hasExpressionOpt=" + this.$hasExpressionOpt;
    }
}
