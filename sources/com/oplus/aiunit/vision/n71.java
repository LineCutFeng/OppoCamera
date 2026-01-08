package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetMetadataAccessor.kt */
/* loaded from: classes9.dex */
public final class n71 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $msg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n71(Throwable th) {
        super(0);
        this.$msg = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return hb5.b(this.$msg, new StringBuilder("[getUhdrTransformData] get HdrTransformDataStruct error = "));
    }
}
