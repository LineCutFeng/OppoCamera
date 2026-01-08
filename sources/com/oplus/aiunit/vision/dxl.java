package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class dxl extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<jtd> $ocrEmbeddingInfo;
    final /* synthetic */ String $versionMode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dxl(Ref.ObjectRef<jtd> objectRef, String str) {
        super(0);
        this.$ocrEmbeddingInfo = objectRef;
        this.$versionMode = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("doSingleOcrEmbedding ocrEmbedding scanState: ");
        jtd jtd = this.$ocrEmbeddingInfo.element;
        String str = null;
        sb.append(jtd != null ? Integer.valueOf(jtd.m) : null);
        sb.append(", ocrEmbedding versionModel: ");
        jtd jtd2 = this.$ocrEmbeddingInfo.element;
        if (jtd2 != null) {
            str = jtd2.o;
        }
        sb.append(str);
        sb.append(", versionMode:");
        sb.append(this.$versionMode);
        return sb.toString();
    }
}
