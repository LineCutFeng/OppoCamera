package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class bb2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bb2(BottomMenuHelper bottomMenuHelper) {
        super(0);
        this.this$0 = bottomMenuHelper;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.G(3, "BottomMenuHelper", "[showSafeBoxProgressDialog] can not show");
        nxc nxc = this.this$0.e;
        if (nxc != null) {
            nxc.a();
        }
    }
}
