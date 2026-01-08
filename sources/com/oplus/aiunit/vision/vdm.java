package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabConfig.kt */
/* loaded from: classes10.dex */
public final class vdm extends Lambda implements Function0<String> {
    final /* synthetic */ glb $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vdm(glb glb) {
        super(0);
        this.$this_apply = glb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "generatePickedMonthLayoutConfig config:" + this.$this_apply.a();
    }
}
