package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: AssetMetadataAccessor.kt */
/* loaded from: classes9.dex */
public final class gm7 extends Lambda implements Function0<String> {
    final /* synthetic */ Object $data;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gm7(Object obj) {
        super(0);
        this.$data = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "parseUltraHdrInfo, failed. data.class:" + Reflection.getOrCreateKotlinClass(this.$data.getClass());
    }
}
