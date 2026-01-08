package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cardcase.data.CardCaseType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class lx4 extends Lambda implements Function1<List<? extends gw9>, Unit> {
    final /* synthetic */ gx4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lx4(gx4 gx4) {
        super(1);
        this.this$0 = gx4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends gw9> list) {
        invoke((List<gw9>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<gw9> list) {
        Intrinsics.checkNotNullParameter(list, "dataList");
        gx4 gx4 = this.this$0;
        Integer num = gx4.t;
        if (num != null) {
            int intValue = num.intValue();
            if ((!list.isEmpty()) && intValue == CardCaseType.HEALTHCARE.getPosition()) {
                tv9.f10545a.getClass();
                tv9.b(list);
            }
            gxc gxc = gx4.p;
            uu4 uu4 = gxc instanceof uu4 ? (uu4) gxc : null;
            if (uu4 != null) {
                uu4.r = null;
            }
            kg8.c("CreateAlbumOperation", 3, new hx4(list, intValue));
        }
    }
}
