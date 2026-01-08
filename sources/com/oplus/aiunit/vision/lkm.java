package com.oplus.aiunit.vision;

import com.coui.appcompat.toolbar.COUIToolbar;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationTopMenu.kt */
/* loaded from: classes9.dex */
public final class lkm extends Lambda implements Function0<String> {
    final /* synthetic */ ekm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lkm(ekm ekm) {
        super(0);
        this.this$0 = ekm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[release]release toolbar asyncObj : ");
        Pair<? extends List<Integer>, oa1<COUIToolbar>> pair = this.this$0.b;
        List list = null;
        sb.append(pair != null ? pair.getSecond() : null);
        sb.append(" redId : ");
        Pair<? extends List<Integer>, oa1<COUIToolbar>> pair2 = this.this$0.b;
        if (pair2 != null) {
            list = (List) pair2.getFirst();
        }
        sb.append(list);
        return sb.toString();
    }
}
