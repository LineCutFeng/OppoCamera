package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurSection.kt */
/* loaded from: classes10.dex */
public final class y72 extends Lambda implements Function0<String> {
    final /* synthetic */ mp6 $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y72(mp6 mp6) {
        super(0);
        this.$state = mp6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onEditorResultStateChanged] state: " + this.$state;
    }
}
