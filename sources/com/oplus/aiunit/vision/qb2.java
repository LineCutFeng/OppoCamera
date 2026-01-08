package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class qb2 extends Lambda implements Function0<String> {
    final /* synthetic */ rb2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(rb2 rb2) {
        super(0);
        this.this$0 = rb2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[release]release bottom nav asyncObj : ");
        Pair<Integer, oa1<BottomNavigationView>> pair = this.this$0.b;
        Integer num = null;
        sb.append(pair != null ? pair.getSecond() : null);
        sb.append(" , redId : ");
        Pair<Integer, oa1<BottomNavigationView>> pair2 = this.this$0.b;
        if (pair2 != null) {
            num = pair2.getFirst();
        }
        sb.append(num);
        return sb.toString();
    }
}
