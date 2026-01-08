package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntactHdrToSdrRenderer.kt */
/* loaded from: classes9.dex */
public final class n3b extends Lambda implements Function0<String> {
    final /* synthetic */ float[] $data;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n3b(float[] fArr) {
        super(0);
        this.$data = fArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("<initMappingTexture> data size is "), this.$data.length, " not match 786432");
    }
}
