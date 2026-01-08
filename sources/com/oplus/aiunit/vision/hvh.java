package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class hvh extends Lambda implements Function0<String> {
    final /* synthetic */ int $pageLevel;
    final /* synthetic */ boolean $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hvh(int i, boolean z) {
        super(0);
        this.$pageLevel = i;
        this.$result = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "canSaveTexture: pageLevel = " + this.$pageLevel + " , result = " + this.$result;
    }
}
