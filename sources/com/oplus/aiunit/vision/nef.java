package com.oplus.aiunit.vision;

import android.os.Messenger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseMaskTipsSection.kt */
/* loaded from: classes8.dex */
public final class nef extends Lambda implements Function0<String> {
    final /* synthetic */ Messenger $hostMessenger;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nef(Messenger messenger) {
        super(0);
        this.$hostMessenger = messenger;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[showMaskTipsIfNeeded] go, hostMessenger=" + this.$hostMessenger;
    }
}
