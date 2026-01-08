package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class rv6 extends Lambda implements Function0<String> {
    final /* synthetic */ double $toDegree;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rv6(double d) {
        super(0);
        this.$toDegree = d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRotate] degree=" + this.$toDegree;
    }
}
