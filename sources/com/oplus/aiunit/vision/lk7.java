package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportVideoOperation.kt */
/* loaded from: classes8.dex */
public final class lk7 extends Lambda implements Function0<String> {
    final /* synthetic */ int $errCode;
    final /* synthetic */ String $errMsg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lk7(int i, String str) {
        super(0);
        this.$errCode = i;
        this.$errMsg = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "downloadOrigAndExportVideo, download fail , errCode is " + this.$errCode + ", errMsg is " + this.$errMsg;
    }
}
