package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvAlgoInfo.kt */
/* loaded from: classes9.dex */
public final class qg1 extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $dynamicEditSchemes;
    final /* synthetic */ pg1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qg1(pg1 pg1, List<String> list) {
        super(0);
        this.this$0 = pg1;
        this.$dynamicEditSchemes = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getAlgoHdrEditSchemes], algoName = ");
        sb.append(this.this$0.d());
        sb.append(", dynamicEditSchemes = ");
        List<String> list = this.$dynamicEditSchemes;
        sb.append(list != null ? CollectionsKt___CollectionsKt.joinToString$default(list, ", ", null, null, 0, null, null, 62, null) : null);
        sb.append(", hdrEditSchemes: ");
        List<String> hDREditSchemes = this.this$0.f8490a.getHDREditSchemes();
        Intrinsics.checkNotNullExpressionValue(hDREditSchemes, "getHDREditSchemes(...)");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(hDREditSchemes, ", ", null, null, 0, null, null, 62, null));
        return sb.toString();
    }
}
