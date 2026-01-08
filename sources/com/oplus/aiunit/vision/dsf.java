package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFragment.kt */
/* loaded from: classes9.dex */
public final class dsf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isFromVideoEditor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dsf(boolean z) {
        super(0);
        this.$isFromVideoEditor = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initializeViewModel] isFromVideoEditor=" + this.$isFromVideoEditor;
    }
}
