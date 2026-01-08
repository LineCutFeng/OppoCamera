package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvTrackCompositor.kt */
/* loaded from: classes9.dex */
public final class li1 extends Lambda implements Function0<String> {
    final /* synthetic */ AvEffect $effect;
    final /* synthetic */ boolean $render;
    final /* synthetic */ int $requestCode;
    final /* synthetic */ String $sinkDescriptionKey;
    final /* synthetic */ oi1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public li1(oi1 oi1, AvEffect avEffect, int i, String str, boolean z) {
        super(0);
        this.this$0 = oi1;
        this.$effect = avEffect;
        this.$requestCode = i;
        this.$sinkDescriptionKey = str;
        this.$render = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addEffect], sessionName = " + this.this$0.d.f8285a + ", by index effect name = " + this.$effect.b() + ", requestCode = " + this.$requestCode + ", sinkDescriptionKey = " + this.$sinkDescriptionKey + ", render = " + this.$render;
    }
}
