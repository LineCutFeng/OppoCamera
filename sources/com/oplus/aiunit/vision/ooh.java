package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentViewModel.kt */
/* loaded from: classes8.dex */
public final class ooh extends Lambda implements Function1<Integer, qlc> {
    final /* synthetic */ PresentationContentViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ooh(PresentationContentViewModel presentationContentViewModel) {
        super(1);
        this.this$0 = presentationContentViewModel;
    }

    public final qlc invoke(int i) {
        return (qlc) this.this$0.x.b(i);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ qlc invoke(Integer num) {
        return invoke(num.intValue());
    }
}
