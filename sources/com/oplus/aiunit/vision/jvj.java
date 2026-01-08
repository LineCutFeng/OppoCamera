package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SendByAppsFragment.kt */
/* loaded from: classes10.dex */
public final class jvj extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ SendByAppsFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jvj(SendByAppsFragment sendByAppsFragment) {
        super(1);
        this.this$0 = sendByAppsFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.J2();
    }
}
