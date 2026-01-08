package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class iul extends Lambda implements Function0<String> {
    final /* synthetic */ z5i $program;
    final /* synthetic */ pri.k<?> $uniform;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iul(pri.k<?> kVar, z5i z5i) {
        super(0);
        this.$uniform = kVar;
        this.$program = z5i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.k<?> kVar = this.$uniform;
        String str = kVar.f8656a;
        z5i z5i = this.$program;
        return "[applyUniforms] " + str + " not used in " + z5i + ", uniform=" + kVar;
    }
}
