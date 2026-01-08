package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: NotionEngine.kt */
/* loaded from: classes4.dex */
public final class zmd extends Lambda implements Function0<Unit> {
    final /* synthetic */ h5j $statusListener;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zmd(h5j h5j) {
        super(0);
        this.$statusListener = h5j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$statusListener.a(-1000, o8l.a(-1000));
        synchronized (and.k) {
        }
    }
}
