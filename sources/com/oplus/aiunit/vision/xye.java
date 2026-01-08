package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class xye extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ vye this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xye(vye vye) {
        super(1);
        this.this$0 = vye;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        vye vye = this.this$0;
        int i = vye.A;
        vye.y().isActive = z;
    }
}
