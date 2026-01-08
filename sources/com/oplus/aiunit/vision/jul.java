package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class jul extends Lambda implements Function0<String> {
    final /* synthetic */ int $location;
    final /* synthetic */ z5i $program;
    final /* synthetic */ pri.k<?> $uniform;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jul(z5i z5i, int i, pri.k<?> kVar) {
        super(0);
        this.$program = z5i;
        this.$location = i;
        this.$uniform = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        z5i z5i = this.$program;
        int i = this.$location;
        pri.k<?> kVar = this.$uniform;
        return "[applyUniforms] program=" + z5i + ", location=" + i + ", uniform=" + kVar;
    }
}
