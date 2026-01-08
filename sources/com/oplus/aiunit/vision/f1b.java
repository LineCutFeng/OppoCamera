package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.e1b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: InfoImpl.kt */
/* loaded from: classes10.dex */
public final class f1b extends Lambda implements Function0<e1b.d> {
    final /* synthetic */ e1b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f1b(e1b e1b) {
        super(0);
        this.this$0 = e1b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final e1b.d invoke() {
        e1b.d dVar = new e1b.d();
        this.this$0.f3507a.setImageGrabberCallback(dVar);
        return dVar;
    }
}
