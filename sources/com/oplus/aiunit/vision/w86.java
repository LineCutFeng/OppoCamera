package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.EditingFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingFragment.kt */
/* loaded from: classes10.dex */
public final class w86 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ EditingFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w86(EditingFragment editingFragment) {
        super(1);
        this.this$0 = editingFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        gmd<Unit> gmd = this.this$0.d0;
        if (gmd != null) {
            gmd.a(Integer.valueOf(i));
        }
    }
}
