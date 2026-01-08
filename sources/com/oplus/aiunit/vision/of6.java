package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorCaptionState.kt */
/* loaded from: classes11.dex */
public final class of6 extends Lambda implements Function2<Long, BaseCaption, Unit> {
    final /* synthetic */ pf6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public of6(pf6 pf6) {
        super(2);
        this.this$0 = pf6;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, BaseCaption baseCaption) {
        invoke(l.longValue(), baseCaption);
        return Unit.INSTANCE;
    }

    public final void invoke(long j, BaseCaption baseCaption) {
        Intrinsics.checkNotNullParameter(baseCaption, "selectedCaption");
        pf6 pf6 = this.this$0;
        int i = pf6.F;
        pf6.m1(baseCaption);
        pf6 pf62 = this.this$0;
        pf62.n1(pf6.i1(j, pf62.h1()));
    }
}
