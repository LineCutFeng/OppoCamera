package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class mq2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public mq2(Object obj) {
        super(1, obj, CShotPagerSection.class, "notifyPhotoSlotFocusChanged", "notifyPhotoSlotFocusChanged(I)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((CShotPagerSection) this.receiver).a0(i);
    }
}
