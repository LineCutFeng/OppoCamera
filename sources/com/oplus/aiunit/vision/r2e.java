package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveRecommendLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class r2e extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ OliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r2e(OliveSection oliveSection) {
        super(1);
        this.this$0 = oliveSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        OliveSection oliveSection = this.this$0;
        doj doj = OliveSection.j0;
        OLiveRecommendLayout C0 = oliveSection.C0();
        a E0 = this.this$0.E0();
        C0.getClass();
        Intrinsics.checkNotNullParameter(E0, "oliveEditUIConfig");
        if (i != C0.c || !C0.e) {
            C0.c = i;
            C0.a(OLiveRecommendLayout.a.COVER, E0, i);
        }
    }
}
