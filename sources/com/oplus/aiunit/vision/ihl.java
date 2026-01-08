package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.supertext.a;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class ihl extends Lambda implements Function0<Unit> {
    final /* synthetic */ oil $superTextImageInfo;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ihl(a aVar, oil oil) {
        super(0);
        this.this$0 = aVar;
        this.$superTextImageInfo = oil;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        cq1 cq1 = new cq1();
        oil oil = this.$superTextImageInfo;
        cq1.f = oil.f8074a;
        cq1.d = oil.h;
        cq1.k = oil.g;
        cq1.j = oil.i;
        qhl qhl = this.this$0.d;
        if (qhl == null) {
            return null;
        }
        qhl.c(CollectionsKt.arrayListOf(cq1));
        return Unit.INSTANCE;
    }
}
