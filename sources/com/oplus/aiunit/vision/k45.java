package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataManager.kt */
/* loaded from: classes8.dex */
public final class k45 extends Lambda implements Function0<String> {
    final /* synthetic */ fue $path;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k45(fue fue) {
        super(0);
        this.$path = fue;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getSupportedOperations, mediaObject is null! path = " + this.$path;
    }
}
