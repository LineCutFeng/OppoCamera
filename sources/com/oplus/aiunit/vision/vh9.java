package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kh9;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class vh9 extends Lambda implements Function0<String> {
    final /* synthetic */ kh9.a $environment;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vh9(kh9.a aVar) {
        super(0);
        this.$environment = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int[] iArr = this.$environment.g;
        return nx9.a("[createEglEnvironment] EGL v", iArr[0], ".", iArr[1], " is initialized");
    }
}
