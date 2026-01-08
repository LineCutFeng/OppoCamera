package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingSection.kt */
/* loaded from: classes10.dex */
public final class l70 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AiLightingSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l70(AiLightingSection aiLightingSection) {
        super(0);
        this.this$0 = aiLightingSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        g60 g60 = this.this$0.r;
        if (g60 != null) {
            g60.c.setVisibility(4);
            g60.f4433a.f4161a.stop();
        }
        this.this$0.B0(true, true, true);
        AiLightingSection aiLightingSection = this.this$0;
        aiLightingSection.A0(aiLightingSection.z);
    }
}
