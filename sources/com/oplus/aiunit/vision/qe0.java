package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataCache.kt */
/* loaded from: classes8.dex */
public final class qe0 extends Lambda implements Function0<String> {
    final /* synthetic */ je0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qe0(je0 je0) {
        super(0);
        this.this$0 = je0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setItems-items] end. ignore by cache full, " + this.this$0.d;
    }
}
