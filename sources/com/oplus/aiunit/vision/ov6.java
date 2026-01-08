package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class ov6 extends Lambda implements Function0<String> {
    final /* synthetic */ dfi $ratioOption;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ov6(dfi dfi) {
        super(0);
        this.$ratioOption = dfi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRatioOptionChanged] ratioOption=" + this.$ratioOption;
    }
}
