package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class o78 extends Lambda implements Function0<String> {
    final /* synthetic */ fh1 $effectUsage;
    final /* synthetic */ fh1 $nextEffectUsage;
    final /* synthetic */ boolean $prioritizeFindGPUCache;
    final /* synthetic */ String $sessionName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o78(String str, boolean z, fh1 fh1, fh1 fh12) {
        super(0);
        this.$sessionName = str;
        this.$prioritizeFindGPUCache = z;
        this.$effectUsage = fh1;
        this.$nextEffectUsage = fh12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        AvEffect avEffect;
        StringBuilder sb = new StringBuilder("[getEffectCache] sessionName = ");
        sb.append(this.$sessionName);
        sb.append(", prioritizeFindGPUCache = ");
        sb.append(this.$prioritizeFindGPUCache);
        sb.append(", currentEffectUsage = ");
        sb.append(this.$effectUsage.f4131a.b());
        sb.append(", nextEffectUsage = ");
        fh1 fh1 = this.$nextEffectUsage;
        sb.append((fh1 == null || (avEffect = fh1.f4131a) == null) ? null : avEffect.b());
        return sb.toString();
    }
}
