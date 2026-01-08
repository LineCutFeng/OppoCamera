package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayerLoader.kt */
/* loaded from: classes8.dex */
public final class ak extends Lambda implements Function0<String> {
    final /* synthetic */ qj this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ak(qj qjVar) {
        super(0);
        this.this$0 = qjVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateLoadJob] failed to create resourceKey, path=" + this.this$0.f10488a.b;
    }
}
