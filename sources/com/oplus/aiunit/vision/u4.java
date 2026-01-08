package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class u4 extends Lambda implements Function0<String> {
    final /* synthetic */ gn7 $faceContent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u4(gn7 gn7) {
        super(0);
        this.$faceContent = gn7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifyFaceContentLoaded  faceContent:" + this.$faceContent.f4667a + " - " + this.$faceContent.b;
    }
}
