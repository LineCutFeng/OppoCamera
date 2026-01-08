package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class q7 extends Lambda implements Function0<String> {
    final /* synthetic */ List<y15> $coverFaces;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q7(List<y15> list) {
        super(0);
        this.$coverFaces = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$coverFaces, new StringBuilder("collectSelectedCoverFaces: coverFaces size = "));
    }
}
