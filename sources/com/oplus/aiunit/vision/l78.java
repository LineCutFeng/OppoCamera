package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class l78 extends Lambda implements Function0<String> {
    final /* synthetic */ fh1 $nextEffectUsage;
    final /* synthetic */ String $sessionName;
    final /* synthetic */ boolean $shouldPrioritizeGPUCache;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l78(String str, boolean z, fh1 fh1) {
        super(0);
        this.$sessionName = str;
        this.$shouldPrioritizeGPUCache = z;
        this.$nextEffectUsage = fh1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        AvEffect avEffect;
        StringBuilder sb = new StringBuilder("[attachLayerDecodeCachedResources] sessionName = ");
        sb.append(this.$sessionName);
        sb.append(", shouldPrioritizeGPUCache = ");
        sb.append(this.$shouldPrioritizeGPUCache);
        sb.append(", nextEffectUsage = ");
        fh1 fh1 = this.$nextEffectUsage;
        sb.append((fh1 == null || (avEffect = fh1.f4131a) == null) ? null : avEffect.b());
        return sb.toString();
    }
}
