package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.PresentationCustomContent;
import com.oplus.gallery.framework.abilities.cast.PlayState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationCustomContent.kt */
/* loaded from: classes8.dex */
public final class aph extends Lambda implements Function1<PlayState, Unit> {
    final /* synthetic */ PresentationCustomContent this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aph(PresentationCustomContent presentationCustomContent) {
        super(1);
        this.this$0 = presentationCustomContent;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PlayState playState) {
        invoke(playState);
        return Unit.INSTANCE;
    }

    public final void invoke(PlayState playState) {
        Function1<? super PlayState, Unit> function1 = this.this$0.b;
        if (function1 != null) {
            function1.invoke(playState);
        }
    }
}
