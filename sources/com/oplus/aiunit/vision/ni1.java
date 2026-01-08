package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvTrackCompositor.kt */
/* loaded from: classes9.dex */
public final class ni1 extends Lambda implements Function0<String> {
    final /* synthetic */ String $name;
    final /* synthetic */ oi1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ni1(oi1 oi1, String str) {
        super(0);
        this.this$0 = oi1;
        this.$name = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addTrack], sessionName = " + this.this$0.d.f8285a + ", trackName:" + this.$name;
    }
}
