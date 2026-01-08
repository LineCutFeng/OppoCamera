package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.izl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TexturePool.kt */
/* loaded from: classes9.dex */
public final class jzl extends Lambda implements Function0<String> {
    final /* synthetic */ izl.l $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jzl(izl.l lVar) {
        super(0);
        this.$it = lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "The currently released texture [textureId = " + this.$it.f5698a + "] # [width = " + this.$it.b + "] # [height = " + this.$it.c + "] # [colorFormat = " + this.$it.d.name() + ']';
    }
}
