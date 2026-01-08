package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class ea2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ea2(BottomMenuHelper bottomMenuHelper) {
        super(1);
        this.this$0 = bottomMenuHelper;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        v9j v9j = this.this$0.k;
        if (v9j != null) {
            y9j y9j = new y9j(v9j, i);
            if (s6o.j()) {
                y9j.invoke();
            } else {
                t3c.a().post(new bk3(y9j, 6));
            }
        }
    }
}
