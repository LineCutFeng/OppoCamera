package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSection.kt */
/* loaded from: classes10.dex */
public final class grm extends Lambda implements Function0<String> {
    final /* synthetic */ ftm $uiBean;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public grm(ftm ftm) {
        super(0);
        this.$uiBean = ftm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onRecoverByClicked] uiBean: " + this.$uiBean;
    }
}
