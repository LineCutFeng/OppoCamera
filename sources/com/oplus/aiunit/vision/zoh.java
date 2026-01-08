package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.PresentationCustomContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationCustomContent.kt */
/* loaded from: classes8.dex */
public final class zoh extends Lambda implements Function1<fbh, Unit> {
    final /* synthetic */ PresentationCustomContent this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zoh(PresentationCustomContent presentationCustomContent) {
        super(1);
        this.this$0 = presentationCustomContent;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(fbh fbh) {
        invoke(fbh);
        return Unit.INSTANCE;
    }

    public final void invoke(fbh fbh) {
        Function1<? super fbh, Unit> function1 = this.this$0.f13737a;
        if (function1 != null) {
            function1.invoke(fbh);
        }
    }
}
