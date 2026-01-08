package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class kxn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isClickable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kxn(boolean z) {
        super(0);
        this.$isClickable = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setAllEditListItemClickable] isClickable: " + this.$isClickable;
    }
}
