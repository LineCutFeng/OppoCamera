package com.oplus.aiunit.vision;

import com.coui.appcompat.toolbar.COUIToolbar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotTopMenuDecoration.kt */
/* loaded from: classes8.dex */
public final class pr2 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ or2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pr2(or2 or2) {
        super(1);
        this.this$0 = or2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        COUIToolbar cOUIToolbar = this.this$0.d;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(str);
        }
    }
}
