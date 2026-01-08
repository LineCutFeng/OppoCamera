package com.oplus.aiunit.vision;

import android.util.Log;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLog.kt */
/* loaded from: classes9.dex */
public final class lg8 extends Lambda implements Function0<String> {
    final /* synthetic */ String $message;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lg8(String str) {
        super(0);
        this.$message = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "track:" + Log.getStackTraceString(new Throwable(this.$message));
    }
}
