package com.oplus.aiunit.vision;

import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiConfigFileParser.kt */
/* loaded from: classes8.dex */
public final class lfh extends Lambda implements Function0<String> {
    final /* synthetic */ IOException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lfh(IOException iOException) {
        super(0);
        this.$e = iOException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[PoiConfigFileParser] parseConfigFile error: " + this.$e.getMessage();
    }
}
