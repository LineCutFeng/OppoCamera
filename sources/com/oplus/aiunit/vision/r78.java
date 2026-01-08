package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class r78 extends Lambda implements Function0<String> {
    final /* synthetic */ String $sessionName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r78(String str) {
        super(0);
        this.$sessionName = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[getEffectCache], sessionName = "), this.$sessionName, ", hitting CpuCache fail, bitmap recycled");
    }
}
