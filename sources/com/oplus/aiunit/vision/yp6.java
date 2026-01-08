package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class yp6 extends Lambda implements Function0<String> {
    final /* synthetic */ int $playState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yp6(int i) {
        super(0);
        this.$playState = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[playState] change to:" + this.$playState;
    }
}
