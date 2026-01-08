package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLog.kt */
/* loaded from: classes9.dex */
public final class mg8 extends Lambda implements Function0<String> {
    final /* synthetic */ String $message;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mg8(String str) {
        super(0);
        this.$message = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return hb5.b(new Throwable(this.$message), new StringBuilder("track:"));
    }
}
