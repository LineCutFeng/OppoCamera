package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RepairVM.kt */
/* loaded from: classes10.dex */
public final class wti extends Lambda implements Function0<String> {
    final /* synthetic */ mp6 $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wti(mp6 mp6) {
        super(0);
        this.$result = mp6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onEditorResultChange] result: " + this.$result;
    }
}
