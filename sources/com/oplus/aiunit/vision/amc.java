package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaMetaDataExt.kt */
/* loaded from: classes8.dex */
public final class amc extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public amc(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return hbd.a("[extractMetadataFromMediaExtractor] failed: ", this.$it);
    }
}
