package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.b3b;
import com.oplus.aiunit.vision.r3k;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetupSystem.kt */
/* loaded from: classes8.dex */
public final class q3k extends Lambda implements Function0<Unit> {
    final /* synthetic */ r3k.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q3k(r3k.a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AtomicInteger atomicInteger = this.this$0.f9265a;
        LinkedList<b3b> linkedList = b3b.b;
        atomicInteger.set(b3b.a.a(0, tk9.INSTANCE));
    }
}
