package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class q78 extends Lambda implements Function0<String> {
    final /* synthetic */ fh1 $effectUsage;
    final /* synthetic */ int $requestCode;
    final /* synthetic */ String $sessionName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q78(String str, int i, fh1 fh1) {
        super(0);
        this.$sessionName = str;
        this.$requestCode = i;
        this.$effectUsage = fh1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getEffectCache], hitting CpuCache fail, sessionName = " + this.$sessionName + ", bitmap is null, requestCode = " + this.$requestCode + ", effectCacheKey = " + this.$effectUsage.l;
    }
}
