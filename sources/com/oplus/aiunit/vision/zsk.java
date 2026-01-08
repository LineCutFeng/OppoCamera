package com.oplus.aiunit.vision;

import android.util.SizeF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SizeExt.kt */
/* loaded from: classes9.dex */
public final class zsk extends Lambda implements Function0<String> {
    final /* synthetic */ SizeF $this_extendMinFitSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zsk(SizeF sizeF) {
        super(0);
        this.$this_extendMinFitSize = sizeF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "extendMinFitSize src Size is invalid :" + this.$this_extendMinFitSize;
    }
}
