package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class tsh extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $withAnimation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tsh(boolean z) {
        super(0);
        this.$withAnimation = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[mirrorHorizontal] withAnimation=" + this.$withAnimation;
    }
}
