package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ExportVideoToInternalDirTask.kt */
/* loaded from: classes10.dex */
public final class xk7 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<String> $eisData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xk7(Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$eisData = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getVideoEisParams] get eisData is " + this.$eisData.element;
    }
}
