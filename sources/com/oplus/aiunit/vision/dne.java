package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class dne extends Lambda implements Function0<String> {
    final /* synthetic */ lcj $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dne(lcj lcj) {
        super(0);
        this.$result = lcj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[notifyCollectIntentForResult] result code:");
        lcj lcj = this.$result;
        return wr3.b(sb, lcj != null ? Integer.valueOf(lcj.f6709a) : null, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
