package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jp2;
import com.oplus.gallery.cshot_page.ui.section.CShotMenuSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotMenuSection.kt */
/* loaded from: classes8.dex */
public final class op2 extends Lambda implements Function1<jp2.a, Unit> {
    final /* synthetic */ CShotMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public op2(CShotMenuSection cShotMenuSection) {
        super(1);
        this.this$0 = cShotMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(jp2.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(jp2.a aVar) {
        or2 or2 = this.this$0.d;
        or2.e = aVar;
        if (aVar.f5984a) {
            or2.i(false);
            this.this$0.d.b.show();
            return;
        }
        or2.b.hide();
    }
}
