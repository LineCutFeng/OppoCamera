package com.oplus.gallery.framework.abilities.hardware.hdr;

import com.oplus.aiunit.vision.xe2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiBrightenAreaStateMachine.kt */
/* loaded from: classes9.dex */
public final class k extends Lambda implements Function0<String> {
    final /* synthetic */ xe2 $previewEnterSession;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(xe2 xe2) {
        super(0);
        this.$previewEnterSession = xe2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryInheritBrightenSession] canceled, with session:" + this.$previewEnterSession;
    }
}
