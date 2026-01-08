package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final class tq2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ CShotPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tq2(CShotPagerSection cShotPagerSection) {
        super(1);
        this.this$0 = cShotPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        gq2 gq2;
        if (num != null && (gq2 = this.this$0.j) != null) {
            gq2.f13059a.a(new ymg(num.intValue()));
        }
    }
}
