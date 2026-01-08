package com.oplus.aiunit.vision;

import com.google.gson.JsonSyntaxException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudMediaFileSyncProcessor.kt */
/* loaded from: classes9.dex */
public final class ol3 extends Lambda implements Function0<String> {
    final /* synthetic */ JsonSyntaxException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ol3(JsonSyntaxException jsonSyntaxException) {
        super(0);
        this.$e = jsonSyntaxException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getInvalidSysRecordIDList parse sysRecordIdList error: " + this.$e.getMessage();
    }
}
