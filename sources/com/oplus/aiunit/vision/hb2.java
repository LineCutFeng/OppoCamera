package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class hb2 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hb2(BottomMenuHelper bottomMenuHelper) {
        super(1);
        this.this$0 = bottomMenuHelper;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z) {
            BottomMenuHelper bottomMenuHelper = this.this$0;
            int i = R$string.common_msg_loading;
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.e0(i, 0, 500);
            return;
        }
        this.this$0.U();
    }
}
