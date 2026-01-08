package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final class oq2 extends Lambda implements Function2<Integer, Boolean, Unit> {
    final /* synthetic */ CShotPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oq2(CShotPagerSection cShotPagerSection) {
        super(2);
        this.this$0 = cShotPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
        invoke(num.intValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, boolean z) {
        gq2 gq2 = this.this$0.j;
        if (gq2 != null) {
            gq2.e(i);
        }
    }
}
