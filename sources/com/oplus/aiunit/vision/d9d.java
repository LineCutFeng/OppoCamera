package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MoveFileOperation.kt */
/* loaded from: classes8.dex */
public final class d9d extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Integer> $cShotMediaIdList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d9d(ArrayList<Integer> arrayList) {
        super(0);
        this.$cShotMediaIdList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$cShotMediaIdList, new StringBuilder("[checkQuickList] check cShotList size = "));
    }
}
