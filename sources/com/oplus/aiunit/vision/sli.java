package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleOperation.kt */
/* loaded from: classes10.dex */
public final class sli extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isKeyguardLocked;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sli(boolean z) {
        super(0);
        this.$isKeyguardLocked = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateLockedPicturesTab] isKeyguardLocked = " + this.$isKeyguardLocked;
    }
}
