package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class fxl extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<jtd> $ocrEmbeddingInfo;
    final /* synthetic */ boolean $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fxl(boolean z, Ref.ObjectRef<jtd> objectRef) {
        super(0);
        this.$result = z;
        this.$ocrEmbeddingInfo = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "doSingleOcrEmbedding processImageText result: " + this.$result + ", image mediaId: " + this.$ocrEmbeddingInfo.element.b;
    }
}
