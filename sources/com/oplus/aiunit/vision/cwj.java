package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.SendMediaFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: SendMediaFragment.kt */
/* loaded from: classes10.dex */
public final class cwj extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ SendMediaFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cwj(SendMediaFragment sendMediaFragment) {
        super(2);
        this.this$0 = sendMediaFragment;
    }

    public final void invoke(int i, int i2) {
        SendMediaFragment sendMediaFragment = this.this$0;
        int i3 = SendMediaFragment.j0;
        sendMediaFragment.M2().setVisibleRange(i, i2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
