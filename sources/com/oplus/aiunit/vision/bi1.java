package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvSinkManager.kt */
/* loaded from: classes9.dex */
public final class bi1 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $msg;
    final /* synthetic */ ai1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bi1(ai1 ai1, Throwable th) {
        super(0);
        this.this$0 = ai1;
        this.$msg = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseSinkFromDescriptionKey], sessionName = " + this.this$0.b.f8285a + ", error msg = " + this.$msg;
    }
}
