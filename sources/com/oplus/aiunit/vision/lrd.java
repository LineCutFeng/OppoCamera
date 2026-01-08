package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.krd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OPOldHiddenCollectionHelper.kt */
/* loaded from: classes8.dex */
public final class lrd extends Lambda implements Function0<Runnable> {
    final /* synthetic */ zrd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lrd(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    public static final void invoke$lambda$0(zrd zrd) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        kg8.e("OPOldHiddenCollectionHelper", "[cloudSwitchTimeout] wait cloud timeout", null);
        e01.c().E((krd.a) zrd.u.getValue());
        zrd.b = false;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        return new b41(this.this$0, 5);
    }
}
