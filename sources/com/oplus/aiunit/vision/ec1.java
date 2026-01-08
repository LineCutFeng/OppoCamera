package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioMixSystem.kt */
/* loaded from: classes8.dex */
public final class ec1 extends Lambda implements Function0<bc1> {
    final /* synthetic */ gc1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ec1(gc1 gc1) {
        super(0);
        this.this$0 = gc1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final bc1 invoke() {
        wol wol = this.this$0.d().d().get("audiomix");
        if (wol instanceof bc1) {
            return (bc1) wol;
        }
        return null;
    }
}
