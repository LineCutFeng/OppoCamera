package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class wg8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wg8(int i) {
        super(0);
        this.$it = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<collectBestTakeList> openFaceImgTag=" + this.$it;
    }
}
