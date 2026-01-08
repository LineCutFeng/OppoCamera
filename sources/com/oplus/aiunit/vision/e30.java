package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class e30 extends Lambda implements Function0<String> {
    final /* synthetic */ Exception $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e30(Exception exc) {
        super(0);
        this.$e = exc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[readAssetJsonFile] failed! e=" + this.$e;
    }
}
