package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeFaceCache.kt */
/* loaded from: classes10.dex */
public final class l1 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $clearRetainedFaces;
    final /* synthetic */ List<y15> $facesToKeep;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l1(List<y15> list, boolean z) {
        super(0);
        this.$facesToKeep = list;
        this.$clearRetainedFaces = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("clear: facesToKeep size = ");
        nd5.a(this.$facesToKeep, sb, " , clearRetainedFaces = ");
        sb.append(this.$clearRetainedFaces);
        return sb.toString();
    }
}
