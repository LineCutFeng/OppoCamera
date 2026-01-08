package com.oplus.aiunit.vision;

import android.util.SizeF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisViewModel.kt */
/* loaded from: classes10.dex */
public final class h59 extends Lambda implements Function0<String> {
    final /* synthetic */ SizeF $originSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h59(SizeF sizeF) {
        super(0);
        this.$originSize = sizeF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "calculateDefinitionSize originSize is invalid:" + this.$originSize;
    }
}
