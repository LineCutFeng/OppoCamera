package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MoveFileOperation.kt */
/* loaded from: classes8.dex */
public final class b9d extends Lambda implements Function0<String> {
    final /* synthetic */ gxc.b $operationList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b9d(gxc.b bVar) {
        super(0);
        this.$operationList = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[checkQuickList] checkQuickList start cShotList list size = ");
        ArrayList<zj1> arrayList = this.$operationList.b;
        sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        return sb.toString();
    }
}
