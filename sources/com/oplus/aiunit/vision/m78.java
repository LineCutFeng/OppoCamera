package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class m78 extends Lambda implements Function0<String> {
    final /* synthetic */ fh1 $effectUsage;
    final /* synthetic */ String $sessionName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m78(String str, fh1 fh1) {
        super(0);
        this.$sessionName = str;
        this.$effectUsage = fh1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[generateEffectCacheKey] [sessionName = ");
        sb.append(this.$sessionName);
        sb.append(", effectName = ");
        sb.append(this.$effectUsage.f4131a.b());
        sb.append(" hashCode=");
        sb.append(this.$effectUsage.hashCode());
        sb.append(", effectCacheKey=");
        sb.append(this.$effectUsage.l);
        sb.append(", gainBitmapCacheKey=");
        sb.append(this.$effectUsage.k());
        sb.append(", shouldCached = ");
        return c21.b(sb, this.$effectUsage.h, " ]");
    }
}
