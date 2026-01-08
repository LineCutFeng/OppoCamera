package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MenuVM.kt */
/* loaded from: classes10.dex */
public final class vxc extends Lambda implements Function1<List<? extends a>, Unit> {
    final /* synthetic */ int $strategyID;
    final /* synthetic */ rxc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vxc(rxc rxc, int i) {
        super(1);
        this.this$0 = rxc;
        this.$strategyID = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends a> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends a> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        this.this$0.o(this.$strategyID, list);
    }
}
