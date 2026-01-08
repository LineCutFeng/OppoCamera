package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class m10 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $upgrade;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m10(boolean z) {
        super(0);
        this.$upgrade = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addInnerStyle]: upgrade->" + this.$upgrade;
    }
}
